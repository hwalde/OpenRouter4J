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
 * Every body field of {@code POST /messages} as a typed setter, the base of the handwritten builder.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public abstract class MessagesFields<B extends MessagesFields<B, R>, R extends ApiRequest<?>> extends ApiRequestBuilderBase<B, R> {

    /** Fields set through the typed setters of this class. */
    protected final JSONObject specFields = new JSONObject();

    protected MessagesFields(ApiClient client) {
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

    /** Sets {@code compaction}.  */
    public B compaction(AnthropicOnDemandCompaction value) {
        Json.put(specFields, "compaction", value);
        return self();
    }

    /** Sets {@code compaction}.  */
    public B compaction(UnaryOperator<AnthropicOnDemandCompaction.Builder> spec) {
        Json.put(specFields, "compaction", spec.apply(AnthropicOnDemandCompaction.builder()).build());
        return self();
    }

    /** Sets {@code context_management}.  */
    public B contextManagement(MessagesRequestContextManagement value) {
        Json.put(specFields, "context_management", value);
        return self();
    }

    /** Sets {@code context_management}.  */
    public B contextManagement(UnaryOperator<MessagesRequestContextManagement.Builder> spec) {
        Json.put(specFields, "context_management", spec.apply(MessagesRequestContextManagement.builder()).build());
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code context_management}. */
    public B contextManagementNull() {
        specFields.put("context_management", JSONObject.NULL);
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

    /** Sets {@code fallbacks}. Fallback models to try if the primary model fails or refuses, in order. Handled by OpenRouter multi-model routing rather than Anthropic server-side fallbacks; cannot be combined with `models`. Each entry accepts only `model`. Maximum of 3 entries. */
    public B fallbacks(List<MessagesFallbackParam> value) {
        Json.put(specFields, "fallbacks", value);
        return self();
    }

    /** Sets {@code fallbacks}. Fallback models to try if the primary model fails or refuses, in order. Handled by OpenRouter multi-model routing rather than Anthropic server-side fallbacks; cannot be combined with `models`. Each entry accepts only `model`. Maximum of 3 entries. */
    public B fallbacks(MessagesFallbackParam... values) {
        Json.put(specFields, "fallbacks", java.util.Arrays.asList(values));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code fallbacks}. */
    public B fallbacksNull() {
        specFields.put("fallbacks", JSONObject.NULL);
        return self();
    }

    /** Sets {@code mcp_servers}. MCP servers whose tools the model can call. OpenRouter runs them as openrouter:mcp server tools in its own loop, so the response carries no mcp_tool_use or mcp_tool_result blocks for their calls. Without deferred_tools, entries without a connection_id are ignored. */
    public B mcpServers(List<MessagesMcpServer> value) {
        Json.put(specFields, "mcp_servers", value);
        return self();
    }

    /** Sets {@code mcp_servers}. MCP servers whose tools the model can call. OpenRouter runs them as openrouter:mcp server tools in its own loop, so the response carries no mcp_tool_use or mcp_tool_result blocks for their calls. Without deferred_tools, entries without a connection_id are ignored. */
    public B mcpServers(MessagesMcpServer... values) {
        Json.put(specFields, "mcp_servers", java.util.Arrays.asList(values));
        return self();
    }

    /** Sets {@code messages}.  */
    public B messages(List<MessagesMessageParam> value) {
        Json.put(specFields, "messages", value);
        return self();
    }

    /** Sets {@code messages}.  */
    public B messages(MessagesMessageParam... values) {
        Json.put(specFields, "messages", java.util.Arrays.asList(values));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code messages}. */
    public B messagesNull() {
        specFields.put("messages", JSONObject.NULL);
        return self();
    }

    /** Sets {@code metadata}.  */
    public B metadata(MessagesRequestMetadata value) {
        Json.put(specFields, "metadata", value);
        return self();
    }

    /** Sets {@code metadata}.  */
    public B metadata(UnaryOperator<MessagesRequestMetadata.Builder> spec) {
        Json.put(specFields, "metadata", spec.apply(MessagesRequestMetadata.builder()).build());
        return self();
    }

    /** Sets {@code output_config}.  */
    public B outputConfig(MessagesOutputConfig value) {
        Json.put(specFields, "output_config", value);
        return self();
    }

    /** Sets {@code output_config}.  */
    public B outputConfig(UnaryOperator<MessagesOutputConfig.Builder> spec) {
        Json.put(specFields, "output_config", spec.apply(MessagesOutputConfig.builder()).build());
        return self();
    }

    /** Sets {@code plugins}. Plugins you want to enable for this request, including their settings. */
    public B plugins(List<MessagesRequestPluginsItem> value) {
        Json.put(specFields, "plugins", value);
        return self();
    }

    /** Sets {@code plugins}. Plugins you want to enable for this request, including their settings. */
    public B plugins(MessagesRequestPluginsItem... values) {
        Json.put(specFields, "plugins", java.util.Arrays.asList(values));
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

    /** Sets {@code safeguards}.  */
    public B safeguards(AnthropicSafeguard... values) {
        Json.put(specFields, "safeguards", java.util.Arrays.asList(values));
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code safeguards}. */
    public B safeguardsNull() {
        specFields.put("safeguards", JSONObject.NULL);
        return self();
    }

    /** Sets {@code speed}. Controls output generation speed. When set to `fast`, uses a higher-speed inference configuration at premium pricing. Defaults to `standard` when omitted. */
    public B speed(AnthropicSpeed value) {
        Json.put(specFields, "speed", value);
        return self();
    }

    /** Sends an explicit JSON {@code null} for {@code speed}. */
    public B speedNull() {
        specFields.put("speed", JSONObject.NULL);
        return self();
    }

    /** Sets {@code stop_server_tools_when}. Stop conditions for the server-tool agent loop. Any condition firing halts the loop (OR logic). When set, this overrides `max_tool_calls`. When a condition fires while the model is still emitting tool calls, the pending tool calls are executed and one final turn is made with tool calls disabled so the response ends with a natural-language answer instead of an unfinished tool call. */
    public B stopServerToolsWhen(StopServerToolsWhenCondition... values) {
        Json.put(specFields, "stop_server_tools_when", java.util.Arrays.asList(values));
        return self();
    }

    /** Sets {@code system}.  */
    public B system(MessagesRequestSystem value) {
        Json.put(specFields, "system", value);
        return self();
    }

    /** Sets {@code system}.  */
    public B system(List<AnthropicTextBlockParam> value) {
        Json.put(specFields, "system", MessagesRequestSystem.ofListAnthropicTextBlockParam(value));
        return self();
    }

    /** Sets {@code system}.  */
    public B system(AnthropicTextBlockParam... values) {
        Json.put(specFields, "system", MessagesRequestSystem.ofListAnthropicTextBlockParam(java.util.Arrays.asList(values)));
        return self();
    }

    /** Sets {@code thinking}.  */
    public B thinking(MessagesRequestThinking value) {
        Json.put(specFields, "thinking", value);
        return self();
    }

    /** Sets {@code thinking}.  */
    public B thinking(MessagesRequestThinkingEnabled value) {
        Json.put(specFields, "thinking", MessagesRequestThinking.of(value));
        return self();
    }

    /** Sets {@code thinking}.  */
    public B thinking(MessagesRequestThinkingDisabled value) {
        Json.put(specFields, "thinking", MessagesRequestThinking.of(value));
        return self();
    }

    /** Sets {@code thinking}.  */
    public B thinking(MessagesRequestThinkingAdaptive value) {
        Json.put(specFields, "thinking", MessagesRequestThinking.of(value));
        return self();
    }

    /** Sets {@code thinking}.  */
    public B thinking(MessagesRequestThinkingBetweenTools value) {
        Json.put(specFields, "thinking", MessagesRequestThinking.of(value));
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(MessagesRequestToolChoice value) {
        Json.put(specFields, "tool_choice", value);
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(MessagesRequestToolChoiceAuto value) {
        Json.put(specFields, "tool_choice", MessagesRequestToolChoice.of(value));
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(MessagesRequestToolChoiceAny value) {
        Json.put(specFields, "tool_choice", MessagesRequestToolChoice.of(value));
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(MessagesRequestToolChoiceNone value) {
        Json.put(specFields, "tool_choice", MessagesRequestToolChoice.of(value));
        return self();
    }

    /** Sets {@code tool_choice}.  */
    public B toolChoice(MessagesRequestToolChoiceTool value) {
        Json.put(specFields, "tool_choice", MessagesRequestToolChoice.of(value));
        return self();
    }

    /** Sets {@code tools}.  */
    public B tools(List<MessagesRequestToolsItem> value) {
        Json.put(specFields, "tools", value);
        return self();
    }

    /** Sets {@code tools}.  */
    public B tools(MessagesRequestToolsItem... values) {
        Json.put(specFields, "tools", java.util.Arrays.asList(values));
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

    /** Sets any body field, for options newer than this library. */
    public B set(String field, Object value) {
        Json.put(specFields, field, value);
        return self();
    }
}
