package de.entwicklertraining.openrouter4j.examples;

import de.entwicklertraining.api.base.streaming.StreamingResponseHandler;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterAccessPrograms;
import de.entwicklertraining.openrouter4j.OpenRouterCodeInterpreterServerTool;
import de.entwicklertraining.openrouter4j.OpenRouterComputerUseServerTool;
import de.entwicklertraining.openrouter4j.OpenRouterCustomTool;
import de.entwicklertraining.openrouter4j.OpenRouterFileSearchServerTool;
import de.entwicklertraining.openrouter4j.OpenRouterImageConfig;
import de.entwicklertraining.openrouter4j.OpenRouterLocalShellTool;
import de.entwicklertraining.openrouter4j.OpenRouterMcpServerTool;
import de.entwicklertraining.openrouter4j.OpenRouterNamespaceTool;
import de.entwicklertraining.openrouter4j.OpenRouterNativeApplyPatchTool;
import de.entwicklertraining.openrouter4j.OpenRouterNativeImageGenerationTool;
import de.entwicklertraining.openrouter4j.OpenRouterNativeShellTool;
import org.json.JSONObject;
import de.entwicklertraining.openrouter4j.OpenRouterApplyPatchServerTool;
import de.entwicklertraining.openrouter4j.OpenRouterWebSearchServerTool;
import de.entwicklertraining.openrouter4j.responses.OpenRouterInputItem;
import de.entwicklertraining.openrouter4j.responses.OpenRouterResponsesRequest;
import de.entwicklertraining.openrouter4j.responses.OpenRouterResponsesResponse;
import de.entwicklertraining.openrouter4j.responses.OpenRouterTextAnnotation;

/**
 * Demonstrates the OpenAI Responses API on OpenRouter: POST /responses,
 * non-streaming and streaming.
 *
 * <p>The Responses API is the successor surface for several features that
 * only exist there (e.g. full {@code openrouter:tool_search} support,
 * {@code openrouter:apply_patch}, subagent function inheritance). The API
 * is stateless: {@code previous_response_id} is not supported - send the
 * full conversation history in {@code input} instead.
 *
 * <p>Streaming: every Responses-API event arrives as its raw JSON string on
 * {@code onData}; the {@code type} field distinguishes
 * {@code response.created}, {@code response.output_text.delta},
 * {@code response.completed}, {@code response.failed}, ... terminated by
 * the {@code [DONE]} sentinel.
 */
public class OpenRouterResponsesExample {

