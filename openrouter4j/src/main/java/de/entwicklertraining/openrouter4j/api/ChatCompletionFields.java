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
 * Every body field of {@code POST /chat/completions} as a typed setter, the base of the handwritten builder.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public abstract class ChatCompletionFields<B extends ChatCompletionFields<B, R>, R extends ApiRequest<?>> extends ApiRequestBuilderBase<B, R> {

    /** Fields set through the typed setters of this class. */
    protected final JSONObject specFields = new JSONObject();

    protected ChatCompletionFields(ApiClient client) {
        super(client);
    }

    @SuppressWarnings("unchecked")
    private B self() {
        return (B) this;
    }

    /** Sets {@code cache_control}.  */
    public B cacheControl(AnthropicCacheControlDirective value) {
        Json.put(specFields, "cache_control", value);
        return self();
    }

    /** Sets {@code cache_control}.  */
    public B cacheControl(UnaryOperator<AnthropicCacheControlDirective.Builder> spec) {
        Json.put(specFields, "cache_control", spec.apply(AnthropicCacheControlDirective.builder()).build());
        return self();
    }

    /** Sets {@code debug}.  */
    public B debug(ChatDebugOptions value) {
        Json.put(specFields, "debug", value);
        return self();
    }

    /** Sets {@code debug}.  */
    public B debug(UnaryOperator<ChatDebugOptions.Builder> spec) {
        Json.put(specFields, "debug", spec.apply(ChatDebugOptions.builder()).build());
        return self();
    }

    /** Sets {@code deferred_tools}.  */
    public B deferredTools(DeferredToolsControl value) {
        Json.put(specFields, "deferred_tools", value);
        return self();
    }

    /** Sets {@code deferred_tools}.  */
    public B deferredTools(UnaryOperator<DeferredToolsControl.Builder> spec) {
        Json.put(specFields, "deferred_tools", spec.apply(DeferredToolsControl.builder()).build());
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code frequency_penalty}. */
    public B frequencyPenaltyNull() {
        specFields.put("frequency_penalty", JSONObject.NULL);
        return self();
    }

    /** Sets {@code image_config}. Provider-specific image configuration options. Keys and values vary by model/provider. See https://openrouter.ai/docs/guides/overview/multimodal/image-generation for more details. */
    public B imageConfig(Map<String, ImageConfigValue> value) {
        Json.put(specFields, "image_config", value);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code logit_bias}. */
    public B logitBiasNull() {
        specFields.put("logit_bias", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code logprobs}. */
    public B logprobsNull() {
        specFields.put("logprobs", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code max_completion_tokens}. */
    public B maxCompletionTokensNull() {
        specFields.put("max_completion_tokens", JSONObject.NULL);
        return self();
    }

    /** Sets {@code max_tokens}. Maximum tokens (deprecated, use max_completion_tokens). Note: some providers enforce a minimum of 16. */
    public B maxTokens(Long value) {
        Json.put(specFields, "max_tokens", value);
        return self();
    }

    /** Sets {@code max_tokens}. Maximum tokens (deprecated, use max_completion_tokens). Note: some providers enforce a minimum of 16. */
    public B maxTokens(long value) {
        Json.put(specFields, "max_tokens", value);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code max_tokens}. */
    public B maxTokensNull() {
        specFields.put("max_tokens", JSONObject.NULL);
        return self();
    }

    /** Sets {@code messages}. List of messages for the conversation */
    public B messages(ChatMessages... values) {
        Json.put(specFields, "messages", java.util.Arrays.asList(values));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code min_p}. */
    public B minPNull() {
        specFields.put("min_p", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code parallel_tool_calls}. */
    public B parallelToolCallsNull() {
        specFields.put("parallel_tool_calls", JSONObject.NULL);
        return self();
    }

    /** Sets {@code plugins}. Plugins you want to enable for this request, including their settings. */
    public B plugins(ChatRequestPluginsItem... values) {
        Json.put(specFields, "plugins", java.util.Arrays.asList(values));
        return self();
    }

    /** Sets {@code prediction}.  */
    public B prediction(Prediction value) {
        Json.put(specFields, "prediction", value);
        return self();
    }

    /** Sets {@code prediction}.  */
    public B prediction(UnaryOperator<Prediction.Builder> spec) {
        Json.put(specFields, "prediction", spec.apply(Prediction.builder()).build());
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code prediction}. */
    public B predictionNull() {
        specFields.put("prediction", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code presence_penalty}. */
    public B presencePenaltyNull() {
        specFields.put("presence_penalty", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code prompt_cache_key}. */
    public B promptCacheKeyNull() {
        specFields.put("prompt_cache_key", JSONObject.NULL);
        return self();
    }

    /** Sets {@code prompt_cache_options}.  */
    public B promptCacheOptions(PromptCacheOptions value) {
        Json.put(specFields, "prompt_cache_options", value);
        return self();
    }

    /** Sets {@code prompt_cache_options}.  */
    public B promptCacheOptions(UnaryOperator<PromptCacheOptions.Builder> spec) {
        Json.put(specFields, "prompt_cache_options", spec.apply(PromptCacheOptions.builder()).build());
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code prompt_cache_options}. */
    public B promptCacheOptionsNull() {
        specFields.put("prompt_cache_options", JSONObject.NULL);
        return self();
    }

    /** Sets {@code provider}.  */
    public B provider(ProviderPreferences value) {
        Json.put(specFields, "provider", value);
        return self();
    }

    /** Sets {@code provider}.  */
    public B provider(UnaryOperator<ProviderPreferences.Builder> spec) {
        Json.put(specFields, "provider", spec.apply(ProviderPreferences.builder()).build());
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code provider}. */
    public B providerNull() {
        specFields.put("provider", JSONObject.NULL);
        return self();
    }

    /** Sets {@code reasoning}.  */
    public B reasoning(ChatRequestReasoning value) {
        Json.put(specFields, "reasoning", value);
        return self();
    }

    /** Sets {@code reasoning}.  */
    public B reasoning(UnaryOperator<ChatRequestReasoning.Builder> spec) {
        Json.put(specFields, "reasoning", spec.apply(ChatRequestReasoning.builder()).build());
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code reasoning_effort}. */
    public B reasoningEffortNull() {
        specFields.put("reasoning_effort", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code repetition_penalty}. */
    public B repetitionPenaltyNull() {
        specFields.put("repetition_penalty", JSONObject.NULL);
        return self();
    }

    /** Sets {@code response_format}.  */
    public B responseFormat(ChatRequestResponseFormat value) {
        Json.put(specFields, "response_format", value);
        return self();
    }

    /** Sets {@code response_format}.  */
    public B responseFormat(ChatFormatTextConfig value) {
        Json.put(specFields, "response_format", ChatRequestResponseFormat.of(value));
        return self();
    }

    /** Sets {@code response_format}.  */
    public B responseFormat(ChatFormatJsonObjectConfig value) {
        Json.put(specFields, "response_format", ChatRequestResponseFormat.of(value));
        return self();
    }

    /** Sets {@code response_format}.  */
    public B responseFormat(ChatFormatJsonSchemaConfig value) {
        Json.put(specFields, "response_format", ChatRequestResponseFormat.of(value));
        return self();
    }

    /** Sets {@code response_format}.  */
    public B responseFormat(ChatFormatGrammarConfig value) {
        Json.put(specFields, "response_format", ChatRequestResponseFormat.of(value));
        return self();
    }

    /** Sets {@code response_format}.  */
    public B responseFormat(ChatFormatPythonConfig value) {
        Json.put(specFields, "response_format", ChatRequestResponseFormat.of(value));
        return self();
    }

    /** Sets {@code route}.  */
    @Deprecated
    public B route(DeprecatedRoute value) {
        Json.put(specFields, "route", value);
        return self();
    }

    /** Sets {@code route}.  */
    @Deprecated
    public B route(String value) {
        Json.put(specFields, "route", DeprecatedRoute.of(value));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code route}. */
    public B routeNull() {
        specFields.put("route", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code seed}. */
    public B seedNull() {
        specFields.put("seed", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code service_tier}. */
    public B serviceTierNull() {
        specFields.put("service_tier", JSONObject.NULL);
        return self();
    }

    /** Sets {@code stop}.  */
    public B stop(ChatRequestStop value) {
        Json.put(specFields, "stop", value);
        return self();
    }

    /** Sets {@code stop}.  */
    public B stop(String value) {
        Json.put(specFields, "stop", ChatRequestStop.of(value));
        return self();
    }

    /** Sets {@code stop}.  */
    public B stop(List<String> value) {
        Json.put(specFields, "stop", ChatRequestStop.ofListString(value));
        return self();
    }

    /** Sets {@code stop}.  */
    public B stop(String... values) {
        Json.put(specFields, "stop", ChatRequestStop.ofListString(java.util.Arrays.asList(values)));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code stop}. */
    public B stopNull() {
        specFields.put("stop", JSONObject.NULL);
        return self();
    }

    /** Sets {@code stop_server_tools_when}. Stop conditions for the server-tool agent loop. Any condition firing halts the loop (OR logic). When set, this overrides `max_tool_calls`. When a condition fires while the model is still emitting tool calls, the pending tool calls are executed and one final turn is made with tool calls disabled so the response ends with a natural-language answer instead of an unfinished tool call. */
    public B stopServerToolsWhen(StopServerToolsWhenCondition... values) {
        Json.put(specFields, "stop_server_tools_when", java.util.Arrays.asList(values));
        return self();
    }

    /** Sets {@code stream_options}.  */
    public B streamOptions(ChatStreamOptions value) {
        Json.put(specFields, "stream_options", value);
        return self();
    }

    /** Sets {@code stream_options}.  */
    public B streamOptions(UnaryOperator<ChatStreamOptions.Builder> spec) {
        Json.put(specFields, "stream_options", spec.apply(ChatStreamOptions.builder()).build());
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code stream_options}. */
    public B streamOptionsNull() {
        specFields.put("stream_options", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code temperature}. */
    public B temperatureNull() {
        specFields.put("temperature", JSONObject.NULL);
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(ChatToolChoice value) {
        Json.put(specFields, "tool_choice", value);
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(ChatNamedToolChoice value) {
        Json.put(specFields, "tool_choice", ChatToolChoice.of(value));
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(ChatServerToolChoice value) {
        Json.put(specFields, "tool_choice", ChatToolChoice.of(value));
        return self();
    }

    /** Sets {@code tools}. Available tools for function calling */
    public B tools(ChatFunctionTool... values) {
        Json.put(specFields, "tools", java.util.Arrays.asList(values));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code top_a}. */
    public B topANull() {
        specFields.put("top_a", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code top_k}. */
    public B topKNull() {
        specFields.put("top_k", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code top_logprobs}. */
    public B topLogprobsNull() {
        specFields.put("top_logprobs", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code top_p}. */
    public B topPNull() {
        specFields.put("top_p", JSONObject.NULL);
        return self();
    }

    /** Sets {@code trace}.  */
    public B trace(TraceConfig value) {
        Json.put(specFields, "trace", value);
        return self();
    }

    /** Sets {@code trace}.  */
    public B trace(UnaryOperator<TraceConfig.Builder> spec) {
        Json.put(specFields, "trace", spec.apply(TraceConfig.builder()).build());
        return self();
    }

    /** Sets {@code verbosity}. How long and detailed the answer is: low, medium, high, xhigh or max; OpenRouter documents medium as the default. On Anthropic models it is sent as output_config.effort, where xhigh needs Claude 4.7 Opus or later and max Claude 4.6 Opus or later. Not every model supports it, see the model's supported_parameters. */
    public B verbosity(String value) {
        Json.put(specFields, "verbosity", value);
        return self();
    }

    /** Sets {@code include_reasoning}. Deprecated alias for reasoning.exclude: true stands for reasoning: {}, false for reasoning: {exclude: true}. Prefer reasoning. */
    @Deprecated
    public B includeReasoning(Boolean value) {
        Json.put(specFields, "include_reasoning", value);
        return self();
    }

    /** Sets {@code include_reasoning}. Deprecated alias for reasoning.exclude: true stands for reasoning: {}, false for reasoning: {exclude: true}. Prefer reasoning. */
    @Deprecated
    public B includeReasoning(boolean value) {
        Json.put(specFields, "include_reasoning", value);
        return self();
    }

    /** Sets {@code web_search_options}.  */
    public B webSearchOptions(ChatRequestWebSearchOptions value) {
        Json.put(specFields, "web_search_options", value);
        return self();
    }

    /** Sets {@code web_search_options}.  */
    public B webSearchOptions(UnaryOperator<ChatRequestWebSearchOptions.Builder> spec) {
        Json.put(specFields, "web_search_options", spec.apply(ChatRequestWebSearchOptions.builder()).build());
        return self();
    }

    /** Sets any body field, for options newer than this library. */
    public B set(String field, Object value) {
        Json.put(specFields, field, value);
        return self();
    }
}
