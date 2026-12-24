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
public final class InputsListItem extends JsonValue {

    private InputsListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputsListItem of(Object raw) {
        return raw == null ? null : new InputsListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ReasoningItem} form. */
    public static InputsListItem of(ReasoningItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningItem}, or {@code null} when it has another form */
    public ReasoningItem asReasoningItem() {
        return Json.<ReasoningItem>as(raw(), ReasoningItem::matches, ReasoningItem::of);
    }

    /** Creates this value from its {@code EasyInputMessage} form. */
    public static InputsListItem of(EasyInputMessage value) {
        return of((Object) value);
    }

    /** @return this value as {@code EasyInputMessage}, or {@code null} when it has another form */
    public EasyInputMessage asEasyInputMessage() {
        return Json.<EasyInputMessage>as(raw(), EasyInputMessage::matches, EasyInputMessage::of);
    }

    /** Creates this value from its {@code InputMessageItem} form. */
    public static InputsListItem of(InputMessageItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputMessageItem}, or {@code null} when it has another form */
    public InputMessageItem asInputMessageItem() {
        return Json.<InputMessageItem>as(raw(), InputMessageItem::matches, InputMessageItem::of);
    }

    /** Creates this value from its {@code FunctionCallItem} form. */
    public static InputsListItem of(FunctionCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code FunctionCallItem}, or {@code null} when it has another form */
    public FunctionCallItem asFunctionCallItem() {
        return Json.<FunctionCallItem>as(raw(), FunctionCallItem::matches, FunctionCallItem::of);
    }

    /** Creates this value from its {@code FunctionCallOutputItem} form. */
    public static InputsListItem of(FunctionCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code FunctionCallOutputItem}, or {@code null} when it has another form */
    public FunctionCallOutputItem asFunctionCallOutputItem() {
        return Json.<FunctionCallOutputItem>as(raw(), FunctionCallOutputItem::matches, FunctionCallOutputItem::of);
    }

    /** Creates this value from its {@code ApplyPatchCallItem} form. */
    public static InputsListItem of(ApplyPatchCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchCallItem}, or {@code null} when it has another form */
    public ApplyPatchCallItem asApplyPatchCallItem() {
        return Json.<ApplyPatchCallItem>as(raw(), ApplyPatchCallItem::matches, ApplyPatchCallItem::of);
    }

    /** Creates this value from its {@code ApplyPatchCallOutputItem} form. */
    public static InputsListItem of(ApplyPatchCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchCallOutputItem}, or {@code null} when it has another form */
    public ApplyPatchCallOutputItem asApplyPatchCallOutputItem() {
        return Json.<ApplyPatchCallOutputItem>as(raw(), ApplyPatchCallOutputItem::matches, ApplyPatchCallOutputItem::of);
    }

    /** Creates this value from its {@code InputsListItemMessage} form. */
    public static InputsListItem of(InputsListItemMessage value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputsListItemMessage}, or {@code null} when it has another form */
    public InputsListItemMessage asInputsListItemMessage() {
        return Json.<InputsListItemMessage>as(raw(), InputsListItemMessage::matches, InputsListItemMessage::of);
    }

    /** Creates this value from its {@code InputsListItemObject} form. */
    public static InputsListItem of(InputsListItemObject value) {
        return of((Object) value);
    }

    /** @return this value as {@code InputsListItemObject}, or {@code null} when it has another form */
    public InputsListItemObject asInputsListItemObject() {
        return Json.<InputsListItemObject>as(raw(), InputsListItemObject::matches, InputsListItemObject::of);
    }

    /** Creates this value from its {@code OutputWebSearchCallItem} form. */
    public static InputsListItem of(OutputWebSearchCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputWebSearchCallItem}, or {@code null} when it has another form */
    public OutputWebSearchCallItem asOutputWebSearchCallItem() {
        return Json.<OutputWebSearchCallItem>as(raw(), OutputWebSearchCallItem::matches, OutputWebSearchCallItem::of);
    }

