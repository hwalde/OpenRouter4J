package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesRequestToolsItem extends JsonValue {

    private MessagesRequestToolsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestToolsItem of(Object raw) {
        return raw == null ? null : new MessagesRequestToolsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code MessagesRequestToolsItemCustom} form. */
    public static MessagesRequestToolsItem of(MessagesRequestToolsItemCustom value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestToolsItemCustom}, or {@code null} when it has another form */
    public MessagesRequestToolsItemCustom asMessagesRequestToolsItemCustom() {
        return Json.<MessagesRequestToolsItemCustom>as(raw(), MessagesRequestToolsItemCustom::matches, MessagesRequestToolsItemCustom::of);
    }

    /** Creates this value from its {@code MessagesRequestToolsItemBash20250124} form. */
    public static MessagesRequestToolsItem of(MessagesRequestToolsItemBash20250124 value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestToolsItemBash20250124}, or {@code null} when it has another form */
    public MessagesRequestToolsItemBash20250124 asMessagesRequestToolsItemBash20250124() {
        return Json.<MessagesRequestToolsItemBash20250124>as(raw(), MessagesRequestToolsItemBash20250124::matches, MessagesRequestToolsItemBash20250124::of);
    }

    /** Creates this value from its {@code MessagesRequestToolsItemTextEditor20250124} form. */
    public static MessagesRequestToolsItem of(MessagesRequestToolsItemTextEditor20250124 value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestToolsItemTextEditor20250124}, or {@code null} when it has another form */
    public MessagesRequestToolsItemTextEditor20250124 asMessagesRequestToolsItemTextEditor20250124() {
        return Json.<MessagesRequestToolsItemTextEditor20250124>as(raw(), MessagesRequestToolsItemTextEditor20250124::matches, MessagesRequestToolsItemTextEditor20250124::of);
    }

    /** Creates this value from its {@code MessagesRequestToolsItemWebSearch20250305} form. */
    public static MessagesRequestToolsItem of(MessagesRequestToolsItemWebSearch20250305 value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestToolsItemWebSearch20250305}, or {@code null} when it has another form */
    public MessagesRequestToolsItemWebSearch20250305 asMessagesRequestToolsItemWebSearch20250305() {
        return Json.<MessagesRequestToolsItemWebSearch20250305>as(raw(), MessagesRequestToolsItemWebSearch20250305::matches, MessagesRequestToolsItemWebSearch20250305::of);
    }

    /** Creates this value from its {@code MessagesRequestToolsItemWebSearch20260209} form. */
    public static MessagesRequestToolsItem of(MessagesRequestToolsItemWebSearch20260209 value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestToolsItemWebSearch20260209}, or {@code null} when it has another form */
    public MessagesRequestToolsItemWebSearch20260209 asMessagesRequestToolsItemWebSearch20260209() {
        return Json.<MessagesRequestToolsItemWebSearch20260209>as(raw(), MessagesRequestToolsItemWebSearch20260209::matches, MessagesRequestToolsItemWebSearch20260209::of);
    }

    /** Creates this value from its {@code MessagesRequestToolsItemAdvisor20260301} form. */
    public static MessagesRequestToolsItem of(MessagesRequestToolsItemAdvisor20260301 value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestToolsItemAdvisor20260301}, or {@code null} when it has another form */
    public MessagesRequestToolsItemAdvisor20260301 asMessagesRequestToolsItemAdvisor20260301() {
        return Json.<MessagesRequestToolsItemAdvisor20260301>as(raw(), MessagesRequestToolsItemAdvisor20260301::matches, MessagesRequestToolsItemAdvisor20260301::of);
    }

    /** Creates this value from its {@code BashServerTool} form. */
    public static MessagesRequestToolsItem of(BashServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code BashServerTool}, or {@code null} when it has another form */
    public BashServerTool asBashServerTool() {
        return Json.<BashServerTool>as(raw(), BashServerTool::matches, BashServerTool::of);
    }

    /** Creates this value from its {@code DatetimeServerTool} form. */
    public static MessagesRequestToolsItem of(DatetimeServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code DatetimeServerTool}, or {@code null} when it has another form */
    public DatetimeServerTool asDatetimeServerTool() {
        return Json.<DatetimeServerTool>as(raw(), DatetimeServerTool::matches, DatetimeServerTool::of);
    }

    /** Creates this value from its {@code ImageGenerationServerToolOpenRouter} form. */
    public static MessagesRequestToolsItem of(ImageGenerationServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenerationServerToolOpenRouter}, or {@code null} when it has another form */
    public ImageGenerationServerToolOpenRouter asImageGenerationServerToolOpenRouter() {
        return Json.<ImageGenerationServerToolOpenRouter>as(raw(), ImageGenerationServerToolOpenRouter::matches, ImageGenerationServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code MessagesSearchModelsServerTool} form. */
    public static MessagesRequestToolsItem of(MessagesSearchModelsServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesSearchModelsServerTool}, or {@code null} when it has another form */
    public MessagesSearchModelsServerTool asMessagesSearchModelsServerTool() {
        return Json.<MessagesSearchModelsServerTool>as(raw(), MessagesSearchModelsServerTool::matches, MessagesSearchModelsServerTool::of);
    }

    /** Creates this value from its {@code WebFetchServerTool} form. */
    public static MessagesRequestToolsItem of(WebFetchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code WebFetchServerTool}, or {@code null} when it has another form */
    public WebFetchServerTool asWebFetchServerTool() {
        return Json.<WebFetchServerTool>as(raw(), WebFetchServerTool::matches, WebFetchServerTool::of);
    }

    /** Creates this value from its {@code OpenRouterWebSearchServerTool} form. */
    public static MessagesRequestToolsItem of(OpenRouterWebSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenRouterWebSearchServerTool}, or {@code null} when it has another form */
    public OpenRouterWebSearchServerTool asOpenRouterWebSearchServerTool() {
        return Json.<OpenRouterWebSearchServerTool>as(raw(), OpenRouterWebSearchServerTool::matches, OpenRouterWebSearchServerTool::of);
    }

    /** Creates this value from its {@code MessagesRequestToolsItemWithType} form. */
    public static MessagesRequestToolsItem of(MessagesRequestToolsItemWithType value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestToolsItemWithType}, or {@code null} when it has another form */
    public MessagesRequestToolsItemWithType asMessagesRequestToolsItemWithType() {
        return Json.<MessagesRequestToolsItemWithType>as(raw(), MessagesRequestToolsItemWithType::matches, MessagesRequestToolsItemWithType::of);
    }

    /** Creates this value from its {@code AnthropicToolSearchToolBm25} form. */
    public static MessagesRequestToolsItem of(AnthropicToolSearchToolBm25 value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolSearchToolBm25}, or {@code null} when it has another form */
    public AnthropicToolSearchToolBm25 asAnthropicToolSearchToolBm25() {
        return Json.<AnthropicToolSearchToolBm25>as(raw(), AnthropicToolSearchToolBm25::matches, AnthropicToolSearchToolBm25::of);
    }

    /** Creates this value from its {@code AnthropicToolSearchToolRegex} form. */
    public static MessagesRequestToolsItem of(AnthropicToolSearchToolRegex value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolSearchToolRegex}, or {@code null} when it has another form */
    public AnthropicToolSearchToolRegex asAnthropicToolSearchToolRegex() {
        return Json.<AnthropicToolSearchToolRegex>as(raw(), AnthropicToolSearchToolRegex::matches, AnthropicToolSearchToolRegex::of);
    }

    /** Creates this value from its {@code ShellServerToolOpenRouter} form. */
    public static MessagesRequestToolsItem of(ShellServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code ShellServerToolOpenRouter}, or {@code null} when it has another form */
    public ShellServerToolOpenRouter asShellServerToolOpenRouter() {
        return Json.<ShellServerToolOpenRouter>as(raw(), ShellServerToolOpenRouter::matches, ShellServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code ToolSearchServerTool} form. */
    public static MessagesRequestToolsItem of(ToolSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ToolSearchServerTool}, or {@code null} when it has another form */
    public ToolSearchServerTool asToolSearchServerTool() {
        return Json.<ToolSearchServerTool>as(raw(), ToolSearchServerTool::matches, ToolSearchServerTool::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
