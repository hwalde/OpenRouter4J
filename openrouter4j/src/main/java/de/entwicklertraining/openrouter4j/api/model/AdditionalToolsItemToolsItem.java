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
public final class AdditionalToolsItemToolsItem extends JsonValue {

    private AdditionalToolsItemToolsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AdditionalToolsItemToolsItem of(Object raw) {
        return raw == null ? null : new AdditionalToolsItemToolsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AdditionalToolsItemToolsItemObject} form. */
    public static AdditionalToolsItemToolsItem of(AdditionalToolsItemToolsItemObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code AdditionalToolsItemToolsItemObject}, or {@code null} when it has another form */
    public AdditionalToolsItemToolsItemObject asAdditionalToolsItemToolsItemObject() {
        return Json.<AdditionalToolsItemToolsItemObject>as(raw(), AdditionalToolsItemToolsItemObject::matches, AdditionalToolsItemToolsItemObject::of);
    }

    /** Creates this value from its {@code PreviewWebSearchServerTool} form. */
    public static AdditionalToolsItemToolsItem of(PreviewWebSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code PreviewWebSearchServerTool}, or {@code null} when it has another form */
    public PreviewWebSearchServerTool asPreviewWebSearchServerTool() {
        return Json.<PreviewWebSearchServerTool>as(raw(), PreviewWebSearchServerTool::matches, PreviewWebSearchServerTool::of);
    }

    /** Creates this value from its {@code Preview20250311WebSearchServerTool} form. */
    public static AdditionalToolsItemToolsItem of(Preview20250311WebSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code Preview20250311WebSearchServerTool}, or {@code null} when it has another form */
    public Preview20250311WebSearchServerTool asPreview20250311WebSearchServerTool() {
        return Json.<Preview20250311WebSearchServerTool>as(raw(), Preview20250311WebSearchServerTool::matches, Preview20250311WebSearchServerTool::of);
    }

    /** Creates this value from its {@code LegacyWebSearchServerTool} form. */
    public static AdditionalToolsItemToolsItem of(LegacyWebSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code LegacyWebSearchServerTool}, or {@code null} when it has another form */
    public LegacyWebSearchServerTool asLegacyWebSearchServerTool() {
        return Json.<LegacyWebSearchServerTool>as(raw(), LegacyWebSearchServerTool::matches, LegacyWebSearchServerTool::of);
    }

    /** Creates this value from its {@code WebSearchServerTool} form. */
    public static AdditionalToolsItemToolsItem of(WebSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code WebSearchServerTool}, or {@code null} when it has another form */
    public WebSearchServerTool asWebSearchServerTool() {
        return Json.<WebSearchServerTool>as(raw(), WebSearchServerTool::matches, WebSearchServerTool::of);
    }

    /** Creates this value from its {@code FileSearchServerTool} form. */
    public static AdditionalToolsItemToolsItem of(FileSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code FileSearchServerTool}, or {@code null} when it has another form */
    public FileSearchServerTool asFileSearchServerTool() {
        return Json.<FileSearchServerTool>as(raw(), FileSearchServerTool::matches, FileSearchServerTool::of);
    }

    /** Creates this value from its {@code ComputerUseServerTool} form. */
    public static AdditionalToolsItemToolsItem of(ComputerUseServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ComputerUseServerTool}, or {@code null} when it has another form */
    public ComputerUseServerTool asComputerUseServerTool() {
        return Json.<ComputerUseServerTool>as(raw(), ComputerUseServerTool::matches, ComputerUseServerTool::of);
    }

    /** Creates this value from its {@code CodeInterpreterServerTool} form. */
    public static AdditionalToolsItemToolsItem of(CodeInterpreterServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodeInterpreterServerTool}, or {@code null} when it has another form */
    public CodeInterpreterServerTool asCodeInterpreterServerTool() {
        return Json.<CodeInterpreterServerTool>as(raw(), CodeInterpreterServerTool::matches, CodeInterpreterServerTool::of);
    }

    /** Creates this value from its {@code McpServerTool} form. */
    public static AdditionalToolsItemToolsItem of(McpServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpServerTool}, or {@code null} when it has another form */
    public McpServerTool asMcpServerTool() {
        return Json.<McpServerTool>as(raw(), McpServerTool::matches, McpServerTool::of);
    }

