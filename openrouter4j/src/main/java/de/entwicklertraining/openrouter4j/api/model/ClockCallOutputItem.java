package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The timestamp returned by the provider-hosted clock.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ClockCallOutputItem extends JsonValue {

    private ClockCallOutputItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ClockCallOutputItem of(Object raw) {
        return raw == null ? null : new ClockCallOutputItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "clock_call_output") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code call_id}, {@code null} (a list or map: empty) when absent
     */
    public String callId() {
        return get("call_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Replay the original ISO 8601 timestamp with all fractional digits.
     *
     * @return JSON field {@code output}, {@code null} (a list or map: empty) when absent
     */
    public String output() {
        return get("output", Json::string);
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
            json.put("type", "clock_call_output");
        }

        /** Sets {@code call_id}.  */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code output}. Replay the original ISO 8601 timestamp with all fractional digits. */
        public Builder output(String value) {
            Json.put(json, "output", value);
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

        public ClockCallOutputItem build() {

            Json.require(json, "call_id");

            Json.require(json, "id");

            Json.require(json, "output");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
