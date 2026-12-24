package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Union of all possible event types emitted during response streaming
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class StreamEvents extends JsonValue {

    private StreamEvents(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static StreamEvents of(Object raw) {
        return raw == null ? null : new StreamEvents(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code OpenResponsesCreatedEvent} form. */
    public static StreamEvents of(OpenResponsesCreatedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenResponsesCreatedEvent}, or {@code null} when it has another form */
    public OpenResponsesCreatedEvent asOpenResponsesCreatedEvent() {
        return Json.<OpenResponsesCreatedEvent>as(raw(), OpenResponsesCreatedEvent::matches, OpenResponsesCreatedEvent::of);
    }

    /** Creates this value from its {@code OpenResponsesInProgressEvent} form. */
    public static StreamEvents of(OpenResponsesInProgressEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenResponsesInProgressEvent}, or {@code null} when it has another form */
    public OpenResponsesInProgressEvent asOpenResponsesInProgressEvent() {
        return Json.<OpenResponsesInProgressEvent>as(raw(), OpenResponsesInProgressEvent::matches, OpenResponsesInProgressEvent::of);
    }

    /** Creates this value from its {@code StreamEventsResponseCompleted} form. */
    public static StreamEvents of(StreamEventsResponseCompleted value) {
        return of((Object) value);
    }

    /** @return this value as {@code StreamEventsResponseCompleted}, or {@code null} when it has another form */
    public StreamEventsResponseCompleted asStreamEventsResponseCompleted() {
        return Json.<StreamEventsResponseCompleted>as(raw(), StreamEventsResponseCompleted::matches, StreamEventsResponseCompleted::of);
    }

    /** Creates this value from its {@code StreamEventsResponseIncomplete} form. */
    public static StreamEvents of(StreamEventsResponseIncomplete value) {
        return of((Object) value);
    }

    /** @return this value as {@code StreamEventsResponseIncomplete}, or {@code null} when it has another form */
    public StreamEventsResponseIncomplete asStreamEventsResponseIncomplete() {
        return Json.<StreamEventsResponseIncomplete>as(raw(), StreamEventsResponseIncomplete::matches, StreamEventsResponseIncomplete::of);
    }

    /** Creates this value from its {@code StreamEventsResponseFailed} form. */
    public static StreamEvents of(StreamEventsResponseFailed value) {
        return of((Object) value);
    }

    /** @return this value as {@code StreamEventsResponseFailed}, or {@code null} when it has another form */
    public StreamEventsResponseFailed asStreamEventsResponseFailed() {
        return Json.<StreamEventsResponseFailed>as(raw(), StreamEventsResponseFailed::matches, StreamEventsResponseFailed::of);
    }

    /** Creates this value from its {@code ErrorEvent} form. */
    public static StreamEvents of(ErrorEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ErrorEvent}, or {@code null} when it has another form */
    public ErrorEvent asErrorEvent() {
        return Json.<ErrorEvent>as(raw(), ErrorEvent::matches, ErrorEvent::of);
    }

    /** Creates this value from its {@code StreamEventsResponseOutputItemAdded} form. */
    public static StreamEvents of(StreamEventsResponseOutputItemAdded value) {
        return of((Object) value);
    }

    /** @return this value as {@code StreamEventsResponseOutputItemAdded}, or {@code null} when it has another form */
    public StreamEventsResponseOutputItemAdded asStreamEventsResponseOutputItemAdded() {
        return Json.<StreamEventsResponseOutputItemAdded>as(raw(), StreamEventsResponseOutputItemAdded::matches, StreamEventsResponseOutputItemAdded::of);
    }

    /** Creates this value from its {@code StreamEventsResponseOutputItemDone} form. */
    public static StreamEvents of(StreamEventsResponseOutputItemDone value) {
        return of((Object) value);
    }

    /** @return this value as {@code StreamEventsResponseOutputItemDone}, or {@code null} when it has another form */
    public StreamEventsResponseOutputItemDone asStreamEventsResponseOutputItemDone() {
        return Json.<StreamEventsResponseOutputItemDone>as(raw(), StreamEventsResponseOutputItemDone::matches, StreamEventsResponseOutputItemDone::of);
    }

    /** Creates this value from its {@code ContentPartAddedEvent} form. */
    public static StreamEvents of(ContentPartAddedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContentPartAddedEvent}, or {@code null} when it has another form */
    public ContentPartAddedEvent asContentPartAddedEvent() {
        return Json.<ContentPartAddedEvent>as(raw(), ContentPartAddedEvent::matches, ContentPartAddedEvent::of);
    }

    /** Creates this value from its {@code ContentPartDoneEvent} form. */
    public static StreamEvents of(ContentPartDoneEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ContentPartDoneEvent}, or {@code null} when it has another form */
    public ContentPartDoneEvent asContentPartDoneEvent() {
        return Json.<ContentPartDoneEvent>as(raw(), ContentPartDoneEvent::matches, ContentPartDoneEvent::of);
    }

    /** Creates this value from its {@code TextDeltaEvent} form. */
    public static StreamEvents of(TextDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code TextDeltaEvent}, or {@code null} when it has another form */
    public TextDeltaEvent asTextDeltaEvent() {
        return Json.<TextDeltaEvent>as(raw(), TextDeltaEvent::matches, TextDeltaEvent::of);
    }

    /** Creates this value from its {@code TextDoneEvent} form. */
    public static StreamEvents of(TextDoneEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code TextDoneEvent}, or {@code null} when it has another form */
    public TextDoneEvent asTextDoneEvent() {
        return Json.<TextDoneEvent>as(raw(), TextDoneEvent::matches, TextDoneEvent::of);
    }

    /** Creates this value from its {@code RefusalDeltaEvent} form. */
    public static StreamEvents of(RefusalDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code RefusalDeltaEvent}, or {@code null} when it has another form */
    public RefusalDeltaEvent asRefusalDeltaEvent() {
        return Json.<RefusalDeltaEvent>as(raw(), RefusalDeltaEvent::matches, RefusalDeltaEvent::of);
    }

    /** Creates this value from its {@code RefusalDoneEvent} form. */
    public static StreamEvents of(RefusalDoneEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code RefusalDoneEvent}, or {@code null} when it has another form */
    public RefusalDoneEvent asRefusalDoneEvent() {
        return Json.<RefusalDoneEvent>as(raw(), RefusalDoneEvent::matches, RefusalDoneEvent::of);
    }

    /** Creates this value from its {@code AnnotationAddedEvent} form. */
    public static StreamEvents of(AnnotationAddedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnnotationAddedEvent}, or {@code null} when it has another form */
    public AnnotationAddedEvent asAnnotationAddedEvent() {
        return Json.<AnnotationAddedEvent>as(raw(), AnnotationAddedEvent::matches, AnnotationAddedEvent::of);
    }

    /** Creates this value from its {@code FunctionCallArgsDeltaEvent} form. */
    public static StreamEvents of(FunctionCallArgsDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code FunctionCallArgsDeltaEvent}, or {@code null} when it has another form */
    public FunctionCallArgsDeltaEvent asFunctionCallArgsDeltaEvent() {
        return Json.<FunctionCallArgsDeltaEvent>as(raw(), FunctionCallArgsDeltaEvent::matches, FunctionCallArgsDeltaEvent::of);
    }

    /** Creates this value from its {@code FunctionCallArgsDoneEvent} form. */
    public static StreamEvents of(FunctionCallArgsDoneEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code FunctionCallArgsDoneEvent}, or {@code null} when it has another form */
    public FunctionCallArgsDoneEvent asFunctionCallArgsDoneEvent() {
        return Json.<FunctionCallArgsDoneEvent>as(raw(), FunctionCallArgsDoneEvent::matches, FunctionCallArgsDoneEvent::of);
    }

    /** Creates this value from its {@code ReasoningDeltaEvent} form. */
    public static StreamEvents of(ReasoningDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningDeltaEvent}, or {@code null} when it has another form */
    public ReasoningDeltaEvent asReasoningDeltaEvent() {
        return Json.<ReasoningDeltaEvent>as(raw(), ReasoningDeltaEvent::matches, ReasoningDeltaEvent::of);
    }

    /** Creates this value from its {@code ReasoningDoneEvent} form. */
    public static StreamEvents of(ReasoningDoneEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningDoneEvent}, or {@code null} when it has another form */
    public ReasoningDoneEvent asReasoningDoneEvent() {
        return Json.<ReasoningDoneEvent>as(raw(), ReasoningDoneEvent::matches, ReasoningDoneEvent::of);
    }

    /** Creates this value from its {@code ReasoningSummaryPartAddedEvent} form. */
    public static StreamEvents of(ReasoningSummaryPartAddedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningSummaryPartAddedEvent}, or {@code null} when it has another form */
    public ReasoningSummaryPartAddedEvent asReasoningSummaryPartAddedEvent() {
        return Json.<ReasoningSummaryPartAddedEvent>as(raw(), ReasoningSummaryPartAddedEvent::matches, ReasoningSummaryPartAddedEvent::of);
    }

    /** Creates this value from its {@code ReasoningSummaryPartDoneEvent} form. */
    public static StreamEvents of(ReasoningSummaryPartDoneEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningSummaryPartDoneEvent}, or {@code null} when it has another form */
    public ReasoningSummaryPartDoneEvent asReasoningSummaryPartDoneEvent() {
        return Json.<ReasoningSummaryPartDoneEvent>as(raw(), ReasoningSummaryPartDoneEvent::matches, ReasoningSummaryPartDoneEvent::of);
    }

    /** Creates this value from its {@code ReasoningSummaryTextDeltaEvent} form. */
    public static StreamEvents of(ReasoningSummaryTextDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningSummaryTextDeltaEvent}, or {@code null} when it has another form */
    public ReasoningSummaryTextDeltaEvent asReasoningSummaryTextDeltaEvent() {
        return Json.<ReasoningSummaryTextDeltaEvent>as(raw(), ReasoningSummaryTextDeltaEvent::matches, ReasoningSummaryTextDeltaEvent::of);
    }

    /** Creates this value from its {@code ReasoningSummaryTextDoneEvent} form. */
    public static StreamEvents of(ReasoningSummaryTextDoneEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ReasoningSummaryTextDoneEvent}, or {@code null} when it has another form */
    public ReasoningSummaryTextDoneEvent asReasoningSummaryTextDoneEvent() {
        return Json.<ReasoningSummaryTextDoneEvent>as(raw(), ReasoningSummaryTextDoneEvent::matches, ReasoningSummaryTextDoneEvent::of);
    }

    /** Creates this value from its {@code ImageGenCallInProgressEvent} form. */
    public static StreamEvents of(ImageGenCallInProgressEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenCallInProgressEvent}, or {@code null} when it has another form */
    public ImageGenCallInProgressEvent asImageGenCallInProgressEvent() {
        return Json.<ImageGenCallInProgressEvent>as(raw(), ImageGenCallInProgressEvent::matches, ImageGenCallInProgressEvent::of);
    }

    /** Creates this value from its {@code ImageGenCallGeneratingEvent} form. */
    public static StreamEvents of(ImageGenCallGeneratingEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenCallGeneratingEvent}, or {@code null} when it has another form */
    public ImageGenCallGeneratingEvent asImageGenCallGeneratingEvent() {
        return Json.<ImageGenCallGeneratingEvent>as(raw(), ImageGenCallGeneratingEvent::matches, ImageGenCallGeneratingEvent::of);
    }

    /** Creates this value from its {@code ImageGenCallPartialImageEvent} form. */
    public static StreamEvents of(ImageGenCallPartialImageEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenCallPartialImageEvent}, or {@code null} when it has another form */
    public ImageGenCallPartialImageEvent asImageGenCallPartialImageEvent() {
        return Json.<ImageGenCallPartialImageEvent>as(raw(), ImageGenCallPartialImageEvent::matches, ImageGenCallPartialImageEvent::of);
    }

    /** Creates this value from its {@code ImageGenCallCompletedEvent} form. */
    public static StreamEvents of(ImageGenCallCompletedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ImageGenCallCompletedEvent}, or {@code null} when it has another form */
    public ImageGenCallCompletedEvent asImageGenCallCompletedEvent() {
        return Json.<ImageGenCallCompletedEvent>as(raw(), ImageGenCallCompletedEvent::matches, ImageGenCallCompletedEvent::of);
    }

    /** Creates this value from its {@code CodeInterpreterCallInProgressEvent} form. */
    public static StreamEvents of(CodeInterpreterCallInProgressEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodeInterpreterCallInProgressEvent}, or {@code null} when it has another form */
    public CodeInterpreterCallInProgressEvent asCodeInterpreterCallInProgressEvent() {
        return Json.<CodeInterpreterCallInProgressEvent>as(raw(), CodeInterpreterCallInProgressEvent::matches, CodeInterpreterCallInProgressEvent::of);
    }

    /** Creates this value from its {@code CodeInterpreterCallInterpretingEvent} form. */
    public static StreamEvents of(CodeInterpreterCallInterpretingEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodeInterpreterCallInterpretingEvent}, or {@code null} when it has another form */
    public CodeInterpreterCallInterpretingEvent asCodeInterpreterCallInterpretingEvent() {
        return Json.<CodeInterpreterCallInterpretingEvent>as(raw(), CodeInterpreterCallInterpretingEvent::matches, CodeInterpreterCallInterpretingEvent::of);
    }

    /** Creates this value from its {@code CodeInterpreterCallCompletedEvent} form. */
    public static StreamEvents of(CodeInterpreterCallCompletedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodeInterpreterCallCompletedEvent}, or {@code null} when it has another form */
    public CodeInterpreterCallCompletedEvent asCodeInterpreterCallCompletedEvent() {
        return Json.<CodeInterpreterCallCompletedEvent>as(raw(), CodeInterpreterCallCompletedEvent::matches, CodeInterpreterCallCompletedEvent::of);
    }

    /** Creates this value from its {@code CodeInterpreterCallCodeDeltaEvent} form. */
    public static StreamEvents of(CodeInterpreterCallCodeDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodeInterpreterCallCodeDeltaEvent}, or {@code null} when it has another form */
    public CodeInterpreterCallCodeDeltaEvent asCodeInterpreterCallCodeDeltaEvent() {
        return Json.<CodeInterpreterCallCodeDeltaEvent>as(raw(), CodeInterpreterCallCodeDeltaEvent::matches, CodeInterpreterCallCodeDeltaEvent::of);
    }

    /** Creates this value from its {@code CodeInterpreterCallCodeDoneEvent} form. */
    public static StreamEvents of(CodeInterpreterCallCodeDoneEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code CodeInterpreterCallCodeDoneEvent}, or {@code null} when it has another form */
    public CodeInterpreterCallCodeDoneEvent asCodeInterpreterCallCodeDoneEvent() {
        return Json.<CodeInterpreterCallCodeDoneEvent>as(raw(), CodeInterpreterCallCodeDoneEvent::matches, CodeInterpreterCallCodeDoneEvent::of);
    }

    /** Creates this value from its {@code WebSearchCallInProgressEvent} form. */
    public static StreamEvents of(WebSearchCallInProgressEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code WebSearchCallInProgressEvent}, or {@code null} when it has another form */
    public WebSearchCallInProgressEvent asWebSearchCallInProgressEvent() {
        return Json.<WebSearchCallInProgressEvent>as(raw(), WebSearchCallInProgressEvent::matches, WebSearchCallInProgressEvent::of);
    }

    /** Creates this value from its {@code WebSearchCallSearchingEvent} form. */
    public static StreamEvents of(WebSearchCallSearchingEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code WebSearchCallSearchingEvent}, or {@code null} when it has another form */
    public WebSearchCallSearchingEvent asWebSearchCallSearchingEvent() {
        return Json.<WebSearchCallSearchingEvent>as(raw(), WebSearchCallSearchingEvent::matches, WebSearchCallSearchingEvent::of);
    }

    /** Creates this value from its {@code WebSearchCallCompletedEvent} form. */
    public static StreamEvents of(WebSearchCallCompletedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code WebSearchCallCompletedEvent}, or {@code null} when it has another form */
    public WebSearchCallCompletedEvent asWebSearchCallCompletedEvent() {
        return Json.<WebSearchCallCompletedEvent>as(raw(), WebSearchCallCompletedEvent::matches, WebSearchCallCompletedEvent::of);
    }

    /** Creates this value from its {@code CustomToolCallInputDeltaEvent} form. */
    public static StreamEvents of(CustomToolCallInputDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code CustomToolCallInputDeltaEvent}, or {@code null} when it has another form */
    public CustomToolCallInputDeltaEvent asCustomToolCallInputDeltaEvent() {
        return Json.<CustomToolCallInputDeltaEvent>as(raw(), CustomToolCallInputDeltaEvent::matches, CustomToolCallInputDeltaEvent::of);
    }

    /** Creates this value from its {@code CustomToolCallInputDoneEvent} form. */
    public static StreamEvents of(CustomToolCallInputDoneEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code CustomToolCallInputDoneEvent}, or {@code null} when it has another form */
    public CustomToolCallInputDoneEvent asCustomToolCallInputDoneEvent() {
        return Json.<CustomToolCallInputDoneEvent>as(raw(), CustomToolCallInputDoneEvent::matches, CustomToolCallInputDoneEvent::of);
    }

    /** Creates this value from its {@code ApplyPatchCallOperationDiffDeltaEvent} form. */
    public static StreamEvents of(ApplyPatchCallOperationDiffDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchCallOperationDiffDeltaEvent}, or {@code null} when it has another form */
    public ApplyPatchCallOperationDiffDeltaEvent asApplyPatchCallOperationDiffDeltaEvent() {
        return Json.<ApplyPatchCallOperationDiffDeltaEvent>as(raw(), ApplyPatchCallOperationDiffDeltaEvent::matches, ApplyPatchCallOperationDiffDeltaEvent::of);
    }

    /** Creates this value from its {@code ApplyPatchCallOperationDiffDoneEvent} form. */
    public static StreamEvents of(ApplyPatchCallOperationDiffDoneEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code ApplyPatchCallOperationDiffDoneEvent}, or {@code null} when it has another form */
    public ApplyPatchCallOperationDiffDoneEvent asApplyPatchCallOperationDiffDoneEvent() {
        return Json.<ApplyPatchCallOperationDiffDoneEvent>as(raw(), ApplyPatchCallOperationDiffDoneEvent::matches, ApplyPatchCallOperationDiffDoneEvent::of);
    }

    /** Creates this value from its {@code FusionCallInProgressEvent} form. */
    public static StreamEvents of(FusionCallInProgressEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionCallInProgressEvent}, or {@code null} when it has another form */
    public FusionCallInProgressEvent asFusionCallInProgressEvent() {
        return Json.<FusionCallInProgressEvent>as(raw(), FusionCallInProgressEvent::matches, FusionCallInProgressEvent::of);
    }

    /** Creates this value from its {@code FusionCallPanelAddedEvent} form. */
    public static StreamEvents of(FusionCallPanelAddedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionCallPanelAddedEvent}, or {@code null} when it has another form */
    public FusionCallPanelAddedEvent asFusionCallPanelAddedEvent() {
        return Json.<FusionCallPanelAddedEvent>as(raw(), FusionCallPanelAddedEvent::matches, FusionCallPanelAddedEvent::of);
    }

    /** Creates this value from its {@code FusionCallPanelDeltaEvent} form. */
    public static StreamEvents of(FusionCallPanelDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionCallPanelDeltaEvent}, or {@code null} when it has another form */
    public FusionCallPanelDeltaEvent asFusionCallPanelDeltaEvent() {
        return Json.<FusionCallPanelDeltaEvent>as(raw(), FusionCallPanelDeltaEvent::matches, FusionCallPanelDeltaEvent::of);
    }

    /** Creates this value from its {@code FusionCallPanelReasoningDeltaEvent} form. */
    public static StreamEvents of(FusionCallPanelReasoningDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionCallPanelReasoningDeltaEvent}, or {@code null} when it has another form */
    public FusionCallPanelReasoningDeltaEvent asFusionCallPanelReasoningDeltaEvent() {
        return Json.<FusionCallPanelReasoningDeltaEvent>as(raw(), FusionCallPanelReasoningDeltaEvent::matches, FusionCallPanelReasoningDeltaEvent::of);
    }

    /** Creates this value from its {@code FusionCallPanelCompletedEvent} form. */
    public static StreamEvents of(FusionCallPanelCompletedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionCallPanelCompletedEvent}, or {@code null} when it has another form */
    public FusionCallPanelCompletedEvent asFusionCallPanelCompletedEvent() {
        return Json.<FusionCallPanelCompletedEvent>as(raw(), FusionCallPanelCompletedEvent::matches, FusionCallPanelCompletedEvent::of);
    }

    /** Creates this value from its {@code FusionCallPanelFailedEvent} form. */
    public static StreamEvents of(FusionCallPanelFailedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionCallPanelFailedEvent}, or {@code null} when it has another form */
    public FusionCallPanelFailedEvent asFusionCallPanelFailedEvent() {
        return Json.<FusionCallPanelFailedEvent>as(raw(), FusionCallPanelFailedEvent::matches, FusionCallPanelFailedEvent::of);
    }

    /** Creates this value from its {@code FusionCallAnalysisInProgressEvent} form. */
    public static StreamEvents of(FusionCallAnalysisInProgressEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionCallAnalysisInProgressEvent}, or {@code null} when it has another form */
    public FusionCallAnalysisInProgressEvent asFusionCallAnalysisInProgressEvent() {
        return Json.<FusionCallAnalysisInProgressEvent>as(raw(), FusionCallAnalysisInProgressEvent::matches, FusionCallAnalysisInProgressEvent::of);
    }

    /** Creates this value from its {@code FusionCallAnalysisCompletedEvent} form. */
    public static StreamEvents of(FusionCallAnalysisCompletedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionCallAnalysisCompletedEvent}, or {@code null} when it has another form */
    public FusionCallAnalysisCompletedEvent asFusionCallAnalysisCompletedEvent() {
        return Json.<FusionCallAnalysisCompletedEvent>as(raw(), FusionCallAnalysisCompletedEvent::matches, FusionCallAnalysisCompletedEvent::of);
    }

    /** Creates this value from its {@code FusionCallCompletedEvent} form. */
    public static StreamEvents of(FusionCallCompletedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code FusionCallCompletedEvent}, or {@code null} when it has another form */
    public FusionCallCompletedEvent asFusionCallCompletedEvent() {
        return Json.<FusionCallCompletedEvent>as(raw(), FusionCallCompletedEvent::matches, FusionCallCompletedEvent::of);
    }

    /** Creates this value from its {@code McpListToolsInProgressEvent} form. */
    public static StreamEvents of(McpListToolsInProgressEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpListToolsInProgressEvent}, or {@code null} when it has another form */
    public McpListToolsInProgressEvent asMcpListToolsInProgressEvent() {
        return Json.<McpListToolsInProgressEvent>as(raw(), McpListToolsInProgressEvent::matches, McpListToolsInProgressEvent::of);
    }

    /** Creates this value from its {@code McpListToolsCompletedEvent} form. */
    public static StreamEvents of(McpListToolsCompletedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpListToolsCompletedEvent}, or {@code null} when it has another form */
    public McpListToolsCompletedEvent asMcpListToolsCompletedEvent() {
        return Json.<McpListToolsCompletedEvent>as(raw(), McpListToolsCompletedEvent::matches, McpListToolsCompletedEvent::of);
    }

    /** Creates this value from its {@code McpListToolsFailedEvent} form. */
    public static StreamEvents of(McpListToolsFailedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpListToolsFailedEvent}, or {@code null} when it has another form */
    public McpListToolsFailedEvent asMcpListToolsFailedEvent() {
        return Json.<McpListToolsFailedEvent>as(raw(), McpListToolsFailedEvent::matches, McpListToolsFailedEvent::of);
    }

    /** Creates this value from its {@code McpCallInProgressEvent} form. */
    public static StreamEvents of(McpCallInProgressEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpCallInProgressEvent}, or {@code null} when it has another form */
    public McpCallInProgressEvent asMcpCallInProgressEvent() {
        return Json.<McpCallInProgressEvent>as(raw(), McpCallInProgressEvent::matches, McpCallInProgressEvent::of);
    }

    /** Creates this value from its {@code McpCallArgumentsDeltaEvent} form. */
    public static StreamEvents of(McpCallArgumentsDeltaEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpCallArgumentsDeltaEvent}, or {@code null} when it has another form */
    public McpCallArgumentsDeltaEvent asMcpCallArgumentsDeltaEvent() {
        return Json.<McpCallArgumentsDeltaEvent>as(raw(), McpCallArgumentsDeltaEvent::matches, McpCallArgumentsDeltaEvent::of);
    }

    /** Creates this value from its {@code McpCallArgumentsDoneEvent} form. */
    public static StreamEvents of(McpCallArgumentsDoneEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpCallArgumentsDoneEvent}, or {@code null} when it has another form */
    public McpCallArgumentsDoneEvent asMcpCallArgumentsDoneEvent() {
        return Json.<McpCallArgumentsDoneEvent>as(raw(), McpCallArgumentsDoneEvent::matches, McpCallArgumentsDoneEvent::of);
    }

    /** Creates this value from its {@code McpCallCompletedEvent} form. */
    public static StreamEvents of(McpCallCompletedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpCallCompletedEvent}, or {@code null} when it has another form */
    public McpCallCompletedEvent asMcpCallCompletedEvent() {
        return Json.<McpCallCompletedEvent>as(raw(), McpCallCompletedEvent::matches, McpCallCompletedEvent::of);
    }

    /** Creates this value from its {@code McpCallFailedEvent} form. */
    public static StreamEvents of(McpCallFailedEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code McpCallFailedEvent}, or {@code null} when it has another form */
    public McpCallFailedEvent asMcpCallFailedEvent() {
        return Json.<McpCallFailedEvent>as(raw(), McpCallFailedEvent::matches, McpCallFailedEvent::of);
    }

    /** Creates this value from its {@code DebugEvent} form. */
    public static StreamEvents of(DebugEvent value) {
        return of((Object) value);
    }

    /** @return this value as {@code DebugEvent}, or {@code null} when it has another form */
    public DebugEvent asDebugEvent() {
        return Json.<DebugEvent>as(raw(), DebugEvent::matches, DebugEvent::of);
    }

    /** @return JSON field {@code sequence_number}, which every form has, or {@code null} when absent */
    public Long sequenceNumber() {
        return get("sequence_number", Json::integer);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
