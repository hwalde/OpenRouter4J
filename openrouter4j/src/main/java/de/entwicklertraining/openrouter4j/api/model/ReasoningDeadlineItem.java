package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The absolute deadline assigned to this turn.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ReasoningDeadlineItem extends JsonValue {

    private ReasoningDeadlineItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ReasoningDeadlineItem of(Object raw) {
        return raw == null ? null : new ReasoningDeadlineItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "reasoning_deadline") && raw != null;
    }

    /**
     * Replay the original ISO 8601 timestamp with all fractional digits.
     *
     * @return JSON field {@code deadline}, {@code null} (a list or map: empty) when absent
     */
    public String deadline() {
        return get("deadline", Json::string);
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
     *
     *
     * @return JSON field {@code reason}, {@code null} (a list or map: empty) when absent
     */
    public String reason() {
        return get("reason", Json::string);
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
            json.put("type", "reasoning_deadline");
        }

        /** Sets {@code deadline}. Replay the original ISO 8601 timestamp with all fractional digits. */
        public Builder deadline(String value) {
            Json.put(json, "deadline", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code reason}.  */
        public Builder reason(String value) {
            Json.put(json, "reason", value);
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

        public ReasoningDeadlineItem build() {

            Json.require(json, "deadline");

            Json.require(json, "id");

            Json.require(json, "reason");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