    /** Creates this value from its {@code OutputFileSearchCallItem} form. */
    public static InputsListItem of(OutputFileSearchCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputFileSearchCallItem}, or {@code null} when it has another form */
    public OutputFileSearchCallItem asOutputFileSearchCallItem() {
        return Json.<OutputFileSearchCallItem>as(raw(), OutputFileSearchCallItem::matches, OutputFileSearchCallItem::of);
    }

    /** Creates this value from its {@code OutputImageGenerationCallItem} form. */
    public static InputsListItem of(OutputImageGenerationCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputImageGenerationCallItem}, or {@code null} when it has another form */
    public OutputImageGenerationCallItem asOutputImageGenerationCallItem() {
        return Json.<OutputImageGenerationCallItem>as(raw(), OutputImageGenerationCallItem::matches, OutputImageGenerationCallItem::of);
    }

    /** Creates this value from its {@code OutputCodeInterpreterCallItem} form. */
    public static InputsListItem of(OutputCodeInterpreterCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputCodeInterpreterCallItem}, or {@code null} when it has another form */
    public OutputCodeInterpreterCallItem asOutputCodeInterpreterCallItem() {
        return Json.<OutputCodeInterpreterCallItem>as(raw(), OutputCodeInterpreterCallItem::matches, OutputCodeInterpreterCallItem::of);
    }

    /** Creates this value from its {@code OutputComputerCallItem} form. */
    public static InputsListItem of(OutputComputerCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputComputerCallItem}, or {@code null} when it has another form */
    public OutputComputerCallItem asOutputComputerCallItem() {
        return Json.<OutputComputerCallItem>as(raw(), OutputComputerCallItem::matches, OutputComputerCallItem::of);
    }

    /** Creates this value from its {@code OutputDatetimeItem} form. */
    public static InputsListItem of(OutputDatetimeItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputDatetimeItem}, or {@code null} when it has another form */
    public OutputDatetimeItem asOutputDatetimeItem() {
        return Json.<OutputDatetimeItem>as(raw(), OutputDatetimeItem::matches, OutputDatetimeItem::of);
    }

    /** Creates this value from its {@code OutputWebSearchServerToolItem} form. */
    public static InputsListItem of(OutputWebSearchServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputWebSearchServerToolItem}, or {@code null} when it has another form */
    public OutputWebSearchServerToolItem asOutputWebSearchServerToolItem() {
        return Json.<OutputWebSearchServerToolItem>as(raw(), OutputWebSearchServerToolItem::matches, OutputWebSearchServerToolItem::of);
    }

    /** Creates this value from its {@code OutputCodeInterpreterServerToolItem} form. */
    public static InputsListItem of(OutputCodeInterpreterServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputCodeInterpreterServerToolItem}, or {@code null} when it has another form */
    public OutputCodeInterpreterServerToolItem asOutputCodeInterpreterServerToolItem() {
        return Json.<OutputCodeInterpreterServerToolItem>as(raw(), OutputCodeInterpreterServerToolItem::matches, OutputCodeInterpreterServerToolItem::of);
    }

    /** Creates this value from its {@code OutputFileSearchServerToolItem} form. */
    public static InputsListItem of(OutputFileSearchServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputFileSearchServerToolItem}, or {@code null} when it has another form */
    public OutputFileSearchServerToolItem asOutputFileSearchServerToolItem() {
        return Json.<OutputFileSearchServerToolItem>as(raw(), OutputFileSearchServerToolItem::matches, OutputFileSearchServerToolItem::of);
    }

    /** Creates this value from its {@code OutputImageGenerationServerToolItem} form. */
    public static InputsListItem of(OutputImageGenerationServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputImageGenerationServerToolItem}, or {@code null} when it has another form */
    public OutputImageGenerationServerToolItem asOutputImageGenerationServerToolItem() {
        return Json.<OutputImageGenerationServerToolItem>as(raw(), OutputImageGenerationServerToolItem::matches, OutputImageGenerationServerToolItem::of);
    }

    /** Creates this value from its {@code OutputBrowserUseServerToolItem} form. */
    public static InputsListItem of(OutputBrowserUseServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputBrowserUseServerToolItem}, or {@code null} when it has another form */
    public OutputBrowserUseServerToolItem asOutputBrowserUseServerToolItem() {
        return Json.<OutputBrowserUseServerToolItem>as(raw(), OutputBrowserUseServerToolItem::matches, OutputBrowserUseServerToolItem::of);
    }

