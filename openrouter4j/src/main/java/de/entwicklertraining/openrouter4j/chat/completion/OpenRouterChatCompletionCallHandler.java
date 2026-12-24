package de.entwicklertraining.openrouter4j.chat.completion;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.streaming.SSEStreamProcessor;
import de.entwicklertraining.api.base.streaming.StreamingFormat;
import de.entwicklertraining.api.base.streaming.StreamingInfo;
import de.entwicklertraining.api.base.streaming.StreamingResponseHandler;
import de.entwicklertraining.openrouter4j.*;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Handles OpenRouter chat completion requests with automatic tool calling loops.
 *
 * OpenRouter follows the OpenAI format for tool calls:
 * - When the model wants to call tools, finish_reason is "tool_calls"
 * - Tool results are returned as messages with role "tool" and tool_call_id
 * - The conversation continues until finish_reason is "stop" or max iterations reached
 */
public final class OpenRouterChatCompletionCallHandler {

    private static final int MAX_TURNS = 10;
    private final OpenRouterClient client;

    public OpenRouterChatCompletionCallHandler(OpenRouterClient client) {
        this.client = client;
    }

    public OpenRouterChatCompletionResponse handleRequest(
            OpenRouterChatCompletionRequest initialRequest,
            boolean useExponentialBackoff
    ) {
        // Copy the initial messages and build a tool map
        List<JSONObject> messages = new ArrayList<>(initialRequest.messages());
        var toolMap = new HashMap<String, OpenRouterToolDefinition>();
        for (var tool : initialRequest.tools()) {
            toolMap.put(tool.name(), tool);
        }

        OpenRouterChatCompletionRequest currentRequest = initialRequest;
        int turnCount = 0;

        while (true) {
            turnCount++;
            if (turnCount > MAX_TURNS) {
                throw new ApiClient.ApiClientException(
                        "Exceeded maximum of " + MAX_TURNS + " OpenRouter call iterations without final stop."
                );
            }

            // Send the request
            OpenRouterChatCompletionResponse response;
            if (useExponentialBackoff) {
                response = client.sendRequestWithExponentialBackoff(currentRequest);
            } else {
                response = client.sendRequest(currentRequest);
            }

            // Check for API errors
            if (response.getJson().has("error")) {
                throw new ApiClient.HTTP_400_RequestRejectedException(
                        "OpenRouter API returned an error: " + response.getJson().toString()
                );
            }

            String finishReason = response.finishReason();

            // Check for refusal
            if (response.hasRefusal()) {
                return response;
            }

            // Check if we have tool calls
            if (!"tool_calls".equals(finishReason) || !response.hasToolCalls()) {
                // No tool calls - this is the final response
                return response;
            }

            // Process tool calls
            JSONArray toolCalls = response.toolCalls();
            if (toolCalls == null || toolCalls.isEmpty()) {
                return response;
            }

            // Add the assistant message with tool_calls to the conversation
            messages.add(response.message());

            // Process each tool call
            for (int i = 0; i < toolCalls.length(); i++) {
                JSONObject toolCall = toolCalls.getJSONObject(i);
                String toolCallId = toolCall.getString("id");
                JSONObject functionObj = toolCall.getJSONObject("function");
                String functionName = functionObj.getString("name");
                String argumentsStr = functionObj.getString("arguments");

                // Check if we have this tool
                if (!toolMap.containsKey(functionName)) {
                    throw new ApiClient.ApiResponseUnusableException(
                            "Unknown tool requested: " + functionName
                    );
                }

                // Parse arguments
                JSONObject args;
                try {
                    args = new JSONObject(argumentsStr);
                } catch (Exception e) {
                    throw new ApiClient.ApiResponseUnusableException(
                            "Failed to parse tool call arguments for " + functionName + ": " + e.getMessage()
                    );
                }

                // Execute the tool callback
                OpenRouterToolDefinition toolDef = toolMap.get(functionName);
                OpenRouterToolResult result = toolDef.callback().handle(
                        new OpenRouterToolCallContext(args)
                );

                // Add tool result as a message with role "tool"
                // OpenRouter expects: { "role": "tool", "tool_call_id": "...", "content": "..." }
                addToolResultMessage(messages, toolCallId, result);
            }

            // Build the next request with updated messages
            currentRequest = buildNextRequest(initialRequest, messages);
        }
    }

