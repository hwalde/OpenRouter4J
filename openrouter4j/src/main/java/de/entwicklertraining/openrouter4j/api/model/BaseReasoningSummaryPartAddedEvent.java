package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Event emitted when a reasoning summary part is added
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BaseReasoningSummaryPartAddedEvent extends JsonValue {

    private BaseReasoningSummaryPartAddedEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BaseReasoningSummaryPartAddedEvent of(Object raw) {
        return raw == null ? null : new BaseReasoningSummaryPartAddedEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "response.reasoning_summary_part.added") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code item_id}, {@code null} (a list or map: empty) when absent
     */
    public String itemId() {
        return get("item_id", Json::string);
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
     * @return JSON field {@code part}, {@code null} (a list or map: empty) when absent
     */
    public ReasoningSummaryText part() {
        return get("part", ReasoningSummaryText::of);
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
     * @return JSON field {@code summary_index}, {@code null} (a list or map: empty) when absent
     */
    public Long summaryIndex() {
        return get("summary_index", Json::integer);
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
            json.put("type", "response.reasoning_summary_part.added");
        }

        /** Sets {@code item_id}.  */
        public Builder itemId(String value) {
            Json.put(json, "item_id", value);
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

        /** Sets {@code part}.  */
        public Builder part(ReasoningSummaryText value) {
            Json.put(json, "part", value);
            return this;
        }

        /** Sets {@code part}.  */
        public Builder part(UnaryOperator<ReasoningSummaryText.Builder> spec) {
            Json.put(json, "part", spec.apply(ReasoningSummaryText.builder()).build());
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

        /** Sets {@code summary_index}.  */
        public Builder summaryIndex(Long value) {
            Json.put(json, "summary_index", value);
            return this;
        }

        /** Sets {@code summary_index}.  */
        public Builder summaryIndex(long value) {
            Json.put(json, "summary_index", value);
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

        public BaseReasoningSummaryPartAddedEvent build() {

            Json.require(json, "item_id");

            Json.require(json, "output_index");

            Json.require(json, "part");

            Json.require(json, "sequence_number");

            Json.require(json, "summary_index");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