    /** Creates this value from its {@code OutputBashServerToolItem} form. */
    public static InputsListItem of(OutputBashServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputBashServerToolItem}, or {@code null} when it has another form */
    public OutputBashServerToolItem asOutputBashServerToolItem() {
        return Json.<OutputBashServerToolItem>as(raw(), OutputBashServerToolItem::matches, OutputBashServerToolItem::of);
    }

    /** Creates this value from its {@code OutputTextEditorServerToolItem} form. */
    public static InputsListItem of(OutputTextEditorServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputTextEditorServerToolItem}, or {@code null} when it has another form */
    public OutputTextEditorServerToolItem asOutputTextEditorServerToolItem() {
        return Json.<OutputTextEditorServerToolItem>as(raw(), OutputTextEditorServerToolItem::matches, OutputTextEditorServerToolItem::of);
    }

    /** Creates this value from its {@code OutputApplyPatchServerToolItem} form. */
    public static InputsListItem of(OutputApplyPatchServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputApplyPatchServerToolItem}, or {@code null} when it has another form */
    public OutputApplyPatchServerToolItem asOutputApplyPatchServerToolItem() {
        return Json.<OutputApplyPatchServerToolItem>as(raw(), OutputApplyPatchServerToolItem::matches, OutputApplyPatchServerToolItem::of);
    }

    /** Creates this value from its {@code OutputWebFetchServerToolItem} form. */
    public static InputsListItem of(OutputWebFetchServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputWebFetchServerToolItem}, or {@code null} when it has another form */
    public OutputWebFetchServerToolItem asOutputWebFetchServerToolItem() {
        return Json.<OutputWebFetchServerToolItem>as(raw(), OutputWebFetchServerToolItem::matches, OutputWebFetchServerToolItem::of);
    }

    /** Creates this value from its {@code OutputToolSearchServerToolItem} form. */
    public static InputsListItem of(OutputToolSearchServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputToolSearchServerToolItem}, or {@code null} when it has another form */
    public OutputToolSearchServerToolItem asOutputToolSearchServerToolItem() {
        return Json.<OutputToolSearchServerToolItem>as(raw(), OutputToolSearchServerToolItem::matches, OutputToolSearchServerToolItem::of);
    }

    /** Creates this value from its {@code OutputMemoryServerToolItem} form. */
    public static InputsListItem of(OutputMemoryServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputMemoryServerToolItem}, or {@code null} when it has another form */
    public OutputMemoryServerToolItem asOutputMemoryServerToolItem() {
        return Json.<OutputMemoryServerToolItem>as(raw(), OutputMemoryServerToolItem::matches, OutputMemoryServerToolItem::of);
    }

    /** Creates this value from its {@code OutputArmorBlockedItem} form. */
    public static InputsListItem of(OutputArmorBlockedItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputArmorBlockedItem}, or {@code null} when it has another form */
    public OutputArmorBlockedItem asOutputArmorBlockedItem() {
        return Json.<OutputArmorBlockedItem>as(raw(), OutputArmorBlockedItem::matches, OutputArmorBlockedItem::of);
    }

    /** Creates this value from its {@code OutputSearchModelsServerToolItem} form. */
    public static InputsListItem of(OutputSearchModelsServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputSearchModelsServerToolItem}, or {@code null} when it has another form */
    public OutputSearchModelsServerToolItem asOutputSearchModelsServerToolItem() {
        return Json.<OutputSearchModelsServerToolItem>as(raw(), OutputSearchModelsServerToolItem::matches, OutputSearchModelsServerToolItem::of);
    }

    /** Creates this value from its {@code OutputFusionServerToolItem} form. */
    public static InputsListItem of(OutputFusionServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputFusionServerToolItem}, or {@code null} when it has another form */
    public OutputFusionServerToolItem asOutputFusionServerToolItem() {
        return Json.<OutputFusionServerToolItem>as(raw(), OutputFusionServerToolItem::matches, OutputFusionServerToolItem::of);
    }

