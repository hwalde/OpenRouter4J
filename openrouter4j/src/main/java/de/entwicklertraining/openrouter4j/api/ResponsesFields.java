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
 * Every body field of {@code POST /responses} as a typed setter, the base of the handwritten builder.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public abstract class ResponsesFields<B extends ResponsesFields<B, R>, R extends ApiRequest<?>> extends ApiRequestBuilderBase<B, R> {

    /** Fields set through the typed setters of this class. */
    protected final JSONObject specFields = new JSONObject();

    protected ResponsesFields(ApiClient client) {
        super(client);
    }

    @SuppressWarnings("unchecked")
    private B self() {
        return (B) this;
    }

    /** Sets {@code access_programs}.  */
    public B accessPrograms(ResponsesRequestAccessPrograms value) {
        Json.put(specFields, "access_programs", value);
        return self();
    }

    /** Sets {@code access_programs}.  */
    public B accessPrograms(UnaryOperator<ResponsesRequestAccessPrograms.Builder> spec) {
        Json.put(specFields, "access_programs", spec.apply(ResponsesRequestAccessPrograms.builder()).build());
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code background}. */
    public B backgroundNull() {
        specFields.put("background", JSONObject.NULL);
        return self();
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

    /** Sets {@code context_management}. Server-side context management (compaction). Supported for OpenAI models served by OpenAI or Azure, which return `compaction` output items. Providers translated to another API format drop it. Replay returned `compaction` items in `input` on later turns. */
    public B contextManagement(List<ResponsesContextManagement> value) {
        Json.put(specFields, "context_management", value);
        return self();
    }

    /** Sets {@code context_management}. Server-side context management (compaction). Supported for OpenAI models served by OpenAI or Azure, which return `compaction` output items. Providers translated to another API format drop it. Replay returned `compaction` items in `input` on later turns. */
    public B contextManagement(ResponsesContextManagement... values) {
        Json.put(specFields, "context_management", java.util.Arrays.asList(values));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code context_management}. */
    public B contextManagementNull() {
        specFields.put("context_management", JSONObject.NULL);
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

    /** Sets {@code include}.  */
    public B include(ResponseIncludesEnum... values) {
        Json.put(specFields, "include", java.util.Arrays.asList(values));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code include}. */
    public B includeNull() {
        specFields.put("include", JSONObject.NULL);
        return self();
    }

    /** Sets {@code input}.  */
    public B input(Inputs value) {
        Json.put(specFields, "input", value);
        return self();
    }

    /** Sets {@code input}.  */
    public B input(List<InputsObjectListItem> value) {
        Json.put(specFields, "input", Inputs.ofListInputsObjectListItem(value));
        return self();
    }

    /** Sets {@code input}.  */
    public B input(InputsObjectListItem... values) {
        Json.put(specFields, "input", Inputs.ofListInputsObjectListItem(java.util.Arrays.asList(values)));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code instructions}. */
    public B instructionsNull() {
        specFields.put("instructions", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code max_output_tokens}. */
    public B maxOutputTokensNull() {
        specFields.put("max_output_tokens", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code max_tool_calls}. */
    public B maxToolCallsNull() {
        specFields.put("max_tool_calls", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code metadata}. */
    public B metadataNull() {
        specFields.put("metadata", JSONObject.NULL);
        return self();
    }

    /** Sets {@code modalities}. Output modalities for the response. Supported values are "text" and "image". */
    public B modalities(OutputModalityEnum... values) {
        Json.put(specFields, "modalities", java.util.Arrays.asList(values));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code parallel_tool_calls}. */
    public B parallelToolCallsNull() {
        specFields.put("parallel_tool_calls", JSONObject.NULL);
        return self();
    }

    /** Sets {@code plugins}. Plugins you want to enable for this request, including their settings. */
    public B plugins(ResponsesRequestPluginsItem... values) {
        Json.put(specFields, "plugins", java.util.Arrays.asList(values));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code presence_penalty}. */
    public B presencePenaltyNull() {
        specFields.put("presence_penalty", JSONObject.NULL);
        return self();
    }

    /** Sets {@code previous_response_id}. Not supported on this proxy. Each response request is independent: no responses are stored, so a previous response cannot be referenced. Requests with a non-null value are rejected with a 400 error. Send the full conversation history in `input` instead. */
    public B previousResponseId(Object value) {
        Json.put(specFields, "previous_response_id", value);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code previous_response_id}. */
    public B previousResponseIdNull() {
        specFields.put("previous_response_id", JSONObject.NULL);
        return self();
    }

    /** Sets {@code prompt}.  */
    public B prompt(StoredPromptTemplate value) {
        Json.put(specFields, "prompt", value);
        return self();
    }

    /** Sets {@code prompt}.  */
    public B prompt(UnaryOperator<StoredPromptTemplate.Builder> spec) {
        Json.put(specFields, "prompt", spec.apply(StoredPromptTemplate.builder()).build());
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code prompt}. */
    public B promptNull() {
        specFields.put("prompt", JSONObject.NULL);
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
    public B reasoning(ReasoningConfig value) {
        Json.put(specFields, "reasoning", value);
        return self();
    }

    /** Sets {@code reasoning}.  */
    public B reasoning(UnaryOperator<ReasoningConfig.Builder> spec) {
        Json.put(specFields, "reasoning", spec.apply(ReasoningConfig.builder()).build());
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code reasoning}. */
    public B reasoningNull() {
        specFields.put("reasoning", JSONObject.NULL);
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

    /** Sends an explicit JSON {@code null} for {@code safety_identifier}. */
    public B safetyIdentifierNull() {
        specFields.put("safety_identifier", JSONObject.NULL);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code service_tier}. */
    public B serviceTierNull() {
        specFields.put("service_tier", JSONObject.NULL);
        return self();
    }

    /** Sets {@code stop}.  */
    public B stop(ResponsesRequestStop value) {
        Json.put(specFields, "stop", value);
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

    /** Sends an explicit JSON {@code null} for {@code temperature}. */
    public B temperatureNull() {
        specFields.put("temperature", JSONObject.NULL);
        return self();
    }

    /** Sets {@code text}.  */
    public B text(TextExtendedConfig value) {
        Json.put(specFields, "text", value);
        return self();
    }

    /** Sets {@code text}.  */
    public B text(UnaryOperator<TextExtendedConfig.Builder> spec) {
        Json.put(specFields, "text", spec.apply(TextExtendedConfig.builder()).build());
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(OpenAIResponsesToolChoice value) {
        Json.put(specFields, "tool_choice", value);
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(OpenAIResponsesToolChoiceFunction value) {
        Json.put(specFields, "tool_choice", OpenAIResponsesToolChoice.of(value));
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(OpenAIResponsesToolChoiceWithType value) {
        Json.put(specFields, "tool_choice", OpenAIResponsesToolChoice.of(value));
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(ToolChoiceAllowed value) {
        Json.put(specFields, "tool_choice", OpenAIResponsesToolChoice.of(value));
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(OpenAIResponsesToolChoiceApplyPatch value) {
        Json.put(specFields, "tool_choice", OpenAIResponsesToolChoice.of(value));
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(OpenAIResponsesToolChoiceShell value) {
        Json.put(specFields, "tool_choice", OpenAIResponsesToolChoice.of(value));
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(ToolChoiceMcp value) {
        Json.put(specFields, "tool_choice", OpenAIResponsesToolChoice.of(value));
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(ToolChoiceCustom value) {
        Json.put(specFields, "tool_choice", OpenAIResponsesToolChoice.of(value));
        return self();
    }

    /** Sets {@code tools}.  */
    public B tools(List<ResponsesRequestToolsItem> value) {
        Json.put(specFields, "tools", value);
        return self();
    }

    /** Sets {@code tools}.  */
    public B tools(ResponsesRequestToolsItem... values) {
        Json.put(specFields, "tools", java.util.Arrays.asList(values));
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

    /** Sets {@code truncation}.  */
    public B truncation(OpenAIResponsesTruncation value) {
        Json.put(specFields, "truncation", value);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code truncation}. */
    public B truncationNull() {
        specFields.put("truncation", JSONObject.NULL);
        return self();
    }

    /** Sets any body field, for options newer than this library. */
    public B set(String field, Object value) {
        Json.put(specFields, field, value);
        return self();
    }
}
