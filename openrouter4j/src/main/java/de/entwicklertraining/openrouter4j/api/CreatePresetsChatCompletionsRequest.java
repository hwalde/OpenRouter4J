package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.api.base.streaming.SSEStreamProcessor;
import de.entwicklertraining.api.base.streaming.StreamingFormat;
import de.entwicklertraining.api.base.streaming.StreamingInfo;
import de.entwicklertraining.api.base.streaming.StreamingResponseHandler;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Create a preset from a chat-completions request body: {@code POST /presets/{slug}/chat/completions}
 *
 * <p>Creates a preset (or a new version of an existing one) from an inference request body. Only fields that overlap with the preset config are persisted; other fields (e.g. `messages`, `stream`, `prompt`) are silently ignored. Requires a read-write [management key](/docs/guides/overview/auth/management-api-keys); inference API keys are rejected.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreatePresetsChatCompletionsRequest extends OpenRouterRequest<CreatePresetsChatCompletionsResponse> {

    private final String url;
    private final String body;

    private CreatePresetsChatCompletionsRequest(Builder b) {
        super(b);
        this.url = "/presets/" + Json.segment(b.slug) + "/chat/completions" + b.query;
        this.body = Json.text(b.whole != null ? b.whole : b.json);
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public CreatePresetsChatCompletionsResponse createResponse(String responseBody) {
        return new CreatePresetsChatCompletionsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String slug) {
        return new Builder(client, slug);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreatePresetsChatCompletionsRequest> {

        private final OpenRouterClient client;
        private final String slug;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String slug) {
            super(client);
            this.client = client;
            this.slug = slug;

        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(AnthropicCacheControlDirective value) {
            Json.put(json, "cache_control", value);
            return this;
        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(UnaryOperator<AnthropicCacheControlDirective.Builder> spec) {
            Json.put(json, "cache_control", spec.apply(AnthropicCacheControlDirective.builder()).build());
            return this;
        }

        /** Sets {@code debug}.  */
        public Builder debug(ChatDebugOptions value) {
            Json.put(json, "debug", value);
            return this;
        }

        /** Sets {@code debug}.  */
        public Builder debug(UnaryOperator<ChatDebugOptions.Builder> spec) {
            Json.put(json, "debug", spec.apply(ChatDebugOptions.builder()).build());
            return this;
        }

        /** Sets {@code deferred_tools}.  */
        public Builder deferredTools(DeferredToolsControl value) {
            Json.put(json, "deferred_tools", value);
            return this;
        }

        /** Sets {@code deferred_tools}.  */
        public Builder deferredTools(UnaryOperator<DeferredToolsControl.Builder> spec) {
            Json.put(json, "deferred_tools", spec.apply(DeferredToolsControl.builder()).build());
            return this;
        }

        /** Sets {@code frequency_penalty}. Frequency penalty (-2.0 to 2.0) */
        public Builder frequencyPenalty(Double value) {
            Json.put(json, "frequency_penalty", value);
            return this;
        }

        /** Sets {@code frequency_penalty}. Frequency penalty (-2.0 to 2.0) */
        public Builder frequencyPenalty(double value) {
            Json.put(json, "frequency_penalty", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code frequency_penalty}. */
        public Builder frequencyPenaltyNull() {
            json.put("frequency_penalty", JSONObject.NULL);
            return this;
        }

        /** Sets {@code image_config}. Provider-specific image configuration options. Keys and values vary by model/provider. See https://openrouter.ai/docs/guides/overview/multimodal/image-generation for more details. */
        public Builder imageConfig(Map<String, ImageConfigValue> value) {
            Json.put(json, "image_config", value);
            return this;
        }

        /** Adds one entry to {@code image_config}. Provider-specific image configuration options. Keys and values vary by model/provider. See https://openrouter.ai/docs/guides/overview/multimodal/image-generation for more details. */
        public Builder addImageConfig(String key, ImageConfigValue value) {
            Json.entry(json, "image_config", key, value);
            return this;
        }

        /** Adds one entry to {@code image_config}. Provider-specific image configuration options. Keys and values vary by model/provider. See https://openrouter.ai/docs/guides/overview/multimodal/image-generation for more details. */
        public Builder addImageConfig(String key, String value) {
            Json.entry(json, "image_config", key, ImageConfigValue.of(value));
            return this;
        }

        /** Adds one entry to {@code image_config}. Provider-specific image configuration options. Keys and values vary by model/provider. See https://openrouter.ai/docs/guides/overview/multimodal/image-generation for more details. */
        public Builder addImageConfig(String key, Double value) {
            Json.entry(json, "image_config", key, ImageConfigValue.of(value));
            return this;
        }

        /** Adds one entry to {@code image_config}. Provider-specific image configuration options. Keys and values vary by model/provider. See https://openrouter.ai/docs/guides/overview/multimodal/image-generation for more details. */
        public Builder addImageConfig(String key, Boolean value) {
            Json.entry(json, "image_config", key, ImageConfigValue.of(value));
            return this;
        }

        /** Sets {@code logit_bias}. Token logit bias adjustments */
        public Builder logitBias(Map<String, Double> value) {
            Json.put(json, "logit_bias", value);
            return this;
        }

        /** Adds one entry to {@code logit_bias}. Token logit bias adjustments */
        public Builder addLogitBia(String key, Double value) {
            Json.entry(json, "logit_bias", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code logit_bias}. */
        public Builder logitBiasNull() {
            json.put("logit_bias", JSONObject.NULL);
            return this;
        }

        /** Sets {@code logprobs}. Return log probabilities */
        public Builder logprobs(Boolean value) {
            Json.put(json, "logprobs", value);
            return this;
        }

        /** Sets {@code logprobs}. Return log probabilities */
        public Builder logprobs(boolean value) {
            Json.put(json, "logprobs", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code logprobs}. */
        public Builder logprobsNull() {
            json.put("logprobs", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Maximum tokens in completion */
        public Builder maxCompletionTokens(Long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Maximum tokens in completion */
        public Builder maxCompletionTokens(long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_completion_tokens}. */
        public Builder maxCompletionTokensNull() {
            json.put("max_completion_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_tokens}. Maximum tokens (deprecated, use max_completion_tokens). Note: some providers enforce a minimum of 16. */
        public Builder maxTokens(Long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sets {@code max_tokens}. Maximum tokens (deprecated, use max_completion_tokens). Note: some providers enforce a minimum of 16. */
        public Builder maxTokens(long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_tokens}. */
        public Builder maxTokensNull() {
            json.put("max_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code messages}. List of messages for the conversation */
        public Builder messages(List<ChatMessages> value) {
            Json.put(json, "messages", value);
            return this;
        }

        /** Sets {@code messages}. List of messages for the conversation */
        public Builder messages(ChatMessages... values) {
            Json.put(json, "messages", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code messages}. List of messages for the conversation */
        public Builder addMessage(ChatMessages value) {
            Json.add(json, "messages", value);
            return this;
        }

        /** Adds one entry to {@code messages}. List of messages for the conversation */
        public Builder addMessage(ChatSystemMessage value) {
            Json.add(json, "messages", ChatMessages.of(value));
            return this;
        }

        /** Adds one entry to {@code messages}. List of messages for the conversation */
        public Builder addMessage(ChatUserMessage value) {
            Json.add(json, "messages", ChatMessages.of(value));
            return this;
        }

        /** Adds one entry to {@code messages}. List of messages for the conversation */
        public Builder addMessage(ChatDeveloperMessage value) {
            Json.add(json, "messages", ChatMessages.of(value));
            return this;
        }

        /** Adds one entry to {@code messages}. List of messages for the conversation */
        public Builder addMessage(ChatAssistantMessage value) {
            Json.add(json, "messages", ChatMessages.of(value));
            return this;
        }

        /** Adds one entry to {@code messages}. List of messages for the conversation */
        public Builder addMessage(ChatToolMessage value) {
            Json.add(json, "messages", ChatMessages.of(value));
            return this;
        }

        /** Sets {@code metadata}. Key-value pairs for additional object information (max 16 pairs, 64 char keys, 512 char values) */
        public Builder metadata(Map<String, String> value) {
            Json.put(json, "metadata", value);
            return this;
        }

        /** Adds one entry to {@code metadata}. Key-value pairs for additional object information (max 16 pairs, 64 char keys, 512 char values) */
        public Builder addMetadata(String key, String value) {
            Json.entry(json, "metadata", key, value);
            return this;
        }

        /** Sets {@code min_p}. Minimum probability threshold relative to the most likely token. Tokens with probability below min_p * (probability of top token) are filtered out. Not all providers support this parameter. */
        public Builder minP(Double value) {
            Json.put(json, "min_p", value);
            return this;
        }

        /** Sets {@code min_p}. Minimum probability threshold relative to the most likely token. Tokens with probability below min_p * (probability of top token) are filtered out. Not all providers support this parameter. */
        public Builder minP(double value) {
            Json.put(json, "min_p", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code min_p}. */
        public Builder minPNull() {
            json.put("min_p", JSONObject.NULL);
            return this;
        }

        /** Sets {@code modalities}. Output modalities for the response. Supported values are "text", "image", and "audio". */
        public Builder modalities(List<String> value) {
            Json.put(json, "modalities", value);
            return this;
        }

        /** Sets {@code modalities}. Output modalities for the response. Supported values are "text", "image", and "audio". */
        public Builder modalities(String... values) {
            Json.put(json, "modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code modalities}. Output modalities for the response. Supported values are "text", "image", and "audio". */
        public Builder addModality(String value) {
            Json.add(json, "modalities", value);
            return this;
        }

        /** Sets {@code model}. Model to use for completion */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code models}. Models to use for completion */
        public Builder models(List<String> value) {
            Json.put(json, "models", value);
            return this;
        }

        /** Sets {@code models}. Models to use for completion */
        public Builder models(String... values) {
            Json.put(json, "models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code models}. Models to use for completion */
        public Builder addModel(String value) {
            Json.add(json, "models", value);
            return this;
        }

        /** Sets {@code parallel_tool_calls}. Whether to enable parallel function calling during tool use. When true, the model may generate multiple tool calls in a single response. */
        public Builder parallelToolCalls(Boolean value) {
            Json.put(json, "parallel_tool_calls", value);
            return this;
        }

        /** Sets {@code parallel_tool_calls}. Whether to enable parallel function calling during tool use. When true, the model may generate multiple tool calls in a single response. */
        public Builder parallelToolCalls(boolean value) {
            Json.put(json, "parallel_tool_calls", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code parallel_tool_calls}. */
        public Builder parallelToolCallsNull() {
            json.put("parallel_tool_calls", JSONObject.NULL);
            return this;
        }

        /** Sets {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder plugins(List<ChatRequestPluginsItem> value) {
            Json.put(json, "plugins", value);
            return this;
        }

        /** Sets {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder plugins(ChatRequestPluginsItem... values) {
            Json.put(json, "plugins", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ChatRequestPluginsItem value) {
            Json.add(json, "plugins", value);
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(AutoRouterPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(AutoBetaRouterPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ModerationPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(WebSearchPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(WebFetchPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(FileParserPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ResponseHealingPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ContextCompressionPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ParetoRouterPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(FusionPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(SwitchyardRouterPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(JevRouterPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(AlignmentPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ArmorPlugin value) {
            Json.add(json, "plugins", ChatRequestPluginsItem.of(value));
            return this;
        }

        /** Sets {@code prediction}.  */
        public Builder prediction(Prediction value) {
            Json.put(json, "prediction", value);
            return this;
        }

        /** Sets {@code prediction}.  */
        public Builder prediction(UnaryOperator<Prediction.Builder> spec) {
            Json.put(json, "prediction", spec.apply(Prediction.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prediction}. */
        public Builder predictionNull() {
            json.put("prediction", JSONObject.NULL);
            return this;
        }

        /** Sets {@code presence_penalty}. Presence penalty (-2.0 to 2.0) */
        public Builder presencePenalty(Double value) {
            Json.put(json, "presence_penalty", value);
            return this;
        }

        /** Sets {@code presence_penalty}. Presence penalty (-2.0 to 2.0) */
        public Builder presencePenalty(double value) {
            Json.put(json, "presence_penalty", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code presence_penalty}. */
        public Builder presencePenaltyNull() {
            json.put("presence_penalty", JSONObject.NULL);
            return this;
        }

        /** Sets {@code prompt_cache_key}.  */
        public Builder promptCacheKey(String value) {
            Json.put(json, "prompt_cache_key", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prompt_cache_key}. */
        public Builder promptCacheKeyNull() {
            json.put("prompt_cache_key", JSONObject.NULL);
            return this;
        }

        /** Sets {@code prompt_cache_options}.  */
        public Builder promptCacheOptions(PromptCacheOptions value) {
            Json.put(json, "prompt_cache_options", value);
            return this;
        }

        /** Sets {@code prompt_cache_options}.  */
        public Builder promptCacheOptions(UnaryOperator<PromptCacheOptions.Builder> spec) {
            Json.put(json, "prompt_cache_options", spec.apply(PromptCacheOptions.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prompt_cache_options}. */
        public Builder promptCacheOptionsNull() {
            json.put("prompt_cache_options", JSONObject.NULL);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(ProviderPreferences value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(UnaryOperator<ProviderPreferences.Builder> spec) {
            Json.put(json, "provider", spec.apply(ProviderPreferences.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider}. */
        public Builder providerNull() {
            json.put("provider", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(ChatRequestReasoning value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(UnaryOperator<ChatRequestReasoning.Builder> spec) {
            Json.put(json, "reasoning", spec.apply(ChatRequestReasoning.builder()).build());
            return this;
        }

        /** Sets {@code reasoning_effort}. Shorthand for setting reasoning effort. Equivalent to setting reasoning.effort. Cannot be used simultaneously with reasoning.effort if they differ. */
        public Builder reasoningEffort(String value) {
            Json.put(json, "reasoning_effort", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reasoning_effort}. */
        public Builder reasoningEffortNull() {
            json.put("reasoning_effort", JSONObject.NULL);
            return this;
        }

        /** Sets {@code repetition_penalty}. Penalizes tokens based on how much they have already appeared in the text. A value of 1.0 means no penalty. Values above 1.0 penalize repeated tokens more strongly. Not all providers support this parameter. */
        public Builder repetitionPenalty(Double value) {
            Json.put(json, "repetition_penalty", value);
            return this;
        }

        /** Sets {@code repetition_penalty}. Penalizes tokens based on how much they have already appeared in the text. A value of 1.0 means no penalty. Values above 1.0 penalize repeated tokens more strongly. Not all providers support this parameter. */
        public Builder repetitionPenalty(double value) {
            Json.put(json, "repetition_penalty", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code repetition_penalty}. */
        public Builder repetitionPenaltyNull() {
            json.put("repetition_penalty", JSONObject.NULL);
            return this;
        }

        /** Sets {@code response_format}.  */
        public Builder responseFormat(ChatRequestResponseFormat value) {
            Json.put(json, "response_format", value);
            return this;
        }

        /** Sets {@code response_format}.  */
        public Builder responseFormat(ChatFormatTextConfig value) {
            Json.put(json, "response_format", ChatRequestResponseFormat.of(value));
            return this;
        }

        /** Sets {@code response_format}.  */
        public Builder responseFormat(ChatFormatJsonObjectConfig value) {
            Json.put(json, "response_format", ChatRequestResponseFormat.of(value));
            return this;
        }

        /** Sets {@code response_format}.  */
        public Builder responseFormat(ChatFormatJsonSchemaConfig value) {
            Json.put(json, "response_format", ChatRequestResponseFormat.of(value));
            return this;
        }

        /** Sets {@code response_format}.  */
        public Builder responseFormat(ChatFormatGrammarConfig value) {
            Json.put(json, "response_format", ChatRequestResponseFormat.of(value));
            return this;
        }

        /** Sets {@code response_format}.  */
        public Builder responseFormat(ChatFormatPythonConfig value) {
            Json.put(json, "response_format", ChatRequestResponseFormat.of(value));
            return this;
        }

        /** Sets {@code route}.  */
        @Deprecated
        public Builder route(DeprecatedRoute value) {
            Json.put(json, "route", value);
            return this;
        }

        /** Sets {@code route}.  */
        @Deprecated
        public Builder route(String value) {
            Json.put(json, "route", DeprecatedRoute.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code route}. */
        public Builder routeNull() {
            json.put("route", JSONObject.NULL);
            return this;
        }

        /** Sets {@code seed}. Random seed for deterministic outputs */
        public Builder seed(Long value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code seed}. Random seed for deterministic outputs */
        public Builder seed(long value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code seed}. */
        public Builder seedNull() {
            json.put("seed", JSONObject.NULL);
            return this;
        }

        /** Sets {@code service_tier}. The service tier to use for processing this request. `fast` is accepted as an alias for `priority`. `ultrafast` prefers ultrafast endpoints and falls back to `priority`, then default endpoints. */
        public Builder serviceTier(String value) {
            Json.put(json, "service_tier", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code service_tier}. */
        public Builder serviceTierNull() {
            json.put("service_tier", JSONObject.NULL);
            return this;
        }

        /** Sets {@code session_id}. A unique identifier for grouping related requests (e.g., a conversation or agent workflow). When provided, OpenRouter uses it as the sticky routing key, routing all requests in the session to the same provider to maximize prompt cache hits. Also used for observability grouping. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters. */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sets {@code stop}.  */
        public Builder stop(ChatRequestStop value) {
            Json.put(json, "stop", value);
            return this;
        }

        /** Sets {@code stop}.  */
        public Builder stop(String value) {
            Json.put(json, "stop", ChatRequestStop.of(value));
            return this;
        }

        /** Sets {@code stop}.  */
        public Builder stop(List<String> value) {
            Json.put(json, "stop", ChatRequestStop.ofListString(value));
            return this;
        }

        /** Sets {@code stop}.  */
        public Builder stop(String... values) {
            Json.put(json, "stop", ChatRequestStop.ofListString(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code stop}. */
        public Builder stopNull() {
            json.put("stop", JSONObject.NULL);
            return this;
        }

        /** Sets {@code stop_server_tools_when}. Stop conditions for the server-tool agent loop. Any condition firing halts the loop (OR logic). When set, this overrides `max_tool_calls`. When a condition fires while the model is still emitting tool calls, the pending tool calls are executed and one final turn is made with tool calls disabled so the response ends with a natural-language answer instead of an unfinished tool call. */
        public Builder stopServerToolsWhen(List<StopServerToolsWhenCondition> value) {
            Json.put(json, "stop_server_tools_when", value);
            return this;
        }

        /** Sets {@code stop_server_tools_when}. Stop conditions for the server-tool agent loop. Any condition firing halts the loop (OR logic). When set, this overrides `max_tool_calls`. When a condition fires while the model is still emitting tool calls, the pending tool calls are executed and one final turn is made with tool calls disabled so the response ends with a natural-language answer instead of an unfinished tool call. */
        public Builder stopServerToolsWhen(StopServerToolsWhenCondition... values) {
            Json.put(json, "stop_server_tools_when", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code stop_server_tools_when}. Stop conditions for the server-tool agent loop. Any condition firing halts the loop (OR logic). When set, this overrides `max_tool_calls`. When a condition fires while the model is still emitting tool calls, the pending tool calls are executed and one final turn is made with tool calls disabled so the response ends with a natural-language answer instead of an unfinished tool call. */
        public Builder addStopServerToolsWhen(StopServerToolsWhenCondition value) {
            Json.add(json, "stop_server_tools_when", value);
            return this;
        }

        /** Adds one entry to {@code stop_server_tools_when}. Stop conditions for the server-tool agent loop. Any condition firing halts the loop (OR logic). When set, this overrides `max_tool_calls`. When a condition fires while the model is still emitting tool calls, the pending tool calls are executed and one final turn is made with tool calls disabled so the response ends with a natural-language answer instead of an unfinished tool call. */
        public Builder addStopServerToolsWhen(StopServerToolsWhenStepCountIs value) {
            Json.add(json, "stop_server_tools_when", StopServerToolsWhenCondition.of(value));
            return this;
        }

        /** Adds one entry to {@code stop_server_tools_when}. Stop conditions for the server-tool agent loop. Any condition firing halts the loop (OR logic). When set, this overrides `max_tool_calls`. When a condition fires while the model is still emitting tool calls, the pending tool calls are executed and one final turn is made with tool calls disabled so the response ends with a natural-language answer instead of an unfinished tool call. */
        public Builder addStopServerToolsWhen(StopServerToolsWhenHasToolCall value) {
            Json.add(json, "stop_server_tools_when", StopServerToolsWhenCondition.of(value));
            return this;
        }

        /** Adds one entry to {@code stop_server_tools_when}. Stop conditions for the server-tool agent loop. Any condition firing halts the loop (OR logic). When set, this overrides `max_tool_calls`. When a condition fires while the model is still emitting tool calls, the pending tool calls are executed and one final turn is made with tool calls disabled so the response ends with a natural-language answer instead of an unfinished tool call. */
        public Builder addStopServerToolsWhen(StopServerToolsWhenMaxTokensUsed value) {
            Json.add(json, "stop_server_tools_when", StopServerToolsWhenCondition.of(value));
            return this;
        }

        /** Adds one entry to {@code stop_server_tools_when}. Stop conditions for the server-tool agent loop. Any condition firing halts the loop (OR logic). When set, this overrides `max_tool_calls`. When a condition fires while the model is still emitting tool calls, the pending tool calls are executed and one final turn is made with tool calls disabled so the response ends with a natural-language answer instead of an unfinished tool call. */
        public Builder addStopServerToolsWhen(StopServerToolsWhenMaxCost value) {
            Json.add(json, "stop_server_tools_when", StopServerToolsWhenCondition.of(value));
            return this;
        }

        /** Adds one entry to {@code stop_server_tools_when}. Stop conditions for the server-tool agent loop. Any condition firing halts the loop (OR logic). When set, this overrides `max_tool_calls`. When a condition fires while the model is still emitting tool calls, the pending tool calls are executed and one final turn is made with tool calls disabled so the response ends with a natural-language answer instead of an unfinished tool call. */
        public Builder addStopServerToolsWhen(StopServerToolsWhenFinishReasonIs value) {
            Json.add(json, "stop_server_tools_when", StopServerToolsWhenCondition.of(value));
            return this;
        }

        /** Sets {@code stream}. Enable streaming response */
        public Builder stream(Boolean value) {
            Json.put(json, "stream", value);
            return this;
        }

        /** Sets {@code stream}. Enable streaming response */
        public Builder stream(boolean value) {
            Json.put(json, "stream", value);
            return this;
        }

        /** Sets {@code stream_options}.  */
        public Builder streamOptions(ChatStreamOptions value) {
            Json.put(json, "stream_options", value);
            return this;
        }

        /** Sets {@code stream_options}.  */
        public Builder streamOptions(UnaryOperator<ChatStreamOptions.Builder> spec) {
            Json.put(json, "stream_options", spec.apply(ChatStreamOptions.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code stream_options}. */
        public Builder streamOptionsNull() {
            json.put("stream_options", JSONObject.NULL);
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature (0-2) */
        public Builder temperature(Double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature (0-2) */
        public Builder temperature(double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code temperature}. */
        public Builder temperatureNull() {
            json.put("temperature", JSONObject.NULL);
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(ChatToolChoice value) {
            Json.put(json, "tool_choice", value);
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(String value) {
            Json.put(json, "tool_choice", ChatToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(ChatNamedToolChoice value) {
            Json.put(json, "tool_choice", ChatToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(ChatServerToolChoice value) {
            Json.put(json, "tool_choice", ChatToolChoice.of(value));
            return this;
        }

        /** Sets {@code tools}. Available tools for function calling */
        public Builder tools(List<ChatFunctionTool> value) {
            Json.put(json, "tools", value);
            return this;
        }

        /** Sets {@code tools}. Available tools for function calling */
        public Builder tools(ChatFunctionTool... values) {
            Json.put(json, "tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(ChatFunctionTool value) {
            Json.add(json, "tools", value);
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(ChatFunctionToolFunction value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(AdvisorServerToolOpenRouter value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(BashServerTool value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(DatetimeServerTool value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(FilesServerTool value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(FusionServerToolOpenRouter value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(ImageGenerationServerToolOpenRouter value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(ChatSearchModelsServerTool value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(SubagentServerToolOpenRouter value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(WebFetchServerTool value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(OpenRouterWebSearchServerTool value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(ChatWebSearchShorthand value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}. Available tools for function calling */
        public Builder addTool(ChatDynamicServerTool value) {
            Json.add(json, "tools", ChatFunctionTool.of(value));
            return this;
        }

        /** Sets {@code top_a}. Consider only tokens with "sufficiently high" probabilities based on the probability of the most likely token. Not all providers support this parameter. */
        public Builder topA(Double value) {
            Json.put(json, "top_a", value);
            return this;
        }

        /** Sets {@code top_a}. Consider only tokens with "sufficiently high" probabilities based on the probability of the most likely token. Not all providers support this parameter. */
        public Builder topA(double value) {
            Json.put(json, "top_a", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code top_a}. */
        public Builder topANull() {
            json.put("top_a", JSONObject.NULL);
            return this;
        }

        /** Sets {@code top_k}. Limits the model to choose from the top K most likely tokens at each step. A value of 1 means the model will always pick the most likely next token. Not all providers support this parameter. */
        public Builder topK(Long value) {
            Json.put(json, "top_k", value);
            return this;
        }

        /** Sets {@code top_k}. Limits the model to choose from the top K most likely tokens at each step. A value of 1 means the model will always pick the most likely next token. Not all providers support this parameter. */
        public Builder topK(long value) {
            Json.put(json, "top_k", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code top_k}. */
        public Builder topKNull() {
            json.put("top_k", JSONObject.NULL);
            return this;
        }

        /** Sets {@code top_logprobs}. Number of top log probabilities to return (0-20) */
        public Builder topLogprobs(Long value) {
            Json.put(json, "top_logprobs", value);
            return this;
        }

        /** Sets {@code top_logprobs}. Number of top log probabilities to return (0-20) */
        public Builder topLogprobs(long value) {
            Json.put(json, "top_logprobs", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code top_logprobs}. */
        public Builder topLogprobsNull() {
            json.put("top_logprobs", JSONObject.NULL);
            return this;
        }

        /** Sets {@code top_p}. Nucleus sampling parameter (0-1) */
        public Builder topP(Double value) {
            Json.put(json, "top_p", value);
            return this;
        }

        /** Sets {@code top_p}. Nucleus sampling parameter (0-1) */
        public Builder topP(double value) {
            Json.put(json, "top_p", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code top_p}. */
        public Builder topPNull() {
            json.put("top_p", JSONObject.NULL);
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(TraceConfig value) {
            Json.put(json, "trace", value);
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(UnaryOperator<TraceConfig.Builder> spec) {
            Json.put(json, "trace", spec.apply(TraceConfig.builder()).build());
            return this;
        }

        /** Sets {@code user}. Per-end-user identifier for abuse isolation. Use a stable ID, hash, or pseudonym. When a provider requires a user identity, OpenRouter folds it into the hashed identity sent upstream and never forwards it raw. If omitted, requests use an account-level identity, so provider policy blocks can affect the whole account. */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Sets {@code verbosity}. How long and detailed the answer is: low, medium, high, xhigh or max; OpenRouter documents medium as the default. On Anthropic models it is sent as output_config.effort, where xhigh needs Claude 4.7 Opus or later and max Claude 4.6 Opus or later. Not every model supports it, see the model's supported_parameters. */
        public Builder verbosity(String value) {
            Json.put(json, "verbosity", value);
            return this;
        }

        /** Sets {@code include_reasoning}. Deprecated alias for reasoning.exclude: true stands for reasoning: {}, false for reasoning: {exclude: true}. Prefer reasoning. */
        @Deprecated
        public Builder includeReasoning(Boolean value) {
            Json.put(json, "include_reasoning", value);
            return this;
        }

        /** Sets {@code include_reasoning}. Deprecated alias for reasoning.exclude: true stands for reasoning: {}, false for reasoning: {exclude: true}. Prefer reasoning. */
        @Deprecated
        public Builder includeReasoning(boolean value) {
            Json.put(json, "include_reasoning", value);
            return this;
        }

        /** Sets {@code web_search_options}.  */
        public Builder webSearchOptions(ChatRequestWebSearchOptions value) {
            Json.put(json, "web_search_options", value);
            return this;
        }

        /** Sets {@code web_search_options}.  */
        public Builder webSearchOptions(UnaryOperator<ChatRequestWebSearchOptions.Builder> spec) {
            Json.put(json, "web_search_options", spec.apply(ChatRequestWebSearchOptions.builder()).build());
            return this;
        }

        /** Sets {@code preset}. Preset reference of the form &#64;preset/{slug}; a bare slug is ignored, and the value is sent as given. On inference, request fields override the preset. */
        public Builder preset(String value) {
            Json.put(json, "preset", value);
            return this;
        }

        /** Query parameter {@code workspace_id}. Workspace to act in. Also accepted as a `workspace_id` field in a JSON request body. Defaults to the key's workspace for a key limited to one workspace, otherwise to the account's default workspace. */
        public Builder workspaceId(String value) {
            query.put("workspace_id", value);
            return this;
        }

        /** Sets any request header; {@code null} removes it. */
        public Builder header(String name, String value) {
            if (value == null) {
                headers.remove(name);
            } else {
                headers.put(name, value);
            }
            return this;
        }

        /** Sets any query parameter, for options newer than this library. */
        public Builder queryParam(String name, Object value) {
            query.put(name, value);
            return this;
        }

        /** Sets any body field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        /** Streams the response: the handler receives the JSON text of every server-sent event. */
        @Override
        public Builder stream(StreamingResponseHandler<?> handler) {
            json.put("stream", true);
            this.streamingInfo = StreamingInfo.builder()
                    .format(StreamingFormat.SERVER_SENT_EVENTS)
                    .handler(OnceCompleteHandler.of(handler))
                    .customProcessor(new SSEStreamProcessor<>(String.class, SSEStreamProcessor.CommonExtractors.RAW_JSON))
                    .build();
            return this;
        }

        @Override
        public CreatePresetsChatCompletionsRequest build() {
            if (whole == null) {

                Json.require(json, "messages");

            }

            return new CreatePresetsChatCompletionsRequest(this);
        }

        @Override
        public CreatePresetsChatCompletionsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreatePresetsChatCompletionsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreatePresetsChatCompletionsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