    /** Creates this value from its {@code OutputAdvisorServerToolItem} form. */
    public static InputsListItem of(OutputAdvisorServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputAdvisorServerToolItem}, or {@code null} when it has another form */
    public OutputAdvisorServerToolItem asOutputAdvisorServerToolItem() {
        return Json.<OutputAdvisorServerToolItem>as(raw(), OutputAdvisorServerToolItem::matches, OutputAdvisorServerToolItem::of);
    }

    /** Creates this value from its {@code OutputSubagentServerToolItem} form. */
    public static InputsListItem of(OutputSubagentServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputSubagentServerToolItem}, or {@code null} when it has another form */
    public OutputSubagentServerToolItem asOutputSubagentServerToolItem() {
        return Json.<OutputSubagentServerToolItem>as(raw(), OutputSubagentServerToolItem::matches, OutputSubagentServerToolItem::of);
    }

    /** Creates this value from its {@code OutputFilesServerToolItem} form. */
    public static InputsListItem of(OutputFilesServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputFilesServerToolItem}, or {@code null} when it has another form */
    public OutputFilesServerToolItem asOutputFilesServerToolItem() {
        return Json.<OutputFilesServerToolItem>as(raw(), OutputFilesServerToolItem::matches, OutputFilesServerToolItem::of);
    }

    /** Creates this value from its {@code OutputShellServerToolItem} form. */
    public static InputsListItem of(OutputShellServerToolItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputShellServerToolItem}, or {@code null} when it has another form */
    public OutputShellServerToolItem asOutputShellServerToolItem() {
        return Json.<OutputShellServerToolItem>as(raw(), OutputShellServerToolItem::matches, OutputShellServerToolItem::of);
    }

    /** Creates this value from its {@code LocalShellCallItem} form. */
    public static InputsListItem of(LocalShellCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code LocalShellCallItem}, or {@code null} when it has another form */
    public LocalShellCallItem asLocalShellCallItem() {
        return Json.<LocalShellCallItem>as(raw(), LocalShellCallItem::matches, LocalShellCallItem::of);
    }

    /** Creates this value from its {@code LocalShellCallOutputItem} form. */
    public static InputsListItem of(LocalShellCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code LocalShellCallOutputItem}, or {@code null} when it has another form */
    public LocalShellCallOutputItem asLocalShellCallOutputItem() {
        return Json.<LocalShellCallOutputItem>as(raw(), LocalShellCallOutputItem::matches, LocalShellCallOutputItem::of);
    }

    /** Creates this value from its {@code ShellCallItem} form. */
    public static InputsListItem of(ShellCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ShellCallItem}, or {@code null} when it has another form */
    public ShellCallItem asShellCallItem() {
        return Json.<ShellCallItem>as(raw(), ShellCallItem::matches, ShellCallItem::of);
    }

    /** Creates this value from its {@code ShellCallOutputItem} form. */
    public static InputsListItem of(ShellCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ShellCallOutputItem}, or {@code null} when it has another form */
    public ShellCallOutputItem asShellCallOutputItem() {
        return Json.<ShellCallOutputItem>as(raw(), ShellCallOutputItem::matches, ShellCallOutputItem::of);
    }

    /** Creates this value from its {@code McpListToolsItem} form. */
    public static InputsListItem of(McpListToolsItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpListToolsItem}, or {@code null} when it has another form */
    public McpListToolsItem asMcpListToolsItem() {
        return Json.<McpListToolsItem>as(raw(), McpListToolsItem::matches, McpListToolsItem::of);
    }

    /** Creates this value from its {@code McpApprovalRequestItem} form. */
    public static InputsListItem of(McpApprovalRequestItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpApprovalRequestItem}, or {@code null} when it has another form */
    public McpApprovalRequestItem asMcpApprovalRequestItem() {
        return Json.<McpApprovalRequestItem>as(raw(), McpApprovalRequestItem::matches, McpApprovalRequestItem::of);
    }

    /** Creates this value from its {@code McpApprovalResponseItem} form. */
    public static InputsListItem of(McpApprovalResponseItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpApprovalResponseItem}, or {@code null} when it has another form */
    public McpApprovalResponseItem asMcpApprovalResponseItem() {
        return Json.<McpApprovalResponseItem>as(raw(), McpApprovalResponseItem::matches, McpApprovalResponseItem::of);
    }

