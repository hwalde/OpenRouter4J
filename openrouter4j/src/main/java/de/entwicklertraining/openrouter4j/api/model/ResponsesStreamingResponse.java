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
public final class ResponsesStreamingResponse extends JsonValue {

    private ResponsesStreamingResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ResponsesStreamingResponse of(Object raw) {
        return raw == null ? null : new ResponsesStreamingResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public StreamEvents data() {
        return get("data", StreamEvents::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(StreamEvents value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(OpenResponsesCreatedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(OpenResponsesInProgressEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(StreamEventsResponseCompleted value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(StreamEventsResponseIncomplete value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(StreamEventsResponseFailed value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ErrorEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(StreamEventsResponseOutputItemAdded value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(StreamEventsResponseOutputItemDone value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ContentPartAddedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ContentPartDoneEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(TextDeltaEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(TextDoneEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(RefusalDeltaEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(RefusalDoneEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(AnnotationAddedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(FunctionCallArgsDeltaEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(FunctionCallArgsDoneEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ReasoningDeltaEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ReasoningDoneEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ReasoningSummaryPartAddedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ReasoningSummaryPartDoneEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ReasoningSummaryTextDeltaEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ReasoningSummaryTextDoneEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ImageGenCallInProgressEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ImageGenCallGeneratingEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ImageGenCallPartialImageEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ImageGenCallCompletedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(CodeInterpreterCallInProgressEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(CodeInterpreterCallInterpretingEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(CodeInterpreterCallCompletedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(CodeInterpreterCallCodeDeltaEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(CodeInterpreterCallCodeDoneEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(WebSearchCallInProgressEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(WebSearchCallSearchingEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(WebSearchCallCompletedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(CustomToolCallInputDeltaEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(CustomToolCallInputDoneEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ApplyPatchCallOperationDiffDeltaEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ApplyPatchCallOperationDiffDoneEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(FusionCallInProgressEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(FusionCallPanelAddedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(FusionCallPanelDeltaEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(FusionCallPanelReasoningDeltaEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(FusionCallPanelCompletedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(FusionCallPanelFailedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(FusionCallAnalysisInProgressEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(FusionCallAnalysisCompletedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(FusionCallCompletedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(McpListToolsInProgressEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(McpListToolsCompletedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(McpListToolsFailedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(McpCallInProgressEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(McpCallArgumentsDeltaEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(McpCallArgumentsDoneEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(McpCallCompletedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(McpCallFailedEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(DebugEvent value) {
            Json.put(json, "data", StreamEvents.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ResponsesStreamingResponse build() {

            Json.require(json, "data");

            return of(Json.copy(json));
        }
    }
}
