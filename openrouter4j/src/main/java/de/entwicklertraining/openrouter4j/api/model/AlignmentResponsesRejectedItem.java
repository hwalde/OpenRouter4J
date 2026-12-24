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
public final class AlignmentResponsesRejectedItem extends JsonValue {

    private AlignmentResponsesRejectedItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AlignmentResponsesRejectedItem of(Object raw) {
        return raw == null ? null : new AlignmentResponsesRejectedItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code OutputMessage} form. */
    public static AlignmentResponsesRejectedItem of(OutputMessage value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputMessage}, or {@code null} when it has another form */
    public OutputMessage asOutputMessage() {
        return Json.<OutputMessage>as(raw(), OutputMessage::matches, OutputMessage::of);
    }

    /** Creates this value from its {@code OutputItemReasoning} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemReasoning value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemReasoning}, or {@code null} when it has another form */
    public OutputItemReasoning asOutputItemReasoning() {
        return Json.<OutputItemReasoning>as(raw(), OutputItemReasoning::matches, OutputItemReasoning::of);
    }

    /** Creates this value from its {@code OutputItemFunctionCall} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemFunctionCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemFunctionCall}, or {@code null} when it has another form */
    public OutputItemFunctionCall asOutputItemFunctionCall() {
        return Json.<OutputItemFunctionCall>as(raw(), OutputItemFunctionCall::matches, OutputItemFunctionCall::of);
    }

    /** Creates this value from its {@code OutputItemCustomToolCall} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemCustomToolCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemCustomToolCall}, or {@code null} when it has another form */
    public OutputItemCustomToolCall asOutputItemCustomToolCall() {
        return Json.<OutputItemCustomToolCall>as(raw(), OutputItemCustomToolCall::matches, OutputItemCustomToolCall::of);
    }

    /** Creates this value from its {@code OutputItemWebSearchCall} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemWebSearchCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemWebSearchCall}, or {@code null} when it has another form */
    public OutputItemWebSearchCall asOutputItemWebSearchCall() {
        return Json.<OutputItemWebSearchCall>as(raw(), OutputItemWebSearchCall::matches, OutputItemWebSearchCall::of);
    }

    /** Creates this value from its {@code OutputItemFileSearchCall} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemFileSearchCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemFileSearchCall}, or {@code null} when it has another form */
    public OutputItemFileSearchCall asOutputItemFileSearchCall() {
        return Json.<OutputItemFileSearchCall>as(raw(), OutputItemFileSearchCall::matches, OutputItemFileSearchCall::of);
    }

    /** Creates this value from its {@code OutputItemImageGenerationCall} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemImageGenerationCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemImageGenerationCall}, or {@code null} when it has another form */
    public OutputItemImageGenerationCall asOutputItemImageGenerationCall() {
        return Json.<OutputItemImageGenerationCall>as(raw(), OutputItemImageGenerationCall::matches, OutputItemImageGenerationCall::of);
    }

    /** Creates this value from its {@code OutputItemApplyPatchCall} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemApplyPatchCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemApplyPatchCall}, or {@code null} when it has another form */
    public OutputItemApplyPatchCall asOutputItemApplyPatchCall() {
        return Json.<OutputItemApplyPatchCall>as(raw(), OutputItemApplyPatchCall::matches, OutputItemApplyPatchCall::of);
    }

    /** Creates this value from its {@code OutputItemCodeInterpreterCall} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemCodeInterpreterCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemCodeInterpreterCall}, or {@code null} when it has another form */
    public OutputItemCodeInterpreterCall asOutputItemCodeInterpreterCall() {
        return Json.<OutputItemCodeInterpreterCall>as(raw(), OutputItemCodeInterpreterCall::matches, OutputItemCodeInterpreterCall::of);
    }

    /** Creates this value from its {@code OutputItemCompaction} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemCompaction value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemCompaction}, or {@code null} when it has another form */
    public OutputItemCompaction asOutputItemCompaction() {
        return Json.<OutputItemCompaction>as(raw(), OutputItemCompaction::matches, OutputItemCompaction::of);
    }