    /** Creates this value from its {@code McpCallItem} form. */
    public static InputsListItem of(McpCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpCallItem}, or {@code null} when it has another form */
    public McpCallItem asMcpCallItem() {
        return Json.<McpCallItem>as(raw(), McpCallItem::matches, McpCallItem::of);
    }

    /** Creates this value from its {@code CustomToolCallItem} form. */
    public static InputsListItem of(CustomToolCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code CustomToolCallItem}, or {@code null} when it has another form */
    public CustomToolCallItem asCustomToolCallItem() {
        return Json.<CustomToolCallItem>as(raw(), CustomToolCallItem::matches, CustomToolCallItem::of);
    }

    /** Creates this value from its {@code CustomToolCallOutputItem} form. */
    public static InputsListItem of(CustomToolCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code CustomToolCallOutputItem}, or {@code null} when it has another form */
    public CustomToolCallOutputItem asCustomToolCallOutputItem() {
        return Json.<CustomToolCallOutputItem>as(raw(), CustomToolCallOutputItem::matches, CustomToolCallOutputItem::of);
    }

    /** Creates this value from its {@code CompactionTriggerItem} form. */
    public static InputsListItem of(CompactionTriggerItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code CompactionTriggerItem}, or {@code null} when it has another form */
    public CompactionTriggerItem asCompactionTriggerItem() {
        return Json.<CompactionTriggerItem>as(raw(), CompactionTriggerItem::matches, CompactionTriggerItem::of);
    }

    /** Creates this value from its {@code CompactionItem} form. */
    public static InputsListItem of(CompactionItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code CompactionItem}, or {@code null} when it has another form */
    public CompactionItem asCompactionItem() {
        return Json.<CompactionItem>as(raw(), CompactionItem::matches, CompactionItem::of);
    }

    /** Creates this value from its {@code ContextCompactionItem} form. */
    public static InputsListItem of(ContextCompactionItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContextCompactionItem}, or {@code null} when it has another form */
    public ContextCompactionItem asContextCompactionItem() {
        return Json.<ContextCompactionItem>as(raw(), ContextCompactionItem::matches, ContextCompactionItem::of);
    }

    /** Creates this value from its {@code ItemReferenceItem} form. */
    public static InputsListItem of(ItemReferenceItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ItemReferenceItem}, or {@code null} when it has another form */
    public ItemReferenceItem asItemReferenceItem() {
        return Json.<ItemReferenceItem>as(raw(), ItemReferenceItem::matches, ItemReferenceItem::of);
    }

    /** Creates this value from its {@code AdditionalToolsItem} form. */
    public static InputsListItem of(AdditionalToolsItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code AdditionalToolsItem}, or {@code null} when it has another form */
    public AdditionalToolsItem asAdditionalToolsItem() {
        return Json.<AdditionalToolsItem>as(raw(), AdditionalToolsItem::matches, AdditionalToolsItem::of);
    }

    /** Creates this value from its {@code AgentMessageItem} form. */
    public static InputsListItem of(AgentMessageItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code AgentMessageItem}, or {@code null} when it has another form */
    public AgentMessageItem asAgentMessageItem() {
        return Json.<AgentMessageItem>as(raw(), AgentMessageItem::matches, AgentMessageItem::of);
    }

    /** Creates this value from its {@code ConfigurationUpdateItem} form. */
    public static InputsListItem of(ConfigurationUpdateItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ConfigurationUpdateItem}, or {@code null} when it has another form */
    public ConfigurationUpdateItem asConfigurationUpdateItem() {
        return Json.<ConfigurationUpdateItem>as(raw(), ConfigurationUpdateItem::matches, ConfigurationUpdateItem::of);
    }

    /** Creates this value from its {@code PersistentConfigurationUpdateItem} form. */
    public static InputsListItem of(PersistentConfigurationUpdateItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code PersistentConfigurationUpdateItem}, or {@code null} when it has another form */
    public PersistentConfigurationUpdateItem asPersistentConfigurationUpdateItem() {
        return Json.<PersistentConfigurationUpdateItem>as(raw(), PersistentConfigurationUpdateItem::matches, PersistentConfigurationUpdateItem::of);
    }

