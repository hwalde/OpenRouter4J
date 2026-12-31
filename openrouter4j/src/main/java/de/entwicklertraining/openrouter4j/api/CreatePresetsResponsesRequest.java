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
 * Create a preset from a responses request body: {@code POST /presets/{slug}/responses}
 *
 * <p>Creates a preset (or a new version of an existing one) from an inference request body. Only fields that overlap with the preset config are persisted; other fields (e.g. `messages`, `stream`, `prompt`) are silently ignored. Requires a read-write [management key](/docs/guides/overview/auth/management-api-keys); inference API keys are rejected.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreatePresetsResponsesRequest extends OpenRouterRequest<CreatePresetsResponsesResponse> {

    private final String url;
    private final String body;

    private CreatePresetsResponsesRequest(Builder b) {
        super(b);
        this.url = "/presets/" + Json.segment(b.slug) + "/responses" + b.query;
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
    public CreatePresetsResponsesResponse createResponse(String responseBody) {
        return new CreatePresetsResponsesResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String slug) {
        return new Builder(client, slug);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreatePresetsResponsesRequest> {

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

        /** Sets {@code access_programs}.  */
        public Builder accessPrograms(ResponsesRequestAccessPrograms value) {
            Json.put(json, "access_programs", value);
            return this;
        }

        /** Sets {@code access_programs}.  */
        public Builder accessPrograms(UnaryOperator<ResponsesRequestAccessPrograms.Builder> spec) {
            Json.put(json, "access_programs", spec.apply(ResponsesRequestAccessPrograms.builder()).build());
            return this;
        }

        /** Sets {@code background}.  */
        public Builder background(Boolean value) {
            Json.put(json, "background", value);
            return this;
        }

        /** Sets {@code background}.  */
        public Builder background(boolean value) {
            Json.put(json, "background", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code background}. */
        public Builder backgroundNull() {
            json.put("background", JSONObject.NULL);
            return this;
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

        /** Sets {@code context_management}. Server-side context management (compaction). Supported for OpenAI models served by OpenAI or Azure, which return `compaction` output items. Providers translated to another API format drop it. Replay returned `compaction` items in `input` on later turns. */
        public Builder contextManagement(List<ResponsesContextManagement> value) {
            Json.put(json, "context_management", value);
            return this;
        }

        /** Sets {@code context_management}. Server-side context management (compaction). Supported for OpenAI models served by OpenAI or Azure, which return `compaction` output items. Providers translated to another API format drop it. Replay returned `compaction` items in `input` on later turns. */
        public Builder contextManagement(ResponsesContextManagement... values) {
            Json.put(json, "context_management", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code context_management}. Server-side context management (compaction). Supported for OpenAI models served by OpenAI or Azure, which return `compaction` output items. Providers translated to another API format drop it. Replay returned `compaction` items in `input` on later turns. */
        public Builder addContextManagement(ResponsesContextManagement value) {
            Json.add(json, "context_management", value);
            return this;
        }

        /** Adds one entry to {@code context_management}. Server-side context management (compaction). Supported for OpenAI models served by OpenAI or Azure, which return `compaction` output items. Providers translated to another API format drop it. Replay returned `compaction` items in `input` on later turns. */
        public Builder addContextManagement(UnaryOperator<ResponsesContextManagement.Builder> spec) {
            Json.add(json, "context_management", spec.apply(ResponsesContextManagement.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code context_management}. */
        public Builder contextManagementNull() {
            json.put("context_management", JSONObject.NULL);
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

        /** Sets {@code frequency_penalty}.  */
        public Builder frequencyPenalty(Double value) {
            Json.put(json, "frequency_penalty", value);
            return this;
        }

        /** Sets {@code frequency_penalty}.  */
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

        /** Sets {@code include}.  */
        public Builder include(List<ResponseIncludesEnum> value) {
            Json.put(json, "include", value);
            return this;
        }

        /** Sets {@code include}.  */
        public Builder include(ResponseIncludesEnum... values) {
            Json.put(json, "include", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code include}.  */
        public Builder include(String... values) {
            Json.put(json, "include", java.util.Arrays.stream(values).map(ResponseIncludesEnum::of).toList());
            return this;
        }

        /** Adds one entry to {@code include}.  */
        public Builder addInclude(ResponseIncludesEnum value) {
            Json.add(json, "include", value);
            return this;
        }

        /** Adds one entry to {@code include}.  */
        public Builder addInclude(String value) {
            Json.add(json, "include", ResponseIncludesEnum.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code include}. */
        public Builder includeNull() {
            json.put("include", JSONObject.NULL);
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(Inputs value) {
            Json.put(json, "input", value);
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(String value) {
            Json.put(json, "input", Inputs.of(value));
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(List<InputsObjectListItem> value) {
            Json.put(json, "input", Inputs.ofListInputsObjectListItem(value));
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(InputsObjectListItem... values) {
            Json.put(json, "input", Inputs.ofListInputsObjectListItem(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(String value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code instructions}. */
        public Builder instructionsNull() {
            json.put("instructions", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_output_tokens}.  */
        public Builder maxOutputTokens(Long value) {
            Json.put(json, "max_output_tokens", value);
            return this;
        }

        /** Sets {@code max_output_tokens}.  */
        public Builder maxOutputTokens(long value) {
            Json.put(json, "max_output_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_output_tokens}. */
        public Builder maxOutputTokensNull() {
            json.put("max_output_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_tool_calls}. Maximum number of server-tool (e.g. `openrouter:web_search`) agent steps the model may take during a request. Defaults to 30, which is also the maximum. Ignored when `stop_server_tools_when` is set. */
        public Builder maxToolCalls(Long value) {
            Json.put(json, "max_tool_calls", value);
            return this;
        }

        /** Sets {@code max_tool_calls}. Maximum number of server-tool (e.g. `openrouter:web_search`) agent steps the model may take during a request. Defaults to 30, which is also the maximum. Ignored when `stop_server_tools_when` is set. */
        public Builder maxToolCalls(long value) {
            Json.put(json, "max_tool_calls", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_tool_calls}. */
        public Builder maxToolCallsNull() {
            json.put("max_tool_calls", JSONObject.NULL);
            return this;
        }

        /** Sets {@code metadata}. Metadata key-value pairs for the request. Keys must be ≤64 characters and cannot contain brackets. Values must be ≤512 characters. Maximum 16 pairs allowed. */
        public Builder metadata(Map<String, String> value) {
            Json.put(json, "metadata", value);
            return this;
        }

        /** Adds one entry to {@code metadata}. Metadata key-value pairs for the request. Keys must be ≤64 characters and cannot contain brackets. Values must be ≤512 characters. Maximum 16 pairs allowed. */
        public Builder addMetadata(String key, String value) {
            Json.entry(json, "metadata", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code metadata}. */
        public Builder metadataNull() {
            json.put("metadata", JSONObject.NULL);
            return this;
        }

        /** Sets {@code modalities}. Output modalities for the response. Supported values are "text" and "image". */
        public Builder modalities(List<OutputModalityEnum> value) {
            Json.put(json, "modalities", value);
            return this;
        }

        /** Sets {@code modalities}. Output modalities for the response. Supported values are "text" and "image". */
        public Builder modalities(OutputModalityEnum... values) {
            Json.put(json, "modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code modalities}. Output modalities for the response. Supported values are "text" and "image". */
        public Builder modalities(String... values) {
            Json.put(json, "modalities", java.util.Arrays.stream(values).map(OutputModalityEnum::of).toList());
            return this;
        }

        /** Adds one entry to {@code modalities}. Output modalities for the response. Supported values are "text" and "image". */
        public Builder addModality(OutputModalityEnum value) {
            Json.add(json, "modalities", value);
            return this;
        }

        /** Adds one entry to {@code modalities}. Output modalities for the response. Supported values are "text" and "image". */
        public Builder addModality(String value) {
            Json.add(json, "modalities", OutputModalityEnum.of(value));
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code models}.  */
        public Builder models(List<String> value) {
            Json.put(json, "models", value);
            return this;
        }

        /** Sets {@code models}.  */
        public Builder models(String... values) {
            Json.put(json, "models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code models}.  */
        public Builder addModel(String value) {
            Json.add(json, "models", value);
            return this;
        }

        /** Sets {@code parallel_tool_calls}.  */
        public Builder parallelToolCalls(Boolean value) {
            Json.put(json, "parallel_tool_calls", value);
            return this;
        }

        /** Sets {@code parallel_tool_calls}.  */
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
        public Builder plugins(List<ResponsesRequestPluginsItem> value) {
            Json.put(json, "plugins", value);
            return this;
        }

        /** Sets {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder plugins(ResponsesRequestPluginsItem... values) {
            Json.put(json, "plugins", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ResponsesRequestPluginsItem value) {
            Json.add(json, "plugins", value);
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(AutoRouterPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(AutoBetaRouterPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ModerationPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(WebSearchPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(WebFetchPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(FileParserPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ResponseHealingPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ContextCompressionPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ParetoRouterPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(FusionPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(SwitchyardRouterPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(JevRouterPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(AlignmentPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ArmorPlugin value) {
            Json.add(json, "plugins", ResponsesRequestPluginsItem.of(value));
            return this;
        }

        /** Sets {@code presence_penalty}.  */
        public Builder presencePenalty(Double value) {
            Json.put(json, "presence_penalty", value);
            return this;
        }

        /** Sets {@code presence_penalty}.  */
        public Builder presencePenalty(double value) {
            Json.put(json, "presence_penalty", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code presence_penalty}. */
        public Builder presencePenaltyNull() {
            json.put("presence_penalty", JSONObject.NULL);
            return this;
        }

        /** Sets {@code previous_response_id}. Not supported on this proxy. Each response request is independent: no responses are stored, so a previous response cannot be referenced. Requests with a non-null value are rejected with a 400 error. Send the full conversation history in `input` instead. */
        public Builder previousResponseId(Object value) {
            Json.put(json, "previous_response_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code previous_response_id}. */
        public Builder previousResponseIdNull() {
            json.put("previous_response_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code prompt}.  */
        public Builder prompt(StoredPromptTemplate value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets {@code prompt}.  */
        public Builder prompt(UnaryOperator<StoredPromptTemplate.Builder> spec) {
            Json.put(json, "prompt", spec.apply(StoredPromptTemplate.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prompt}. */
        public Builder promptNull() {
            json.put("prompt", JSONObject.NULL);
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
        public Builder reasoning(ReasoningConfig value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(UnaryOperator<ReasoningConfig.Builder> spec) {
            Json.put(json, "reasoning", spec.apply(ReasoningConfig.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reasoning}. */
        public Builder reasoningNull() {
            json.put("reasoning", JSONObject.NULL);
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

        /** Sets {@code safety_identifier}. Recommended per-end-user identifier for abuse isolation. Use a stable ID, hash, or pseudonym. When a provider requires a user identity, OpenRouter folds it into the hashed identity sent upstream and never forwards it raw. If omitted, requests use an account-level identity, so provider policy blocks can affect the whole account. */
        public Builder safetyIdentifier(String value) {
            Json.put(json, "safety_identifier", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code safety_identifier}. */
        public Builder safetyIdentifierNull() {
            json.put("safety_identifier", JSONObject.NULL);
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
        public Builder stop(ResponsesRequestStop value) {
            Json.put(json, "stop", value);
            return this;
        }

        /** Sets {@code stop}.  */
        public Builder stop(String value) {
            Json.put(json, "stop", ResponsesRequestStop.of(value));
            return this;
        }

        /** Sets {@code stop}.  */
        public Builder stop(List<String> value) {
            Json.put(json, "stop", ResponsesRequestStop.ofListString(value));
            return this;
        }

        /** Sets {@code stop}.  */
        public Builder stop(String... values) {
            Json.put(json, "stop", ResponsesRequestStop.ofListString(java.util.Arrays.asList(values)));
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

        /** Sets {@code store}.  */
        public Builder store(Boolean value) {
            Json.put(json, "store", value);
            return this;
        }

        /** Sets {@code store}.  */
        public Builder store(boolean value) {
            Json.put(json, "store", value);
            return this;
        }

        /** Sets {@code stream}.  */
        public Builder stream(Boolean value) {
            Json.put(json, "stream", value);
            return this;
        }

        /** Sets {@code stream}.  */
        public Builder stream(boolean value) {
            Json.put(json, "stream", value);
            return this;
        }

        /** Sets {@code temperature}.  */
        public Builder temperature(Double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code temperature}.  */
        public Builder temperature(double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code temperature}. */
        public Builder temperatureNull() {
            json.put("temperature", JSONObject.NULL);
            return this;
        }

        /** Sets {@code text}.  */
        public Builder text(TextExtendedConfig value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets {@code text}.  */
        public Builder text(UnaryOperator<TextExtendedConfig.Builder> spec) {
            Json.put(json, "text", spec.apply(TextExtendedConfig.builder()).build());
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(OpenAIResponsesToolChoice value) {
            Json.put(json, "tool_choice", value);
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(String value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(OpenAIResponsesToolChoiceFunction value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(OpenAIResponsesToolChoiceWithType value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(ToolChoiceAllowed value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(OpenAIResponsesToolChoiceApplyPatch value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(OpenAIResponsesToolChoiceShell value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(ToolChoiceMcp value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(ToolChoiceCustom value) {
            Json.put(json, "tool_choice", OpenAIResponsesToolChoice.of(value));
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(List<ResponsesRequestToolsItem> value) {
            Json.put(json, "tools", value);
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(ResponsesRequestToolsItem... values) {
            Json.put(json, "tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ResponsesRequestToolsItem value) {
            Json.add(json, "tools", value);
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ResponsesRequestToolsItemObject value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(PreviewWebSearchServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(Preview20250311WebSearchServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(LegacyWebSearchServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(WebSearchServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(FileSearchServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ComputerUseServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CodeInterpreterServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(McpServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ImageGenerationServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CodexLocalShellTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ShellServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ApplyPatchServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(CustomTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(NamespaceTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(AdvisorServerToolOpenRouter value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(SubagentServerToolOpenRouter value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(DatetimeServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(FilesServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(FusionServerToolOpenRouter value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ImageGenerationServerToolOpenRouter value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(SearchModelsServerToolOpenRouter value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(WebFetchServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(WebSearchServerToolOpenRouter value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ApplyPatchServerToolOpenRouter value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(BashServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ShellServerToolOpenRouter value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ToolSearchServerTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(McpServerToolOpenRouter value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ClockTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(VideoReadTool value) {
            Json.add(json, "tools", ResponsesRequestToolsItem.of(value));
            return this;
        }

        /** Sets {@code top_k}.  */
        public Builder topK(Long value) {
            Json.put(json, "top_k", value);
            return this;
        }

        /** Sets {@code top_k}.  */
        public Builder topK(long value) {
            Json.put(json, "top_k", value);
            return this;
        }

        /** Sets {@code top_logprobs}.  */
        public Builder topLogprobs(Long value) {
            Json.put(json, "top_logprobs", value);
            return this;
        }

        /** Sets {@code top_logprobs}.  */
        public Builder topLogprobs(long value) {
            Json.put(json, "top_logprobs", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code top_logprobs}. */
        public Builder topLogprobsNull() {
            json.put("top_logprobs", JSONObject.NULL);
            return this;
        }

        /** Sets {@code top_p}.  */
        public Builder topP(Double value) {
            Json.put(json, "top_p", value);
            return this;
        }

        /** Sets {@code top_p}.  */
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

        /** Sets {@code truncation}.  */
        public Builder truncation(OpenAIResponsesTruncation value) {
            Json.put(json, "truncation", value);
            return this;
        }

        /** Sets {@code truncation}.  */
        public Builder truncation(String value) {
            Json.put(json, "truncation", OpenAIResponsesTruncation.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code truncation}. */
        public Builder truncationNull() {
            json.put("truncation", JSONObject.NULL);
            return this;
        }

        /** Sets {@code user}. A unique identifier representing your end-user, which helps distinguish between different users of your app. This allows your app to identify specific users in case of abuse reports, preventing your entire app from being affected by the actions of individual users. Maximum of 256 characters. */
        public Builder user(String value) {
            Json.put(json, "user", value);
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
        public CreatePresetsResponsesRequest build() {
            if (whole == null) {

            }

            return new CreatePresetsResponsesRequest(this);
        }

        @Override
        public CreatePresetsResponsesResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreatePresetsResponsesResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreatePresetsResponsesResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
