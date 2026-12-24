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
public final class BaseResponsesResultToolsItem extends JsonValue {

    private BaseResponsesResultToolsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BaseResponsesResultToolsItem of(Object raw) {
        return raw == null ? null : new BaseResponsesResultToolsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code BaseResponsesResultToolsItemObject} form. */
    public static BaseResponsesResultToolsItem of(BaseResponsesResultToolsItemObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code BaseResponsesResultToolsItemObject}, or {@code null} when it has another form */
    public BaseResponsesResultToolsItemObject asBaseResponsesResultToolsItemObject() {
        return Json.<BaseResponsesResultToolsItemObject>as(raw(), BaseResponsesResultToolsItemObject::matches, BaseResponsesResultToolsItemObject::of);
    }

    /** Creates this value from its {@code PreviewWebSearchServerTool} form. */
    public static BaseResponsesResultToolsItem of(PreviewWebSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code PreviewWebSearchServerTool}, or {@code null} when it has another form */
    public PreviewWebSearchServerTool asPreviewWebSearchServerTool() {
        return Json.<PreviewWebSearchServerTool>as(raw(), PreviewWebSearchServerTool::matches, PreviewWebSearchServerTool::of);
    }

    /** Creates this value from its {@code Preview20250311WebSearchServerTool} form. */
    public static BaseResponsesResultToolsItem of(Preview20250311WebSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code Preview20250311WebSearchServerTool}, or {@code null} when it has another form */
    public Preview20250311WebSearchServerTool asPreview20250311WebSearchServerTool() {
        return Json.<Preview20250311WebSearchServerTool>as(raw(), Preview20250311WebSearchServerTool::matches, Preview20250311WebSearchServerTool::of);
    }

    /** Creates this value from its {@code LegacyWebSearchServerTool} form. */
    public static BaseResponsesResultToolsItem of(LegacyWebSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code LegacyWebSearchServerTool}, or {@code null} when it has another form */
    public LegacyWebSearchServerTool asLegacyWebSearchServerTool() {
        return Json.<LegacyWebSearchServerTool>as(raw(), LegacyWebSearchServerTool::matches, LegacyWebSearchServerTool::of);
    }

    /** Creates this value from its {@code WebSearchServerTool} form. */
    public static BaseResponsesResultToolsItem of(WebSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code WebSearchServerTool}, or {@code null} when it has another form */
    public WebSearchServerTool asWebSearchServerTool() {
        return Json.<WebSearchServerTool>as(raw(), WebSearchServerTool::matches, WebSearchServerTool::of);
    }

    /** Creates this value from its {@code FileSearchServerTool} form. */
    public static BaseResponsesResultToolsItem of(FileSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code FileSearchServerTool}, or {@code null} when it has another form */
    public FileSearchServerTool asFileSearchServerTool() {
        return Json.<FileSearchServerTool>as(raw(), FileSearchServerTool::matches, FileSearchServerTool::of);
    }

    /** Creates this value from its {@code ComputerUseServerTool} form. */
    public static BaseResponsesResultToolsItem of(ComputerUseServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ComputerUseServerTool}, or {@code null} when it has another form */
    public ComputerUseServerTool asComputerUseServerTool() {
        return Json.<ComputerUseServerTool>as(raw(), ComputerUseServerTool::matches, ComputerUseServerTool::of);
    }

    /** Creates this value from its {@code CodeInterpreterServerTool} form. */
    public static BaseResponsesResultToolsItem of(CodeInterpreterServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodeInterpreterServerTool}, or {@code null} when it has another form */
    public CodeInterpreterServerTool asCodeInterpreterServerTool() {
        return Json.<CodeInterpreterServerTool>as(raw(), CodeInterpreterServerTool::matches, CodeInterpreterServerTool::of);
    }

    /** Creates this value from its {@code McpServerTool} form. */
    public static BaseResponsesResultToolsItem of(McpServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpServerTool}, or {@code null} when it has another form */
    public McpServerTool asMcpServerTool() {
        return Json.<McpServerTool>as(raw(), McpServerTool::matches, McpServerTool::of);
    }

    /** Creates this value from its {@code ImageGenerationServerTool} form. */
    public static BaseResponsesResultToolsItem of(ImageGenerationServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenerationServerTool}, or {@code null} when it has another form */
    public ImageGenerationServerTool asImageGenerationServerTool() {
        return Json.<ImageGenerationServerTool>as(raw(), ImageGenerationServerTool::matches, ImageGenerationServerTool::of);
    }

    /** Creates this value from its {@code CodexLocalShellTool} form. */
    public static BaseResponsesResultToolsItem of(CodexLocalShellTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodexLocalShellTool}, or {@code null} when it has another form */
    public CodexLocalShellTool asCodexLocalShellTool() {
        return Json.<CodexLocalShellTool>as(raw(), CodexLocalShellTool::matches, CodexLocalShellTool::of);
    }

    /** Creates this value from its {@code ShellServerTool} form. */
    public static BaseResponsesResultToolsItem of(ShellServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ShellServerTool}, or {@code null} when it has another form */
    public ShellServerTool asShellServerTool() {
        return Json.<ShellServerTool>as(raw(), ShellServerTool::matches, ShellServerTool::of);
    }

    /** Creates this value from its {@code ApplyPatchServerTool} form. */
    public static BaseResponsesResultToolsItem of(ApplyPatchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchServerTool}, or {@code null} when it has another form */
    public ApplyPatchServerTool asApplyPatchServerTool() {
        return Json.<ApplyPatchServerTool>as(raw(), ApplyPatchServerTool::matches, ApplyPatchServerTool::of);
    }

    /** Creates this value from its {@code CustomTool} form. */
    public static BaseResponsesResultToolsItem of(CustomTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code CustomTool}, or {@code null} when it has another form */
    public CustomTool asCustomTool() {
        return Json.<CustomTool>as(raw(), CustomTool::matches, CustomTool::of);
    }

    /** Creates this value from its {@code NamespaceTool} form. */
    public static BaseResponsesResultToolsItem of(NamespaceTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code NamespaceTool}, or {@code null} when it has another form */
    public NamespaceTool asNamespaceTool() {
        return Json.<NamespaceTool>as(raw(), NamespaceTool::matches, NamespaceTool::of);
    }

    /** Creates this value from its {@code ClockTool} form. */
    public static BaseResponsesResultToolsItem of(ClockTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ClockTool}, or {@code null} when it has another form */
    public ClockTool asClockTool() {
        return Json.<ClockTool>as(raw(), ClockTool::matches, ClockTool::of);
    }

    /** Creates this value from its {@code VideoReadTool} form. */
    public static BaseResponsesResultToolsItem of(VideoReadTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code VideoReadTool}, or {@code null} when it has another form */
    public VideoReadTool asVideoReadTool() {
        return Json.<VideoReadTool>as(raw(), VideoReadTool::matches, VideoReadTool::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
