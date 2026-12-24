package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Tool definition for function calling (regular function or OpenRouter built-in server tool)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatFunctionTool extends JsonValue {

    private ChatFunctionTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatFunctionTool of(Object raw) {
        return raw == null ? null : new ChatFunctionTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ChatFunctionToolFunction} form. */
    public static ChatFunctionTool of(ChatFunctionToolFunction value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatFunctionToolFunction}, or {@code null} when it has another form */
    public ChatFunctionToolFunction asChatFunctionToolFunction() {
        return Json.<ChatFunctionToolFunction>as(raw(), ChatFunctionToolFunction::matches, ChatFunctionToolFunction::of);
    }

    /** Creates this value from its {@code AdvisorServerToolOpenRouter} form. */
    public static ChatFunctionTool of(AdvisorServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code AdvisorServerToolOpenRouter}, or {@code null} when it has another form */
    public AdvisorServerToolOpenRouter asAdvisorServerToolOpenRouter() {
        return Json.<AdvisorServerToolOpenRouter>as(raw(), AdvisorServerToolOpenRouter::matches, AdvisorServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code BashServerTool} form. */
    public static ChatFunctionTool of(BashServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code BashServerTool}, or {@code null} when it has another form */
    public BashServerTool asBashServerTool() {
        return Json.<BashServerTool>as(raw(), BashServerTool::matches, BashServerTool::of);
    }

    /** Creates this value from its {@code DatetimeServerTool} form. */
    public static ChatFunctionTool of(DatetimeServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code DatetimeServerTool}, or {@code null} when it has another form */
    public DatetimeServerTool asDatetimeServerTool() {
        return Json.<DatetimeServerTool>as(raw(), DatetimeServerTool::matches, DatetimeServerTool::of);
    }

    /** Creates this value from its {@code FilesServerTool} form. */
    public static ChatFunctionTool of(FilesServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code FilesServerTool}, or {@code null} when it has another form */
    public FilesServerTool asFilesServerTool() {
        return Json.<FilesServerTool>as(raw(), FilesServerTool::matches, FilesServerTool::of);
    }

    /** Creates this value from its {@code FusionServerToolOpenRouter} form. */
    public static ChatFunctionTool of(FusionServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionServerToolOpenRouter}, or {@code null} when it has another form */
    public FusionServerToolOpenRouter asFusionServerToolOpenRouter() {
        return Json.<FusionServerToolOpenRouter>as(raw(), FusionServerToolOpenRouter::matches, FusionServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code ImageGenerationServerToolOpenRouter} form. */
    public static ChatFunctionTool of(ImageGenerationServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenerationServerToolOpenRouter}, or {@code null} when it has another form */
    public ImageGenerationServerToolOpenRouter asImageGenerationServerToolOpenRouter() {
        return Json.<ImageGenerationServerToolOpenRouter>as(raw(), ImageGenerationServerToolOpenRouter::matches, ImageGenerationServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code ChatSearchModelsServerTool} form. */
    public static ChatFunctionTool of(ChatSearchModelsServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatSearchModelsServerTool}, or {@code null} when it has another form */
    public ChatSearchModelsServerTool asChatSearchModelsServerTool() {
        return Json.<ChatSearchModelsServerTool>as(raw(), ChatSearchModelsServerTool::matches, ChatSearchModelsServerTool::of);
    }

    /** Creates this value from its {@code SubagentServerToolOpenRouter} form. */
    public static ChatFunctionTool of(SubagentServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code SubagentServerToolOpenRouter}, or {@code null} when it has another form */
    public SubagentServerToolOpenRouter asSubagentServerToolOpenRouter() {
        return Json.<SubagentServerToolOpenRouter>as(raw(), SubagentServerToolOpenRouter::matches, SubagentServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code WebFetchServerTool} form. */
    public static ChatFunctionTool of(WebFetchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code WebFetchServerTool}, or {@code null} when it has another form */
    public WebFetchServerTool asWebFetchServerTool() {
        return Json.<WebFetchServerTool>as(raw(), WebFetchServerTool::matches, WebFetchServerTool::of);
    }

    /** Creates this value from its {@code OpenRouterWebSearchServerTool} form. */
    public static ChatFunctionTool of(OpenRouterWebSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenRouterWebSearchServerTool}, or {@code null} when it has another form */
    public OpenRouterWebSearchServerTool asOpenRouterWebSearchServerTool() {
        return Json.<OpenRouterWebSearchServerTool>as(raw(), OpenRouterWebSearchServerTool::matches, OpenRouterWebSearchServerTool::of);
    }

    /** Creates this value from its {@code ChatWebSearchShorthand} form. */
    public static ChatFunctionTool of(ChatWebSearchShorthand value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatWebSearchShorthand}, or {@code null} when it has another form */
    public ChatWebSearchShorthand asChatWebSearchShorthand() {
        return Json.<ChatWebSearchShorthand>as(raw(), ChatWebSearchShorthand::matches, ChatWebSearchShorthand::of);
    }

    /** Creates this value from its {@code ChatDynamicServerTool} form. */
    public static ChatFunctionTool of(ChatDynamicServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatDynamicServerTool}, or {@code null} when it has another form */
    public ChatDynamicServerTool asChatDynamicServerTool() {
        return Json.<ChatDynamicServerTool>as(raw(), ChatDynamicServerTool::matches, ChatDynamicServerTool::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
