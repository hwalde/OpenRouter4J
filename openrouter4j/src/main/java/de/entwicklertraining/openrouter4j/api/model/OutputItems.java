package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An output item from the response
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputItems extends JsonValue {

    private OutputItems(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItems of(Object raw) {
        return raw == null ? null : new OutputItems(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code OutputMessageItem} form. */
    public static OutputItems of(OutputMessageItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputMessageItem}, or {@code null} when it has another form */
    public OutputMessageItem asOutputMessageItem() {
        return Json.<OutputMessageItem>as(raw(), OutputMessageItem::matches, OutputMessageItem::of);
    }

    /** Creates this value from its {@code OutputReasoningItem} form. */
    public static OutputItems of(OutputReasoningItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputReasoningItem}, or {@code null} when it has another form */
    public OutputReasoningItem asOutputReasoningItem() {
        return Json.<OutputReasoningItem>as(raw(), OutputReasoningItem::matches, OutputReasoningItem::of);
    }

    /** Creates this value from its {@code OutputFunctionCallItem} form. */
    public static OutputItems of(OutputFunctionCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputFunctionCallItem}, or {@code null} when it has another form */
    public OutputFunctionCallItem asOutputFunctionCallItem() {
        return Json.<OutputFunctionCallItem>as(raw(), OutputFunctionCallItem::matches, OutputFunctionCallItem::of);
    }

    /** Creates this value from its {@code OutputWebSearchCallItem} form. */
    public static OutputItems of(OutputWebSearchCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputWebSearchCallItem}, or {@code null} when it has another form */
    public OutputWebSearchCallItem asOutputWebSearchCallItem() {
        return Json.<OutputWebSearchCallItem>as(raw(), OutputWebSearchCallItem::matches, OutputWebSearchCallItem::of);
    }

    /** Creates this value from its {@code OutputFileSearchCallItem} form. */
    public static OutputItems of(OutputFileSearchCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputFileSearchCallItem}, or {@code null} when it has another form */
    public OutputFileSearchCallItem asOutputFileSearchCallItem() {
        return Json.<OutputFileSearchCallItem>as(raw(), OutputFileSearchCallItem::matches, OutputFileSearchCallItem::of);
    }

    /** Creates this value from its {@code OutputImageGenerationCallItem} form. */
    public static OutputItems of(OutputImageGenerationCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputImageGenerationCallItem}, or {@code null} when it has another form */
    public OutputImageGenerationCallItem asOutputImageGenerationCallItem() {
        return Json.<OutputImageGenerationCallItem>as(raw(), OutputImageGenerationCallItem::matches, OutputImageGenerationCallItem::of);
    }

    /** Creates this value from its {@code OutputCodeInterpreterCallItem} form. */
    public static OutputItems of(OutputCodeInterpreterCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputCodeInterpreterCallItem}, or {@code null} when it has another form */
    public OutputCodeInterpreterCallItem asOutputCodeInterpreterCallItem() {
        return Json.<OutputCodeInterpreterCallItem>as(raw(), OutputCodeInterpreterCallItem::matches, OutputCodeInterpreterCallItem::of);
    }

    /** Creates this value from its {@code OutputComputerCallItem} form. */
    public static OutputItems of(OutputComputerCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputComputerCallItem}, or {@code null} when it has another form */
    public OutputComputerCallItem asOutputComputerCallItem() {
        return Json.<OutputComputerCallItem>as(raw(), OutputComputerCallItem::matches, OutputComputerCallItem::of);
    }

    /** Creates this value from its {@code OutputDatetimeItem} form. */
    public static OutputItems of(OutputDatetimeItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputDatetimeItem}, or {@code null} when it has another form */
    public OutputDatetimeItem asOutputDatetimeItem() {
        return Json.<OutputDatetimeItem>as(raw(), OutputDatetimeItem::matches, OutputDatetimeItem::of);
    }

    /** Creates this value from its {@code OutputWebSearchServerToolItem} form. */
    public static OutputItems of(OutputWebSearchServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputWebSearchServerToolItem}, or {@code null} when it has another form */
    public OutputWebSearchServerToolItem asOutputWebSearchServerToolItem() {
        return Json.<OutputWebSearchServerToolItem>as(raw(), OutputWebSearchServerToolItem::matches, OutputWebSearchServerToolItem::of);
    }

    /** Creates this value from its {@code OutputCodeInterpreterServerToolItem} form. */
    public static OutputItems of(OutputCodeInterpreterServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputCodeInterpreterServerToolItem}, or {@code null} when it has another form */
    public OutputCodeInterpreterServerToolItem asOutputCodeInterpreterServerToolItem() {
        return Json.<OutputCodeInterpreterServerToolItem>as(raw(), OutputCodeInterpreterServerToolItem::matches, OutputCodeInterpreterServerToolItem::of);
    }

    /** Creates this value from its {@code OutputFileSearchServerToolItem} form. */
    public static OutputItems of(OutputFileSearchServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputFileSearchServerToolItem}, or {@code null} when it has another form */
    public OutputFileSearchServerToolItem asOutputFileSearchServerToolItem() {
        return Json.<OutputFileSearchServerToolItem>as(raw(), OutputFileSearchServerToolItem::matches, OutputFileSearchServerToolItem::of);
    }

    /** Creates this value from its {@code OutputImageGenerationServerToolItem} form. */
    public static OutputItems of(OutputImageGenerationServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputImageGenerationServerToolItem}, or {@code null} when it has another form */
    public OutputImageGenerationServerToolItem asOutputImageGenerationServerToolItem() {
        return Json.<OutputImageGenerationServerToolItem>as(raw(), OutputImageGenerationServerToolItem::matches, OutputImageGenerationServerToolItem::of);
    }

    /** Creates this value from its {@code OutputBrowserUseServerToolItem} form. */
    public static OutputItems of(OutputBrowserUseServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputBrowserUseServerToolItem}, or {@code null} when it has another form */
    public OutputBrowserUseServerToolItem asOutputBrowserUseServerToolItem() {
        return Json.<OutputBrowserUseServerToolItem>as(raw(), OutputBrowserUseServerToolItem::matches, OutputBrowserUseServerToolItem::of);
    }

    /** Creates this value from its {@code OutputBashServerToolItem} form. */
    public static OutputItems of(OutputBashServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputBashServerToolItem}, or {@code null} when it has another form */
    public OutputBashServerToolItem asOutputBashServerToolItem() {
        return Json.<OutputBashServerToolItem>as(raw(), OutputBashServerToolItem::matches, OutputBashServerToolItem::of);
    }

    /** Creates this value from its {@code OutputTextEditorServerToolItem} form. */
    public static OutputItems of(OutputTextEditorServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputTextEditorServerToolItem}, or {@code null} when it has another form */
    public OutputTextEditorServerToolItem asOutputTextEditorServerToolItem() {
        return Json.<OutputTextEditorServerToolItem>as(raw(), OutputTextEditorServerToolItem::matches, OutputTextEditorServerToolItem::of);
    }

    /** Creates this value from its {@code OutputApplyPatchServerToolItem} form. */
    public static OutputItems of(OutputApplyPatchServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputApplyPatchServerToolItem}, or {@code null} when it has another form */
    public OutputApplyPatchServerToolItem asOutputApplyPatchServerToolItem() {
        return Json.<OutputApplyPatchServerToolItem>as(raw(), OutputApplyPatchServerToolItem::matches, OutputApplyPatchServerToolItem::of);
    }

    /** Creates this value from its {@code OutputApplyPatchCallItem} form. */
    public static OutputItems of(OutputApplyPatchCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputApplyPatchCallItem}, or {@code null} when it has another form */
    public OutputApplyPatchCallItem asOutputApplyPatchCallItem() {
        return Json.<OutputApplyPatchCallItem>as(raw(), OutputApplyPatchCallItem::matches, OutputApplyPatchCallItem::of);
    }

    /** Creates this value from its {@code OutputCompactionItem} form. */
    public static OutputItems of(OutputCompactionItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputCompactionItem}, or {@code null} when it has another form */
    public OutputCompactionItem asOutputCompactionItem() {
        return Json.<OutputCompactionItem>as(raw(), OutputCompactionItem::matches, OutputCompactionItem::of);
    }

    /** Creates this value from its {@code ReasoningDeadlineItem} form. */
    public static OutputItems of(ReasoningDeadlineItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningDeadlineItem}, or {@code null} when it has another form */
    public ReasoningDeadlineItem asReasoningDeadlineItem() {
        return Json.<ReasoningDeadlineItem>as(raw(), ReasoningDeadlineItem::matches, ReasoningDeadlineItem::of);
    }

    /** Creates this value from its {@code CurrentTimeReminderItem} form. */
    public static OutputItems of(CurrentTimeReminderItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code CurrentTimeReminderItem}, or {@code null} when it has another form */
    public CurrentTimeReminderItem asCurrentTimeReminderItem() {
        return Json.<CurrentTimeReminderItem>as(raw(), CurrentTimeReminderItem::matches, CurrentTimeReminderItem::of);
    }

    /** Creates this value from its {@code ClockCallItem} form. */
    public static OutputItems of(ClockCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ClockCallItem}, or {@code null} when it has another form */
    public ClockCallItem asClockCallItem() {
        return Json.<ClockCallItem>as(raw(), ClockCallItem::matches, ClockCallItem::of);
    }

    /** Creates this value from its {@code ClockCallOutputItem} form. */
    public static OutputItems of(ClockCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ClockCallOutputItem}, or {@code null} when it has another form */
    public ClockCallOutputItem asClockCallOutputItem() {
        return Json.<ClockCallOutputItem>as(raw(), ClockCallOutputItem::matches, ClockCallOutputItem::of);
    }

    /** Creates this value from its {@code OutputShellCallItem} form. */
    public static OutputItems of(OutputShellCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputShellCallItem}, or {@code null} when it has another form */
    public OutputShellCallItem asOutputShellCallItem() {
        return Json.<OutputShellCallItem>as(raw(), OutputShellCallItem::matches, OutputShellCallItem::of);
    }

    /** Creates this value from its {@code OutputShellCallOutputItem} form. */
    public static OutputItems of(OutputShellCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputShellCallOutputItem}, or {@code null} when it has another form */
    public OutputShellCallOutputItem asOutputShellCallOutputItem() {
        return Json.<OutputShellCallOutputItem>as(raw(), OutputShellCallOutputItem::matches, OutputShellCallOutputItem::of);
    }

    /** Creates this value from its {@code OutputShellServerToolItem} form. */
    public static OutputItems of(OutputShellServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputShellServerToolItem}, or {@code null} when it has another form */
    public OutputShellServerToolItem asOutputShellServerToolItem() {
        return Json.<OutputShellServerToolItem>as(raw(), OutputShellServerToolItem::matches, OutputShellServerToolItem::of);
    }

    /** Creates this value from its {@code OutputWebFetchServerToolItem} form. */
    public static OutputItems of(OutputWebFetchServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputWebFetchServerToolItem}, or {@code null} when it has another form */
    public OutputWebFetchServerToolItem asOutputWebFetchServerToolItem() {
        return Json.<OutputWebFetchServerToolItem>as(raw(), OutputWebFetchServerToolItem::matches, OutputWebFetchServerToolItem::of);
    }

    /** Creates this value from its {@code OutputToolSearchServerToolItem} form. */
    public static OutputItems of(OutputToolSearchServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputToolSearchServerToolItem}, or {@code null} when it has another form */
    public OutputToolSearchServerToolItem asOutputToolSearchServerToolItem() {
        return Json.<OutputToolSearchServerToolItem>as(raw(), OutputToolSearchServerToolItem::matches, OutputToolSearchServerToolItem::of);
    }

    /** Creates this value from its {@code OutputMemoryServerToolItem} form. */
    public static OutputItems of(OutputMemoryServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputMemoryServerToolItem}, or {@code null} when it has another form */
    public OutputMemoryServerToolItem asOutputMemoryServerToolItem() {
        return Json.<OutputMemoryServerToolItem>as(raw(), OutputMemoryServerToolItem::matches, OutputMemoryServerToolItem::of);
    }

    /** Creates this value from its {@code McpListToolsItem} form. */
    public static OutputItems of(McpListToolsItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpListToolsItem}, or {@code null} when it has another form */
    public McpListToolsItem asMcpListToolsItem() {
        return Json.<McpListToolsItem>as(raw(), McpListToolsItem::matches, McpListToolsItem::of);
    }

    /** Creates this value from its {@code McpCallItem} form. */
    public static OutputItems of(McpCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpCallItem}, or {@code null} when it has another form */
    public McpCallItem asMcpCallItem() {
        return Json.<McpCallItem>as(raw(), McpCallItem::matches, McpCallItem::of);
    }

    /** Creates this value from its {@code McpApprovalRequestItem} form. */
    public static OutputItems of(McpApprovalRequestItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpApprovalRequestItem}, or {@code null} when it has another form */
    public McpApprovalRequestItem asMcpApprovalRequestItem() {
        return Json.<McpApprovalRequestItem>as(raw(), McpApprovalRequestItem::matches, McpApprovalRequestItem::of);
    }

    /** Creates this value from its {@code OutputSearchModelsServerToolItem} form. */
    public static OutputItems of(OutputSearchModelsServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputSearchModelsServerToolItem}, or {@code null} when it has another form */
    public OutputSearchModelsServerToolItem asOutputSearchModelsServerToolItem() {
        return Json.<OutputSearchModelsServerToolItem>as(raw(), OutputSearchModelsServerToolItem::matches, OutputSearchModelsServerToolItem::of);
    }

    /** Creates this value from its {@code OutputFusionServerToolItem} form. */
    public static OutputItems of(OutputFusionServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputFusionServerToolItem}, or {@code null} when it has another form */
    public OutputFusionServerToolItem asOutputFusionServerToolItem() {
        return Json.<OutputFusionServerToolItem>as(raw(), OutputFusionServerToolItem::matches, OutputFusionServerToolItem::of);
    }

    /** Creates this value from its {@code OutputAdvisorServerToolItem} form. */
    public static OutputItems of(OutputAdvisorServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputAdvisorServerToolItem}, or {@code null} when it has another form */
    public OutputAdvisorServerToolItem asOutputAdvisorServerToolItem() {
        return Json.<OutputAdvisorServerToolItem>as(raw(), OutputAdvisorServerToolItem::matches, OutputAdvisorServerToolItem::of);
    }

    /** Creates this value from its {@code OutputSubagentServerToolItem} form. */
    public static OutputItems of(OutputSubagentServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputSubagentServerToolItem}, or {@code null} when it has another form */
    public OutputSubagentServerToolItem asOutputSubagentServerToolItem() {
        return Json.<OutputSubagentServerToolItem>as(raw(), OutputSubagentServerToolItem::matches, OutputSubagentServerToolItem::of);
    }

    /** Creates this value from its {@code OutputFilesServerToolItem} form. */
    public static OutputItems of(OutputFilesServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputFilesServerToolItem}, or {@code null} when it has another form */
    public OutputFilesServerToolItem asOutputFilesServerToolItem() {
        return Json.<OutputFilesServerToolItem>as(raw(), OutputFilesServerToolItem::matches, OutputFilesServerToolItem::of);
    }

    /** Creates this value from its {@code OutputCustomToolCallItem} form. */
    public static OutputItems of(OutputCustomToolCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputCustomToolCallItem}, or {@code null} when it has another form */
    public OutputCustomToolCallItem asOutputCustomToolCallItem() {
        return Json.<OutputCustomToolCallItem>as(raw(), OutputCustomToolCallItem::matches, OutputCustomToolCallItem::of);
    }

    /** Creates this value from its {@code OutputToolSearchCallItem} form. */
    public static OutputItems of(OutputToolSearchCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputToolSearchCallItem}, or {@code null} when it has another form */
    public OutputToolSearchCallItem asOutputToolSearchCallItem() {
        return Json.<OutputToolSearchCallItem>as(raw(), OutputToolSearchCallItem::matches, OutputToolSearchCallItem::of);
    }

    /** Creates this value from its {@code OutputArmorBlockedItem} form. */
    public static OutputItems of(OutputArmorBlockedItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputArmorBlockedItem}, or {@code null} when it has another form */
    public OutputArmorBlockedItem asOutputArmorBlockedItem() {
        return Json.<OutputArmorBlockedItem>as(raw(), OutputArmorBlockedItem::matches, OutputArmorBlockedItem::of);
    }

    /** Creates this value from its {@code OutputItemVideoMetadataCall} form. */
    public static OutputItems of(OutputItemVideoMetadataCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemVideoMetadataCall}, or {@code null} when it has another form */
    public OutputItemVideoMetadataCall asOutputItemVideoMetadataCall() {
        return Json.<OutputItemVideoMetadataCall>as(raw(), OutputItemVideoMetadataCall::matches, OutputItemVideoMetadataCall::of);
    }

    /** Creates this value from its {@code OutputItemVideoReadCall} form. */
    public static OutputItems of(OutputItemVideoReadCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemVideoReadCall}, or {@code null} when it has another form */
    public OutputItemVideoReadCall asOutputItemVideoReadCall() {
        return Json.<OutputItemVideoReadCall>as(raw(), OutputItemVideoReadCall::matches, OutputItemVideoReadCall::of);
    }

    /** @return JSON field {@code id}, which every form has, or {@code null} when absent */
    public String id() {
        return get("id", Json::string);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
