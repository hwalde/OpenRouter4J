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
 * Create a preset from a messages request body: {@code POST /presets/{slug}/messages}
 *
 * <p>Creates a preset (or a new version of an existing one) from an inference request body. Only fields that overlap with the preset config are persisted; other fields (e.g. `messages`, `stream`, `prompt`) are silently ignored. Requires a read-write [management key](/docs/guides/overview/auth/management-api-keys); inference API keys are rejected.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreatePresetsMessagesRequest extends OpenRouterRequest<CreatePresetsMessagesResponse> {

    private final String url;
    private final String body;

    private CreatePresetsMessagesRequest(Builder b) {
        super(b);
        this.url = "/presets/" + Json.segment(b.slug) + "/messages" + b.query;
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
    public CreatePresetsMessagesResponse createResponse(String responseBody) {
        return new CreatePresetsMessagesResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String slug) {
        return new Builder(client, slug);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreatePresetsMessagesRequest> {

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

        /** Sets {@code compaction}.  */
        public Builder compaction(AnthropicOnDemandCompaction value) {
            Json.put(json, "compaction", value);
            return this;
        }

        /** Sets {@code compaction}.  */
        public Builder compaction(UnaryOperator<AnthropicOnDemandCompaction.Builder> spec) {
            Json.put(json, "compaction", spec.apply(AnthropicOnDemandCompaction.builder()).build());
            return this;
        }

        /** Sets {@code context_management}.  */
        public Builder contextManagement(MessagesRequestContextManagement value) {
            Json.put(json, "context_management", value);
            return this;
        }

        /** Sets {@code context_management}.  */
        public Builder contextManagement(UnaryOperator<MessagesRequestContextManagement.Builder> spec) {
            Json.put(json, "context_management", spec.apply(MessagesRequestContextManagement.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code context_management}. */
        public Builder contextManagementNull() {
            json.put("context_management", JSONObject.NULL);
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

        /** Sets {@code fallbacks}. Fallback models to try if the primary model fails or refuses, in order. Handled by OpenRouter multi-model routing rather than Anthropic server-side fallbacks; cannot be combined with `models`. Each entry accepts only `model`. Maximum of 3 entries. */
        public Builder fallbacks(List<MessagesFallbackParam> value) {
            Json.put(json, "fallbacks", value);
            return this;
        }

        /** Sets {@code fallbacks}. Fallback models to try if the primary model fails or refuses, in order. Handled by OpenRouter multi-model routing rather than Anthropic server-side fallbacks; cannot be combined with `models`. Each entry accepts only `model`. Maximum of 3 entries. */
        public Builder fallbacks(MessagesFallbackParam... values) {
            Json.put(json, "fallbacks", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code fallbacks}. Fallback models to try if the primary model fails or refuses, in order. Handled by OpenRouter multi-model routing rather than Anthropic server-side fallbacks; cannot be combined with `models`. Each entry accepts only `model`. Maximum of 3 entries. */
        public Builder addFallback(MessagesFallbackParam value) {
            Json.add(json, "fallbacks", value);
            return this;
        }

        /** Adds one entry to {@code fallbacks}. Fallback models to try if the primary model fails or refuses, in order. Handled by OpenRouter multi-model routing rather than Anthropic server-side fallbacks; cannot be combined with `models`. Each entry accepts only `model`. Maximum of 3 entries. */
        public Builder addFallback(UnaryOperator<MessagesFallbackParam.Builder> spec) {
            Json.add(json, "fallbacks", spec.apply(MessagesFallbackParam.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code fallbacks}. */
        public Builder fallbacksNull() {
            json.put("fallbacks", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_tokens}.  */
        public Builder maxTokens(Long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sets {@code max_tokens}.  */
        public Builder maxTokens(long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sets {@code mcp_servers}. MCP servers whose tools the model can call. OpenRouter runs them as openrouter:mcp server tools in its own loop, so the response carries no mcp_tool_use or mcp_tool_result blocks for their calls. Without deferred_tools, entries without a connection_id are ignored. */
        public Builder mcpServers(List<MessagesMcpServer> value) {
            Json.put(json, "mcp_servers", value);
            return this;
        }

        /** Sets {@code mcp_servers}. MCP servers whose tools the model can call. OpenRouter runs them as openrouter:mcp server tools in its own loop, so the response carries no mcp_tool_use or mcp_tool_result blocks for their calls. Without deferred_tools, entries without a connection_id are ignored. */
        public Builder mcpServers(MessagesMcpServer... values) {
            Json.put(json, "mcp_servers", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code mcp_servers}. MCP servers whose tools the model can call. OpenRouter runs them as openrouter:mcp server tools in its own loop, so the response carries no mcp_tool_use or mcp_tool_result blocks for their calls. Without deferred_tools, entries without a connection_id are ignored. */
        public Builder addMcpServer(MessagesMcpServer value) {
            Json.add(json, "mcp_servers", value);
            return this;
        }

        /** Adds one entry to {@code mcp_servers}. MCP servers whose tools the model can call. OpenRouter runs them as openrouter:mcp server tools in its own loop, so the response carries no mcp_tool_use or mcp_tool_result blocks for their calls. Without deferred_tools, entries without a connection_id are ignored. */
        public Builder addMcpServer(UnaryOperator<MessagesMcpServer.Builder> spec) {
            Json.add(json, "mcp_servers", spec.apply(MessagesMcpServer.builder()).build());
            return this;
        }

        /** Sets {@code messages}.  */
        public Builder messages(List<MessagesMessageParam> value) {
            Json.put(json, "messages", value);
            return this;
        }

        /** Sets {@code messages}.  */
        public Builder messages(MessagesMessageParam... values) {
            Json.put(json, "messages", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code messages}.  */
        public Builder addMessage(MessagesMessageParam value) {
            Json.add(json, "messages", value);
            return this;
        }

        /** Adds one entry to {@code messages}.  */
        public Builder addMessage(UnaryOperator<MessagesMessageParam.Builder> spec) {
            Json.add(json, "messages", spec.apply(MessagesMessageParam.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code messages}. */
        public Builder messagesNull() {
            json.put("messages", JSONObject.NULL);
            return this;
        }

        /** Sets {@code metadata}.  */
        public Builder metadata(MessagesRequestMetadata value) {
            Json.put(json, "metadata", value);
            return this;
        }

        /** Sets {@code metadata}.  */
        public Builder metadata(UnaryOperator<MessagesRequestMetadata.Builder> spec) {
            Json.put(json, "metadata", spec.apply(MessagesRequestMetadata.builder()).build());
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

        /** Sets {@code output_config}.  */
        public Builder outputConfig(MessagesOutputConfig value) {
            Json.put(json, "output_config", value);
            return this;
        }

        /** Sets {@code output_config}.  */
        public Builder outputConfig(UnaryOperator<MessagesOutputConfig.Builder> spec) {
            Json.put(json, "output_config", spec.apply(MessagesOutputConfig.builder()).build());
            return this;
        }

        /** Sets {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder plugins(List<MessagesRequestPluginsItem> value) {
            Json.put(json, "plugins", value);
            return this;
        }

        /** Sets {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder plugins(MessagesRequestPluginsItem... values) {
            Json.put(json, "plugins", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(MessagesRequestPluginsItem value) {
            Json.add(json, "plugins", value);
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(AutoRouterPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(AutoBetaRouterPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ModerationPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(WebSearchPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(WebFetchPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(FileParserPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ResponseHealingPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ContextCompressionPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ParetoRouterPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(FusionPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(SwitchyardRouterPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(JevRouterPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(AlignmentPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code plugins}. Plugins you want to enable for this request, including their settings. */
        public Builder addPlugin(ArmorPlugin value) {
            Json.add(json, "plugins", MessagesRequestPluginsItem.of(value));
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

        /** Sets {@code safeguards}.  */
        public Builder safeguards(List<AnthropicSafeguard> value) {
            Json.put(json, "safeguards", value);
            return this;
        }

        /** Sets {@code safeguards}.  */
        public Builder safeguards(AnthropicSafeguard... values) {
            Json.put(json, "safeguards", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code safeguards}.  */
        public Builder addSafeguard(AnthropicSafeguard value) {
            Json.add(json, "safeguards", value);
            return this;
        }

        /** Adds one entry to {@code safeguards}.  */
        public Builder addSafeguard(UnaryOperator<AnthropicSafeguard.Builder> spec) {
            Json.add(json, "safeguards", spec.apply(AnthropicSafeguard.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code safeguards}. */
        public Builder safeguardsNull() {
            json.put("safeguards", JSONObject.NULL);
            return this;
        }

        /** Sets {@code service_tier}.  */
        public Builder serviceTier(String value) {
            Json.put(json, "service_tier", value);
            return this;
        }

        /** Sets {@code session_id}. A unique identifier for grouping related requests (e.g., a conversation or agent workflow). When provided, OpenRouter uses it as the sticky routing key, routing all requests in the session to the same provider to maximize prompt cache hits. Also used for observability grouping. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters. */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sets {@code speed}. Controls output generation speed. When set to `fast`, uses a higher-speed inference configuration at premium pricing. Defaults to `standard` when omitted. */
        public Builder speed(AnthropicSpeed value) {
            Json.put(json, "speed", value);
            return this;
        }

        /** Sets {@code speed}. Controls output generation speed. When set to `fast`, uses a higher-speed inference configuration at premium pricing. Defaults to `standard` when omitted. */
        public Builder speed(String value) {
            Json.put(json, "speed", AnthropicSpeed.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code speed}. */
        public Builder speedNull() {
            json.put("speed", JSONObject.NULL);
            return this;
        }

        /** Sets {@code stop_sequences}.  */
        public Builder stopSequences(List<String> value) {
            Json.put(json, "stop_sequences", value);
            return this;
        }

        /** Sets {@code stop_sequences}.  */
        public Builder stopSequences(String... values) {
            Json.put(json, "stop_sequences", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code stop_sequences}.  */
        public Builder addStopSequence(String value) {
            Json.add(json, "stop_sequences", value);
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

        /** Sets {@code system}.  */
        public Builder system(MessagesRequestSystem value) {
            Json.put(json, "system", value);
            return this;
        }

        /** Sets {@code system}.  */
        public Builder system(String value) {
            Json.put(json, "system", MessagesRequestSystem.of(value));
            return this;
        }

        /** Sets {@code system}.  */
        public Builder system(List<AnthropicTextBlockParam> value) {
            Json.put(json, "system", MessagesRequestSystem.ofListAnthropicTextBlockParam(value));
            return this;
        }

        /** Sets {@code system}.  */
        public Builder system(AnthropicTextBlockParam... values) {
            Json.put(json, "system", MessagesRequestSystem.ofListAnthropicTextBlockParam(java.util.Arrays.asList(values)));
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

        /** Sets {@code thinking}.  */
        public Builder thinking(MessagesRequestThinking value) {
            Json.put(json, "thinking", value);
            return this;
        }

        /** Sets {@code thinking}.  */
        public Builder thinking(MessagesRequestThinkingEnabled value) {
            Json.put(json, "thinking", MessagesRequestThinking.of(value));
            return this;
        }

        /** Sets {@code thinking}.  */
        public Builder thinking(MessagesRequestThinkingDisabled value) {
            Json.put(json, "thinking", MessagesRequestThinking.of(value));
            return this;
        }

        /** Sets {@code thinking}.  */
        public Builder thinking(MessagesRequestThinkingAdaptive value) {
            Json.put(json, "thinking", MessagesRequestThinking.of(value));
            return this;
        }

        /** Sets {@code thinking}.  */
        public Builder thinking(MessagesRequestThinkingBetweenTools value) {
            Json.put(json, "thinking", MessagesRequestThinking.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(MessagesRequestToolChoice value) {
            Json.put(json, "tool_choice", value);
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(MessagesRequestToolChoiceAuto value) {
            Json.put(json, "tool_choice", MessagesRequestToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(MessagesRequestToolChoiceAny value) {
            Json.put(json, "tool_choice", MessagesRequestToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(MessagesRequestToolChoiceNone value) {
            Json.put(json, "tool_choice", MessagesRequestToolChoice.of(value));
            return this;
        }

        /** Sets {@code tool_choice}.  */
        public Builder toolChoice(MessagesRequestToolChoiceTool value) {
            Json.put(json, "tool_choice", MessagesRequestToolChoice.of(value));
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(List<MessagesRequestToolsItem> value) {
            Json.put(json, "tools", value);
            return this;
        }

        /** Sets {@code tools}.  */
        public Builder tools(MessagesRequestToolsItem... values) {
            Json.put(json, "tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(MessagesRequestToolsItem value) {
            Json.add(json, "tools", value);
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(MessagesRequestToolsItemCustom value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(MessagesRequestToolsItemBash20250124 value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(MessagesRequestToolsItemTextEditor20250124 value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(MessagesRequestToolsItemWebSearch20250305 value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(MessagesRequestToolsItemWebSearch20260209 value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(MessagesRequestToolsItemAdvisor20260301 value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(BashServerTool value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(DatetimeServerTool value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ImageGenerationServerToolOpenRouter value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(MessagesSearchModelsServerTool value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(WebFetchServerTool value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(OpenRouterWebSearchServerTool value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(MessagesRequestToolsItemWithType value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(AnthropicToolSearchToolBm25 value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(AnthropicToolSearchToolRegex value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ShellServerToolOpenRouter value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code tools}.  */
        public Builder addTool(ToolSearchServerTool value) {
            Json.add(json, "tools", MessagesRequestToolsItem.of(value));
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
        public CreatePresetsMessagesRequest build() {
            if (whole == null) {

                Json.require(json, "messages");

                Json.require(json, "model");

            }

            return new CreatePresetsMessagesRequest(this);
        }

        @Override
        public CreatePresetsMessagesResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreatePresetsMessagesResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreatePresetsMessagesResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
