package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Event emitted when a text delta is streamed
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BaseTextDeltaEvent extends JsonValue {

    private BaseTextDeltaEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BaseTextDeltaEvent of(Object raw) {
        return raw == null ? null : new BaseTextDeltaEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "response.output_text.delta") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content_index}, {@code null} (a list or map: empty) when absent
     */
    public Long contentIndex() {
        return get("content_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code delta}, {@code null} (a list or map: empty) when absent
     */
    public String delta() {
        return get("delta", Json::string);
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
     * @return JSON field {@code logprobs}, {@code null} (a list or map: empty) when absent
     */
    public List<OpenResponsesLogProbs> logprobs() {
        return getList("logprobs", Json.list(OpenResponsesLogProbs::of));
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
            json.put("type", "response.output_text.delta");
        }

        /** Sets {@code content_index}.  */
        public Builder contentIndex(Long value) {
            Json.put(json, "content_index", value);
            return this;
        }

        /** Sets {@code content_index}.  */
        public Builder contentIndex(long value) {
            Json.put(json, "content_index", value);
            return this;
        }

        /** Sets {@code delta}.  */
        public Builder delta(String value) {
            Json.put(json, "delta", value);
            return this;
        }

        /** Sets {@code item_id}.  */
        public Builder itemId(String value) {
            Json.put(json, "item_id", value);
            return this;
        }

        /** Sets {@code logprobs}.  */
        public Builder logprobs(List<OpenResponsesLogProbs> value) {
            Json.put(json, "logprobs", value);
            return this;
        }

        /** Sets {@code logprobs}.  */
        public Builder logprobs(OpenResponsesLogProbs... values) {
            Json.put(json, "logprobs", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code logprobs}.  */
        public Builder addLogprob(OpenResponsesLogProbs value) {
            Json.add(json, "logprobs", value);
            return this;
        }

        /** Adds one entry to {@code logprobs}.  */
        public Builder addLogprob(UnaryOperator<OpenResponsesLogProbs.Builder> spec) {
            Json.add(json, "logprobs", spec.apply(OpenResponsesLogProbs.builder()).build());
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

        public BaseTextDeltaEvent build() {

            Json.require(json, "content_index");

            Json.require(json, "delta");

            Json.require(json, "item_id");

            Json.require(json, "logprobs");

            Json.require(json, "output_index");

            Json.require(json, "sequence_number");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