    public CompletableFuture<OpenRouterChatCompletionResponse> handleStreamingRequest(
            OpenRouterChatCompletionRequest initialRequest,
            StreamingResponseHandler<String> userHandler,
            boolean useRetry
    ) {
        return CompletableFuture.supplyAsync(() -> {
            List<JSONObject> messages = new ArrayList<>(initialRequest.messages());
            var toolMap = new HashMap<String, OpenRouterToolDefinition>();
            for (var tool : initialRequest.tools()) {
                toolMap.put(tool.name(), tool);
            }

            OpenRouterChatCompletionRequest currentRequest = initialRequest;
            int turnCount = 0;

            while (true) {
                turnCount++;
                if (turnCount > MAX_TURNS) {
                    throw new ApiClient.ApiClientException(
                            "Exceeded maximum of " + MAX_TURNS + " streaming call iterations without final stop."
                    );
                }

                StreamingToolCallAccumulator accumulator = new StreamingToolCallAccumulator(userHandler);
                OpenRouterChatCompletionRequest streamingRequest =
                        buildStreamingRequest(currentRequest, messages, accumulator);

                de.entwicklertraining.api.base.ApiResponse<?> completedTurnResponse;
                if (useRetry) {
                    completedTurnResponse = client.sendRequestWithRetry(streamingRequest);
                } else {
                    completedTurnResponse = client.sendRequest(streamingRequest);
                }
                // The synthesized response below carries the response headers of this
                // (last completed) turn - the last turn's X-Generation-Id identifies the
                // final generation; per-turn headers of earlier turns are not retained.
                java.util.Map<String, String> lastTurnHeaders = completedTurnResponse.getResponseHeaders();

                if (!accumulator.hasToolCalls()) {
                    if (userHandler instanceof StreamingToolCallHandler stch) {
                        stch.onFinalComplete();
                    }
                    userHandler.onComplete();

                    OpenRouterChatCompletionResponse syntheticResponse = new OpenRouterChatCompletionResponse(
                            buildSyntheticResponseJson(accumulator, initialRequest.model()),
                            initialRequest
                    );
                    syntheticResponse.setResponseHeaders(lastTurnHeaders);
                    return syntheticResponse;
                }

                JSONArray toolCalls = accumulator.getAccumulatedToolCalls();
                messages.add(accumulator.buildAssistantMessage());

                for (int i = 0; i < toolCalls.length(); i++) {
                    JSONObject toolCall = toolCalls.getJSONObject(i);
                    String toolCallId = toolCall.getString("id");
                    JSONObject functionObj = toolCall.getJSONObject("function");
                    String functionName = functionObj.getString("name");
                    String argumentsStr = functionObj.getString("arguments");

                    if (!toolMap.containsKey(functionName)) {
                        throw new ApiClient.ApiResponseUnusableException(
                                "Unknown tool requested: " + functionName
                        );
                    }

                    JSONObject args;
                    try {
                        args = new JSONObject(argumentsStr);
                    } catch (Exception e) {
                        throw new ApiClient.ApiResponseUnusableException(
                                "Failed to parse tool call arguments for " + functionName + ": " + e.getMessage()
                        );
                    }

                    if (userHandler instanceof StreamingToolCallHandler stch) {
                        stch.onToolCallDetected(functionName, toolCallId, args);
                    }

                    OpenRouterToolDefinition toolDef = toolMap.get(functionName);
                    OpenRouterToolResult result = toolDef.callback().handle(
                            new OpenRouterToolCallContext(args)
                    );

                    if (userHandler instanceof StreamingToolCallHandler stch) {
                        stch.onToolExecuted(functionName, toolCallId, result);
                    }

                    // Add tool result as a message with role "tool"
                    // OpenRouter expects: { "role": "tool", "tool_call_id": "...", "content": "..." }
                    addToolResultMessage(messages, toolCallId, result);
                }

                if (userHandler instanceof StreamingToolCallHandler stch) {
                    stch.onTurnComplete(turnCount);
                }

                currentRequest = buildNextRequest(initialRequest, messages);
            }
        });
    }

