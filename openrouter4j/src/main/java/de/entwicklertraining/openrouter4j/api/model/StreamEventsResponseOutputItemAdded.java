package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Event emitted when a new output item is added to the response
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class StreamEventsResponseOutputItemAdded extends JsonValue {

    private StreamEventsResponseOutputItemAdded(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static StreamEventsResponseOutputItemAdded of(Object raw) {
        return raw == null ? null : new StreamEventsResponseOutputItemAdded(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "response.output_item.added") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code item}, {@code null} (a list or map: empty) when absent
     */
    public OutputItems item() {
        return get("item", OutputItems::of);
    }

    /**
     *
     *
     * @return JSON field {@code output_index}, {@code null} (a list or map: empty) when absent
     */
    public Long outputIndex() {
        return get("output_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code sequence_number}, {@code null} (a list or map: empty) when absent
     */
    public Long sequenceNumber() {
        return get("sequence_number", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "response.output_item.added");
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItems value) {
            Json.put(json, "item", value);
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputMessageItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputReasoningItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputFunctionCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputWebSearchCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputFileSearchCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputImageGenerationCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputCodeInterpreterCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputComputerCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputDatetimeItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputWebSearchServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputCodeInterpreterServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputFileSearchServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputImageGenerationServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputBrowserUseServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputBashServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputTextEditorServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputApplyPatchServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputApplyPatchCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputCompactionItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(ReasoningDeadlineItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(CurrentTimeReminderItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(ClockCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(ClockCallOutputItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputShellCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputShellCallOutputItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputShellServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputWebFetchServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputToolSearchServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputMemoryServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(McpListToolsItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(McpCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(McpApprovalRequestItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputSearchModelsServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputFusionServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputAdvisorServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputSubagentServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputFilesServerToolItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputCustomToolCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputToolSearchCallItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputArmorBlockedItem value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemVideoMetadataCall value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemVideoReadCall value) {
            Json.put(json, "item", OutputItems.of(value));
            return this;
        }

        /** Sets {@code output_index}.  */
        public Builder outputIndex(Long value) {
            Json.put(json, "output_index", value);
            return this;
        }

        /** Sets {@code output_index}.  */
        public Builder outputIndex(long value) {
            Json.put(json, "output_index", value);
            return this;
        }

        /** Sets {@code sequence_number}.  */
        public Builder sequenceNumber(Long value) {
            Json.put(json, "sequence_number", value);
            return this;
        }

        /** Sets {@code sequence_number}.  */
        public Builder sequenceNumber(long value) {
            Json.put(json, "sequence_number", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public StreamEventsResponseOutputItemAdded build() {

            Json.require(json, "item");

            Json.require(json, "output_index");

            Json.require(json, "sequence_number");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