    /** Creates this value from its {@code ReasoningDeadlineItem} form. */
    public static InputsListItem of(ReasoningDeadlineItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningDeadlineItem}, or {@code null} when it has another form */
    public ReasoningDeadlineItem asReasoningDeadlineItem() {
        return Json.<ReasoningDeadlineItem>as(raw(), ReasoningDeadlineItem::matches, ReasoningDeadlineItem::of);
    }

    /** Creates this value from its {@code CurrentTimeReminderItem} form. */
    public static InputsListItem of(CurrentTimeReminderItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code CurrentTimeReminderItem}, or {@code null} when it has another form */
    public CurrentTimeReminderItem asCurrentTimeReminderItem() {
        return Json.<CurrentTimeReminderItem>as(raw(), CurrentTimeReminderItem::matches, CurrentTimeReminderItem::of);
    }

    /** Creates this value from its {@code ClockCallItem} form. */
    public static InputsListItem of(ClockCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ClockCallItem}, or {@code null} when it has another form */
    public ClockCallItem asClockCallItem() {
        return Json.<ClockCallItem>as(raw(), ClockCallItem::matches, ClockCallItem::of);
    }

    /** Creates this value from its {@code ClockCallOutputItem} form. */
    public static InputsListItem of(ClockCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ClockCallOutputItem}, or {@code null} when it has another form */
    public ClockCallOutputItem asClockCallOutputItem() {
        return Json.<ClockCallOutputItem>as(raw(), ClockCallOutputItem::matches, ClockCallOutputItem::of);
    }

    /** Creates this value from its {@code ToolSearchCallItem} form. */
    public static InputsListItem of(ToolSearchCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ToolSearchCallItem}, or {@code null} when it has another form */
    public ToolSearchCallItem asToolSearchCallItem() {
        return Json.<ToolSearchCallItem>as(raw(), ToolSearchCallItem::matches, ToolSearchCallItem::of);
    }

    /** Creates this value from its {@code ToolSearchOutputItem} form. */
    public static InputsListItem of(ToolSearchOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ToolSearchOutputItem}, or {@code null} when it has another form */
    public ToolSearchOutputItem asToolSearchOutputItem() {
        return Json.<ToolSearchOutputItem>as(raw(), ToolSearchOutputItem::matches, ToolSearchOutputItem::of);
    }

    /** Creates this value from its {@code VideoMetadataCallItem} form. */
    public static InputsListItem of(VideoMetadataCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code VideoMetadataCallItem}, or {@code null} when it has another form */
    public VideoMetadataCallItem asVideoMetadataCallItem() {
        return Json.<VideoMetadataCallItem>as(raw(), VideoMetadataCallItem::matches, VideoMetadataCallItem::of);
    }

    /** Creates this value from its {@code VideoMetadataCallOutputItem} form. */
    public static InputsListItem of(VideoMetadataCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code VideoMetadataCallOutputItem}, or {@code null} when it has another form */
    public VideoMetadataCallOutputItem asVideoMetadataCallOutputItem() {
        return Json.<VideoMetadataCallOutputItem>as(raw(), VideoMetadataCallOutputItem::matches, VideoMetadataCallOutputItem::of);
    }

    /** Creates this value from its {@code VideoReadCallItem} form. */
    public static InputsListItem of(VideoReadCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code VideoReadCallItem}, or {@code null} when it has another form */
    public VideoReadCallItem asVideoReadCallItem() {
        return Json.<VideoReadCallItem>as(raw(), VideoReadCallItem::matches, VideoReadCallItem::of);
    }

    /** Creates this value from its {@code VideoReadCallOutputItem} form. */
    public static InputsListItem of(VideoReadCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code VideoReadCallOutputItem}, or {@code null} when it has another form */
    public VideoReadCallOutputItem asVideoReadCallOutputItem() {
        return Json.<VideoReadCallOutputItem>as(raw(), VideoReadCallOutputItem::matches, VideoReadCallOutputItem::of);
    }
}