    public static void main(String[] args) {
        OpenRouterClient client = new OpenRouterClient();

        // Non-streaming: the input is a plain string here; multi-turn input
        // uses addMessage(role, text) / addInputItem(JSONObject) instead.
        // topLogprobs(n) asks for the top-n log probabilities per output
        // token. The output limit also has to cover the reasoning tokens.
        OpenRouterResponsesResponse response = client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .input("Tell me a joke about programming.")
                .maxOutputTokens(2000)
                .reasoningEffort("low")
                .topLogprobs(3)
                .addTool(OpenRouterWebSearchServerTool.builder().build().toJson())
                .execute();

        System.out.println("Response id:   " + response.id());
        System.out.println("Status:        " + response.status());
        System.out.println("Model:         " + response.model());
        System.out.println("Output text:   " + response.outputText());
        System.out.println("Input tokens:  " + response.inputTokens());
        System.out.println("Output tokens: " + response.outputTokens());
        System.out.println("Total tokens:  " + response.totalTokens());
        if (response.cost() != null) {
            System.out.println("Cost (USD):    " + response.cost());
        }
        if (response.error() != null) {
            System.out.println("Error:         " + response.error());
        }
        if (response.errorType() != null) {
            System.out.println("Error type:    " + response.errorType()
                    + " (canonical, stable across API formats)");
        }

        // Stop sequences, built without executing to show the wire shape:
        // stopSequences(...)/addStopSequence(...) emit the array form (at most
        // 4 - the API enforces the bound with HTTP 400, the builder does not
        // pre-validate it), stop(String) the single-string form, and
        // stop((String) null) an explicit JSON null - a third wire state
        // distinct from leaving the key unset, e.g. to override a preset's stop.
        OpenRouterResponsesRequest optionsBody = client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .input("Tell me a joke about programming.")
                .stopSequences(java.util.List.of("\n", "END"))
                .build();
        System.out.println("options body: " + optionsBody.getBody());

        // OpenAI-only options, also only built. promptCacheOptions("explicit")
        // enables explicit prompt caching (only marked blocks are cached, OpenAI
        // GPT-5.6+). accessPrograms is BYOK-only beyond "standard": a
        // non-standard program is rejected with HTTP 400 unless the request runs
        // on your own OpenAI key enrolled in that program - omit the field
        // otherwise.
        OpenRouterResponsesRequest openAiOptions = client.responses()
                .model("openai/gpt-6-luna")
                .input("Tell me a joke about programming.")
                .promptCacheOptions("explicit")
                .accessPrograms(OpenRouterAccessPrograms.cyber("standard"))
                .build();
        System.out.println("OpenAI options body: " + openAiOptions.getBody());

        // The stop tri-state in compiled code: stop("###") sets the
        // single-string form, stopNull() replaces it with an explicit JSON
        // null (last form set wins) - leaving the key unset is a different
        // wire state, spelled by never calling a stop method.
        OpenRouterResponsesRequest explicitNullStop = client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .input("Tell me a joke about programming.")
                .stop("###")
                .stopNull()
                .build();
        System.out.println("explicit-null stop body: " + explicitNullStop.getBody());

        // Citations: output_text parts carry annotations attributing spans
        // of the answer to their sources (url_citation from web search,
        // file_citation / file_path for files). start_index/end_index are
        // character offsets into the annotated part's text - pair them with
        // part.text() to slice the cited span. The flattened
        // item.annotations() gives the same entries across all parts.
        for (OpenRouterResponsesResponse.OutputMessageItem item : response.messageItems()) {
            for (OpenRouterResponsesResponse.OutputTextPart part : item.outputTextParts()) {
                for (OpenRouterTextAnnotation annotation : part.annotations()) {
                    if (annotation.isUrlCitation()) {
                        System.out.println("Cited [" + annotation.urlCitation().startIndex()
                                + "," + annotation.urlCitation().endIndex() + "] of \""
                                + part.text() + "\": " + annotation.urlCitation().title()
                                + " - " + annotation.urlCitation().url());
                    } else if (annotation.isFileCitation()) {
                        System.out.println("File citation: "
                                + annotation.fileCitation().filename() + " ("
                                + annotation.fileCitation().fileId() + ")");
                    } else if (annotation.isFilePath()) {
                        System.out.println("File path: " + annotation.filePath().fileId());
                    } else {
                        // untyped form (e.g. container_file_citation) - the
                        // typed views are null; read it from the raw hatch.
                        System.out.println("Untyped annotation "
                                + annotation.type() + ": " + annotation.json());
                    }
                }
            }
            System.out.println("Flattened annotations: " + item.annotations().size());
        }

        // Streaming: the body automatically carries stream: true and every
        // event arrives as raw JSON.
        System.out.println("\nStreaming:");
        client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .addMessage("user", "Count from one to five, one number per line.")
                .stream(new StreamingResponseHandler<String>() {
                    @Override
                    public void onData(String eventJson) {
                        JSONObject event = new JSONObject(eventJson);
                        if ("response.output_text.delta".equals(event.optString("type"))) {
                            System.out.print(event.optString("delta", ""));
                        } else if ("response.completed".equals(event.optString("type"))) {
                            System.out.println("\n[completed]");
                        }
                    }

                    @Override
                    public void onComplete() {
                        // stream ended
                    }

                    @Override
                    public void onError(Throwable throwable) {
                        System.err.println("stream error: " + throwable.getMessage());
                    }
                })
                .execute();

        // A stored prompt template (prompt.id + variables) instead of a raw
        // input prompt - the Responses counterpart of the chat preset field.
        OpenRouterResponsesRequest templated = client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .prompt("preset-my-template")
                .promptVariable("tone", "friendly")
                .build();
        System.out.println("\nTemplated body: " + templated.getBody());

        // The image/debug/text output options: imageConfig reuses the chat
        // image type, debug echoes the upstream body, textFormat/textVerbosity
        // compose the text output configuration.
        OpenRouterResponsesRequest shaped = client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .input("Draw a cat sitting on a windowsill.")
                .imageConfig(OpenRouterImageConfig.builder()
                        .numImages(1)
                        .aspectRatio("16:9")
                        .build())
                .debug(false)
                .textFormat(new JSONObject().put("type", "text"))
                .textVerbosity("low")
                .build();
        System.out.println("\nImage/debug/text body: " + shaped.getBody());

        // The typed request is also reusable for preset management:
        // client.presets().upsertFromResponses("my-preset").body(theRequest).execute()
        // stores this body as a new version of the preset (management key).
        OpenRouterResponsesRequest reusable = client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .input("Be terse.")
                .build();
        System.out.println("\nReusable preset body: " + reusable.getBody());

        // tool_choice object forms - one request per form so precedence cannot
        // mask them. The named function form is flat {"type":"function","name":...}
        // (not the chat nested function.name shape) and the name must match a
        // function tool in `tools`.
        OpenRouterResponsesRequest namedChoice = client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .input("What is the weather in Berlin?")
                .addFunctionTool("get_weather", "Get the weather",
                        new JSONObject("{\"type\":\"object\",\"properties\":{}}"))
                .toolChoiceFunction("get_weather")
                .build();
        System.out.println("\nNamed function tool_choice: " + namedChoice.getBody());

        // allowed_tools constrains the model to a predefined set; a tool ref is
        // a String (shorthand for {"type":"function","name":...}) or a verbatim
        // JSONObject. This is the one object form the docs accept alongside
        // deferred tool loading.
        OpenRouterResponsesRequest allowedToolsChoice = client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .input("What is the weather in Berlin?")
                .addFunctionTool("get_weather", "Get the weather",
                        new JSONObject("{\"type\":\"object\",\"properties\":{}}"))
                .addFunctionTool("get_time", "Get the current time",
                        new JSONObject("{\"type\":\"object\",\"properties\":{}}"))
                .toolChoiceAllowedTools("auto", "get_weather",
                        new JSONObject("{\"type\":\"function\",\"name\":\"get_time\"}"))
                .build();
        System.out.println("Allowed-tools tool_choice:  " + allowedToolsChoice.getBody());

        // Tool-type shorthand {"type":"<type>"} - the bare documented variants
        // web_search_preview, web_search_preview_2025_03_11, apply_patch, shell.
        // apply_patch / shell force the tool entries whose tools[].type is
        // OpenRouterApplyPatchServerTool.TOOL_TYPE / OpenRouterShellServerTool.TOOL_TYPE.
        // web_search_preview forces a tools[] entry of that same bare variant -
        // it does NOT pair with OpenRouterWebSearchServerTool (openrouter:web_search).
        OpenRouterResponsesRequest typeChoice = client.responses()
                .model("openai/gpt-6-luna")
                .input("Rewrite this function to be iterative.")
                .addTool(OpenRouterApplyPatchServerTool.builder().build().toJson())
                .toolChoiceType("apply_patch")
                .build();
        System.out.println("Tool-type tool_choice:      " + typeChoice.getBody());

        // OpenAI-native tool types on the Responses tools array (the published
        // schema declares them here, not on chat): custom (client-executed,
        // freeform output - the result comes back as function_call_output with
        // the original call_id, and async(true) lets the model keep working),
        // MCP (third-party tool server, allowed_tools narrows the exposed
        // tools), code_interpreter (sandbox; files land in client.containers()),
        // computer_use_preview and file_search. All of them are added via
        // addTool(...toJson()); OpenRouterCustomTool deliberately does not
        // implement OpenRouterServerTool so it cannot reach chat by accident.
        OpenRouterResponsesRequest nativeTools = client.responses()
                .model("openai/gpt-6-luna")
                .input("Search my files for the Q3 numbers, then run a quick check.")
                .addTool(OpenRouterCustomTool.grammar("emit_record",
                        "record: \"{\" name \"}\"", "lark").toJson())
                .addTool(OpenRouterMcpServerTool.builder("my-server")
                        .serverUrl("https://example.com/mcp")
                        .allowedTools("search", "fetch")
                        .requireApproval("never")
                        .build()
                        .toJson())
                .addTool(OpenRouterCodeInterpreterServerTool.builder()
                        .containerAuto()
                        .build()
                        .toJson())
                .addTool(OpenRouterComputerUseServerTool.builder(1024, 768, "linux").build().toJson())
                .addTool(OpenRouterFileSearchServerTool.builder("vs_abc123")
                        .maxNumResults(5)
                        .filter("author", "eq", "Alice")
                        .build()
                        .toJson())
                .addTool(OpenRouterNamespaceTool.builder(
                                "multi_agent_v1", "Tools for spawning and managing sub-agents.")
                        .addFunctionTool(OpenRouterNamespaceTool.FunctionTool.builder("spawn_agent")
                                .description("Spawn a sub-agent to handle a subtask")
                                .parameters(new JSONObject()
                                        .put("type", "object")
                                        .put("properties", new JSONObject()
                                                .put("goal", new JSONObject().put("type", "string"))))
                                .strict(true)
                                .async(true)
                                .allowedCallers("direct", "programmatic")
                                .build())
                        .addCustomTool(OpenRouterCustomTool.text("emit_agent_note", "Freeform agent note"))
                        .build()
                        .toJson())
                .addTool(OpenRouterLocalShellTool.of().toJson())
                .addTool(OpenRouterNativeShellTool.of().toJson())
                .addTool(OpenRouterNativeApplyPatchTool.of().toJson())
                .addTool(OpenRouterNativeImageGenerationTool.builder()
                        .quality("high")
                        .outputFormat("png")
                        .background("transparent")
                        .inputFidelity("high")
                        .build()
                        .toJson())
                .build();
        System.out.println("OpenAI-native tools body:  " + nativeTools.getBody());

        // Continuing a tool conversation: the API is stateless
        // (previous_response_id is rejected), so the second turn REPLAYS the
        // first turn's items in input. OpenRouterInputItem has typed factories
        // for the round-trip basics - functionCall / functionCallOutput (the
        // output must carry the call_id of the call), outputMessage and
        // reasoning (pass the signature back UNMODIFIED - providers verify it)
        // and itemReference. Anything else stays on addInputItem(JSONObject).
        //
        // Turn 1: ask with the tool declared; the response's output() carries
        // the message / reasoning / function_call items to replay.
        OpenRouterResponsesRequest turnOne = client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .addMessage("user", "What is the weather in San Francisco?")
                .addFunctionTool("get_weather", "Get the weather",
                        new JSONObject("{\"type\":\"object\",\"properties\":{}}"))
                .build();
        System.out.println("Tool-call turn 1:          " + turnOne.getBody());

        // Turn 2: replay the prior items (ids/signature as returned) and send
        // the tool result as functionCallOutput with the same call_id. Resend
        // the tool definitions - the request carries the full state. The
        // optional phase field (commentary / final_answer) should be preserved
        // on assistant messages for gpt-5.3-codex+ follow-ups; the typed
        // outputMessage does not carry it, so that replay uses raw().
        OpenRouterResponsesRequest continued = client.responses()
                .model("deepseek/deepseek-v4-flash-0731")
                .addFunctionTool("get_weather", "Get the weather",
                        new JSONObject("{\"type\":\"object\",\"properties\":{}}"))
                .addInput(OpenRouterInputItem.itemReference("msg-prior-question"))
                .addInput(OpenRouterInputItem.outputMessage("msg-0",
                        "Hello! How can I help you today?"))
                .addInput(OpenRouterInputItem.raw(new JSONObject()
                        .put("type", "message")
                        .put("role", "assistant")
                        .put("id", "msg-1")
                        .put("status", "completed")
                        .put("phase", "final_answer")
                        .put("content", new org.json.JSONArray()
                                .put(new JSONObject()
                                        .put("type", "output_text")
                                        .put("text", "I will check the weather for you.")))))
                .addInput(OpenRouterInputItem.reasoning("reasoning-1",
                        "Checked the forecast", "sig-from-turn-one=="))
                .addInput(OpenRouterInputItem.functionCall("call-1", "get_weather",
                        "{\"location\":\"San Francisco\"}"))
                // ... execute the tool yourself, then send the result back:
                .addInput(OpenRouterInputItem.functionCallOutput("call-1",
                        "{\"temperature\":72,\"conditions\":\"sunny\"}"))
                .build();
        System.out.println("Tool-call continuation:    " + continued.getBody());
    }
}