    /** Creates this value from its {@code ImageGenerationServerTool} form. */
    public static AdditionalToolsItemToolsItem of(ImageGenerationServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenerationServerTool}, or {@code null} when it has another form */
    public ImageGenerationServerTool asImageGenerationServerTool() {
        return Json.<ImageGenerationServerTool>as(raw(), ImageGenerationServerTool::matches, ImageGenerationServerTool::of);
    }

    /** Creates this value from its {@code CodexLocalShellTool} form. */
    public static AdditionalToolsItemToolsItem of(CodexLocalShellTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodexLocalShellTool}, or {@code null} when it has another form */
    public CodexLocalShellTool asCodexLocalShellTool() {
        return Json.<CodexLocalShellTool>as(raw(), CodexLocalShellTool::matches, CodexLocalShellTool::of);
    }

    /** Creates this value from its {@code ShellServerTool} form. */
    public static AdditionalToolsItemToolsItem of(ShellServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ShellServerTool}, or {@code null} when it has another form */
    public ShellServerTool asShellServerTool() {
        return Json.<ShellServerTool>as(raw(), ShellServerTool::matches, ShellServerTool::of);
    }

    /** Creates this value from its {@code ApplyPatchServerTool} form. */
    public static AdditionalToolsItemToolsItem of(ApplyPatchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchServerTool}, or {@code null} when it has another form */
    public ApplyPatchServerTool asApplyPatchServerTool() {
        return Json.<ApplyPatchServerTool>as(raw(), ApplyPatchServerTool::matches, ApplyPatchServerTool::of);
    }

    /** Creates this value from its {@code CustomTool} form. */
    public static AdditionalToolsItemToolsItem of(CustomTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code CustomTool}, or {@code null} when it has another form */
    public CustomTool asCustomTool() {
        return Json.<CustomTool>as(raw(), CustomTool::matches, CustomTool::of);
    }

    /** Creates this value from its {@code NamespaceTool} form. */
    public static AdditionalToolsItemToolsItem of(NamespaceTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code NamespaceTool}, or {@code null} when it has another form */
    public NamespaceTool asNamespaceTool() {
        return Json.<NamespaceTool>as(raw(), NamespaceTool::matches, NamespaceTool::of);
    }