    /**
     * Builds the {@code role:"tool"} message for a tool result and appends it to
     * the conversation. Since 1.14.0 the message carries multi-part content as a
     * {@code content} array (the API's {@code anyOf} on {@code ChatToolMessage.content})
     * when the result was created via {@link OpenRouterToolResult#ofParts(List)};
     * legacy single-object results keep emitting the plain string form exactly
     * as before - no wire-format change for existing callers.
     * <p>
     * Package-private so tests can exercise the emission of both shapes; both
     * tool-call loops (synchronous and streaming) build their
     * {@code role:"tool"} messages through this method.
     */
    static void addToolResultMessage(
            List<JSONObject> messages,
            String toolCallId,
            OpenRouterToolResult result
    ) {
        JSONObject toolResultMsg = new JSONObject();
        toolResultMsg.put("role", "tool");
        toolResultMsg.put("tool_call_id", toolCallId);
        if (result.hasContentParts()) {
            JSONArray contentArr = new JSONArray();
            for (JSONObject part : result.contentParts()) {
                contentArr.put(part);
            }
            toolResultMsg.put("content", contentArr);
        } else {
            toolResultMsg.put("content", result.content().toString());
        }
        messages.add(toolResultMsg);
    }

    // Package-private so tests can exercise the option copy path
    // (previously a hand-maintained list that historically drifted; it now delegates
    // to the copy factory on the request, which reads every field directly).
    OpenRouterChatCompletionRequest buildStreamingRequest(
            OpenRouterChatCompletionRequest original,
            List<JSONObject> updatedMessages,
            StreamingToolCallAccumulator accumulator
    ) {
        return original.copyForNextTurn(updatedMessages, true, accumulator);
    }

    // Package-private so tests can exercise the synthetic response of the
    // streaming loop (usage object and native finish reason of the terminal chunk,
    // and the error object of a mid-stream failure chunk).
    JSONObject buildSyntheticResponseJson(StreamingToolCallAccumulator accumulator, String model) {
        JSONObject msg = accumulator.buildAssistantMessage();
        JSONObject choice = new JSONObject();
        choice.put("index", 0);
        choice.put("message", msg);
        choice.put("finish_reason", accumulator.getFinishReason() != null ? accumulator.getFinishReason() : "stop");
        if (accumulator.getNativeFinishReason() != null) {
            choice.put("native_finish_reason", accumulator.getNativeFinishReason());
        }

        JSONObject root = new JSONObject();
        root.put("choices", new JSONArray().put(choice));
        if (model != null) {
            root.put("model", model);
        }
        if (accumulator.getUsage() != null) {
            // Terminal usage chunk - exposed so the response accessors
            // (cost(), promptTokens(), ...) work on the streaming path too.
            root.put("usage", accumulator.getUsage());
        }
        if (accumulator.getError() != null) {
            // Mid-stream failure chunk - exposed so the error accessors
            // (hasError(), error(), errorCode(), errorMessage(), throwOnError())
            // work on the streaming path too, matching the synchronous path.
            root.put("error", accumulator.getError());
        }
        if (accumulator.getServiceTier() != null) {
            // Chunk-level capacity tier - exposed so serviceTier() works on the
            // streaming path too, matching the synchronous path.
            root.put("service_tier", accumulator.getServiceTier());
        }
        if (accumulator.getOpenrouterMetadata() != null) {
            // Chunk-level routing metadata (opt-in via X-OpenRouter-Metadata) -
            // exposed so openrouterMetadata() works on the streaming path too.
            root.put("openrouter_metadata", accumulator.getOpenrouterMetadata());
        }
        if (accumulator.getSystemFingerprint() != null) {
            // Chunk-level provider snapshot - exposed so systemFingerprint()
            // works on the streaming path too.
            root.put("system_fingerprint", accumulator.getSystemFingerprint());
        }
        if (accumulator.getAlignment() != null) {
            // Final-chunk alignment outcome - exposed so alignment() and
            // alignmentCalls() work on the streaming path too.
            root.put("alignment", accumulator.getAlignment());
        }
        if (accumulator.getSafeguardResults() != null) {
            // Final-chunk Armor verdicts - exposed so safeguardResults()
            // works on the streaming path too.
            root.put("safeguard_results", accumulator.getSafeguardResults());
        }
        if (accumulator.getLogprobs() != null) {
            // Per-chunk log probabilities (opt-in via logprobs(true)) merged into
            // the choice - exposed so logprobs(), contentLogprobs() and
            // refusalLogprobs() work on the streaming path too.
            choice.put("logprobs", accumulator.getLogprobs());
        }
        return root;
    }

    // Package-private so tests can exercise the option copy path
    // (previously a hand-maintained list that historically drifted; it now delegates
    // to the copy factory on the request, which reads every field directly).
    OpenRouterChatCompletionRequest buildNextRequest(
            OpenRouterChatCompletionRequest original,
            List<JSONObject> updatedMessages
    ) {
        return original.copyForNextTurn(updatedMessages, original.stream(), null);
    }
}
