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
public final class OutputItemAddedEvent extends JsonValue {

    private OutputItemAddedEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemAddedEvent of(Object raw) {
        return raw == null ? null : new OutputItemAddedEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "response.output_item.added") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code item}, {@code null} (a list or map: empty) when absent
     */
    public OutputItemAddedEventItem item() {
        return get("item", OutputItemAddedEventItem::of);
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
        public Builder item(OutputItemAddedEventItem value) {
            Json.put(json, "item", value);
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputMessage value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemReasoning value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemFunctionCall value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemCustomToolCall value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemWebSearchCall value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemFileSearchCall value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemImageGenerationCall value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemApplyPatchCall value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemCodeInterpreterCall value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemCompaction value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(ReasoningDeadlineItem value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(CurrentTimeReminderItem value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(ClockCallItem value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(ClockCallOutputItem value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemMcpListTools value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemMcpCall value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemMcpApprovalRequest value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemToolSearchCall value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemVideoMetadataCall value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
            return this;
        }

        /** Sets {@code item}.  */
        public Builder item(OutputItemVideoReadCall value) {
            Json.put(json, "item", OutputItemAddedEventItem.of(value));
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

        public OutputItemAddedEvent build() {

            Json.require(json, "item");

            Json.require(json, "output_index");

            Json.require(json, "sequence_number");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