    /** Creates this value from its {@code AdvisorServerToolOpenRouter} form. */
    public static AdditionalToolsItemToolsItem of(AdvisorServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code AdvisorServerToolOpenRouter}, or {@code null} when it has another form */
    public AdvisorServerToolOpenRouter asAdvisorServerToolOpenRouter() {
        return Json.<AdvisorServerToolOpenRouter>as(raw(), AdvisorServerToolOpenRouter::matches, AdvisorServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code SubagentServerToolOpenRouter} form. */
    public static AdditionalToolsItemToolsItem of(SubagentServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code SubagentServerToolOpenRouter}, or {@code null} when it has another form */
    public SubagentServerToolOpenRouter asSubagentServerToolOpenRouter() {
        return Json.<SubagentServerToolOpenRouter>as(raw(), SubagentServerToolOpenRouter::matches, SubagentServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code DatetimeServerTool} form. */
    public static AdditionalToolsItemToolsItem of(DatetimeServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code DatetimeServerTool}, or {@code null} when it has another form */
    public DatetimeServerTool asDatetimeServerTool() {
        return Json.<DatetimeServerTool>as(raw(), DatetimeServerTool::matches, DatetimeServerTool::of);
    }

    /** Creates this value from its {@code FilesServerTool} form. */
    public static AdditionalToolsItemToolsItem of(FilesServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code FilesServerTool}, or {@code null} when it has another form */
    public FilesServerTool asFilesServerTool() {
        return Json.<FilesServerTool>as(raw(), FilesServerTool::matches, FilesServerTool::of);
    }

    /** Creates this value from its {@code FusionServerToolOpenRouter} form. */
    public static AdditionalToolsItemToolsItem of(FusionServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionServerToolOpenRouter}, or {@code null} when it has another form */
    public FusionServerToolOpenRouter asFusionServerToolOpenRouter() {
        return Json.<FusionServerToolOpenRouter>as(raw(), FusionServerToolOpenRouter::matches, FusionServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code ImageGenerationServerToolOpenRouter} form. */
    public static AdditionalToolsItemToolsItem of(ImageGenerationServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenerationServerToolOpenRouter}, or {@code null} when it has another form */
    public ImageGenerationServerToolOpenRouter asImageGenerationServerToolOpenRouter() {
        return Json.<ImageGenerationServerToolOpenRouter>as(raw(), ImageGenerationServerToolOpenRouter::matches, ImageGenerationServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code SearchModelsServerToolOpenRouter} form. */
    public static AdditionalToolsItemToolsItem of(SearchModelsServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code SearchModelsServerToolOpenRouter}, or {@code null} when it has another form */
    public SearchModelsServerToolOpenRouter asSearchModelsServerToolOpenRouter() {
        return Json.<SearchModelsServerToolOpenRouter>as(raw(), SearchModelsServerToolOpenRouter::matches, SearchModelsServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code WebFetchServerTool} form. */
    public static AdditionalToolsItemToolsItem of(WebFetchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code WebFetchServerTool}, or {@code null} when it has another form */
    public WebFetchServerTool asWebFetchServerTool() {
        return Json.<WebFetchServerTool>as(raw(), WebFetchServerTool::matches, WebFetchServerTool::of);
    }

    /** Creates this value from its {@code WebSearchServerToolOpenRouter} form. */
    public static AdditionalToolsItemToolsItem of(WebSearchServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code WebSearchServerToolOpenRouter}, or {@code null} when it has another form */
    public WebSearchServerToolOpenRouter asWebSearchServerToolOpenRouter() {
        return Json.<WebSearchServerToolOpenRouter>as(raw(), WebSearchServerToolOpenRouter::matches, WebSearchServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code ApplyPatchServerToolOpenRouter} form. */
    public static AdditionalToolsItemToolsItem of(ApplyPatchServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchServerToolOpenRouter}, or {@code null} when it has another form */
    public ApplyPatchServerToolOpenRouter asApplyPatchServerToolOpenRouter() {
        return Json.<ApplyPatchServerToolOpenRouter>as(raw(), ApplyPatchServerToolOpenRouter::matches, ApplyPatchServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code BashServerTool} form. */
    public static AdditionalToolsItemToolsItem of(BashServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code BashServerTool}, or {@code null} when it has another form */
    public BashServerTool asBashServerTool() {
        return Json.<BashServerTool>as(raw(), BashServerTool::matches, BashServerTool::of);
    }

    /** Creates this value from its {@code ShellServerToolOpenRouter} form. */
    public static AdditionalToolsItemToolsItem of(ShellServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code ShellServerToolOpenRouter}, or {@code null} when it has another form */
    public ShellServerToolOpenRouter asShellServerToolOpenRouter() {
        return Json.<ShellServerToolOpenRouter>as(raw(), ShellServerToolOpenRouter::matches, ShellServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code ToolSearchServerTool} form. */
    public static AdditionalToolsItemToolsItem of(ToolSearchServerTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ToolSearchServerTool}, or {@code null} when it has another form */
    public ToolSearchServerTool asToolSearchServerTool() {
        return Json.<ToolSearchServerTool>as(raw(), ToolSearchServerTool::matches, ToolSearchServerTool::of);
    }

    /** Creates this value from its {@code AdditionalToolsItemToolsItemWithType} form. */
    public static AdditionalToolsItemToolsItem of(AdditionalToolsItemToolsItemWithType value) {
        return of((Object) value);
    }

    /** @return this value as {@code AdditionalToolsItemToolsItemWithType}, or {@code null} when it has another form */
    public AdditionalToolsItemToolsItemWithType asAdditionalToolsItemToolsItemWithType() {
        return Json.<AdditionalToolsItemToolsItemWithType>as(raw(), AdditionalToolsItemToolsItemWithType::matches, AdditionalToolsItemToolsItemWithType::of);
    }

    /** Creates this value from its {@code McpServerToolOpenRouter} form. */
    public static AdditionalToolsItemToolsItem of(McpServerToolOpenRouter value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpServerToolOpenRouter}, or {@code null} when it has another form */
    public McpServerToolOpenRouter asMcpServerToolOpenRouter() {
        return Json.<McpServerToolOpenRouter>as(raw(), McpServerToolOpenRouter::matches, McpServerToolOpenRouter::of);
    }

    /** Creates this value from its {@code ClockTool} form. */
    public static AdditionalToolsItemToolsItem of(ClockTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code ClockTool}, or {@code null} when it has another form */
    public ClockTool asClockTool() {
        return Json.<ClockTool>as(raw(), ClockTool::matches, ClockTool::of);
    }

    /** Creates this value from its {@code VideoReadTool} form. */
    public static AdditionalToolsItemToolsItem of(VideoReadTool value) {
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
