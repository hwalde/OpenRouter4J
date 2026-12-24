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
public final class AlignmentUnavailableCallRecord extends JsonValue {

    private AlignmentUnavailableCallRecord(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AlignmentUnavailableCallRecord of(Object raw) {
        return raw == null ? null : new AlignmentUnavailableCallRecord(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "outcome", "unavailable") && raw != null;
    }

    /**
     * Number of the record, from 1. A record is one evaluated assistant message; a model call of a server-tool loop that produces several messages has one record per message, and a retry continues the numbering.
     *
     * @return JSON field {@code call}, {@code null} (a list or map: empty) when absent
     */
    public Long call() {
        return get("call", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code outcome}, {@code null} (a list or map: empty) when absent
     */
    public String outcome() {
        return get("outcome", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code reason}, {@code null} (a list or map: empty) when absent
     */
    public String reason() {
        return get("reason", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("outcome", "unavailable");
        }

        /** Sets {@code call}. Number of the record, from 1. A record is one evaluated assistant message; a model call of a server-tool loop that produces several messages has one record per message, and a retry continues the numbering. */
        public Builder call(Long value) {
            Json.put(json, "call", value);
            return this;
        }

        /** Sets {@code call}. Number of the record, from 1. A record is one evaluated assistant message; a model call of a server-tool loop that produces several messages has one record per message, and a retry continues the numbering. */
        public Builder call(long value) {
            Json.put(json, "call", value);
            return this;
        }

        /** Sets {@code outcome}.  */
        public Builder outcome(String value) {
            Json.put(json, "outcome", value);
            return this;
        }

        /** Sets {@code reason}.  */
        public Builder reason(String value) {
            Json.put(json, "reason", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AlignmentUnavailableCallRecord build() {

            Json.require(json, "call");

            Json.require(json, "outcome");

            Json.require(json, "reason");

            return of(Json.copy(json));
        }
    }
}