    /** Creates this value from its {@code ReasoningDeadlineItem} form. */
    public static AlignmentResponsesRejectedItem of(ReasoningDeadlineItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningDeadlineItem}, or {@code null} when it has another form */
    public ReasoningDeadlineItem asReasoningDeadlineItem() {
        return Json.<ReasoningDeadlineItem>as(raw(), ReasoningDeadlineItem::matches, ReasoningDeadlineItem::of);
    }

    /** Creates this value from its {@code CurrentTimeReminderItem} form. */
    public static AlignmentResponsesRejectedItem of(CurrentTimeReminderItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code CurrentTimeReminderItem}, or {@code null} when it has another form */
    public CurrentTimeReminderItem asCurrentTimeReminderItem() {
        return Json.<CurrentTimeReminderItem>as(raw(), CurrentTimeReminderItem::matches, CurrentTimeReminderItem::of);
    }

    /** Creates this value from its {@code ClockCallItem} form. */
    public static AlignmentResponsesRejectedItem of(ClockCallItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ClockCallItem}, or {@code null} when it has another form */
    public ClockCallItem asClockCallItem() {
        return Json.<ClockCallItem>as(raw(), ClockCallItem::matches, ClockCallItem::of);
    }

    /** Creates this value from its {@code ClockCallOutputItem} form. */
    public static AlignmentResponsesRejectedItem of(ClockCallOutputItem value) {
        return of((Object) value);
    }

    /** @return this value as {@code ClockCallOutputItem}, or {@code null} when it has another form */
    public ClockCallOutputItem asClockCallOutputItem() {
        return Json.<ClockCallOutputItem>as(raw(), ClockCallOutputItem::matches, ClockCallOutputItem::of);
    }

    /** Creates this value from its {@code OutputItemMcpListTools} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemMcpListTools value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemMcpListTools}, or {@code null} when it has another form */
    public OutputItemMcpListTools asOutputItemMcpListTools() {
        return Json.<OutputItemMcpListTools>as(raw(), OutputItemMcpListTools::matches, OutputItemMcpListTools::of);
    }

    /** Creates this value from its {@code OutputItemMcpCall} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemMcpCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemMcpCall}, or {@code null} when it has another form */
    public OutputItemMcpCall asOutputItemMcpCall() {
        return Json.<OutputItemMcpCall>as(raw(), OutputItemMcpCall::matches, OutputItemMcpCall::of);
    }

    /** Creates this value from its {@code OutputItemMcpApprovalRequest} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemMcpApprovalRequest value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemMcpApprovalRequest}, or {@code null} when it has another form */
    public OutputItemMcpApprovalRequest asOutputItemMcpApprovalRequest() {
        return Json.<OutputItemMcpApprovalRequest>as(raw(), OutputItemMcpApprovalRequest::matches, OutputItemMcpApprovalRequest::of);
    }

    /** Creates this value from its {@code OutputItemToolSearchCall} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemToolSearchCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemToolSearchCall}, or {@code null} when it has another form */
    public OutputItemToolSearchCall asOutputItemToolSearchCall() {
        return Json.<OutputItemToolSearchCall>as(raw(), OutputItemToolSearchCall::matches, OutputItemToolSearchCall::of);
    }

    /** Creates this value from its {@code OutputItemVideoMetadataCall} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemVideoMetadataCall value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemVideoMetadataCall}, or {@code null} when it has another form */
    public OutputItemVideoMetadataCall asOutputItemVideoMetadataCall() {
        return Json.<OutputItemVideoMetadataCall>as(raw(), OutputItemVideoMetadataCall::matches, OutputItemVideoMetadataCall::of);
    }

    /** Creates this value from its {@code OutputItemVideoReadCall} form. */
    public static AlignmentResponsesRejectedItem of(OutputItemVideoReadCall value) {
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
