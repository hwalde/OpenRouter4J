package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Event emitted when a response is in progress
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OpenResponsesInProgressEvent extends JsonValue {

    private OpenResponsesInProgressEvent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenResponsesInProgressEvent of(Object raw) {
        return raw == null ? null : new OpenResponsesInProgressEvent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "response.in_progress") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code response}, {@code null} (a list or map: empty) when absent
     */
    public OpenResponsesResult response() {
        return get("response", OpenResponsesResult::of);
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
            json.put("type", "response.in_progress");
        }

        /** Sets {@code response}.  */
        public Builder response(OpenResponsesResult value) {
            Json.put(json, "response", value);
            return this;
        }

        /** Sets {@code response}.  */
        public Builder response(UnaryOperator<OpenResponsesResult.Builder> spec) {
            Json.put(json, "response", spec.apply(OpenResponsesResult.builder()).build());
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

        public OpenResponsesInProgressEvent build() {

            Json.require(json, "response");

            Json.require(json, "sequence_number");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
