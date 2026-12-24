package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Task budget for an agentic turn. The model sees a countdown of remaining tokens and uses it to prioritize work and wind down gracefully. Advisory — does not enforce a hard cap.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesOutputConfigTaskBudget extends JsonValue {

    private MessagesOutputConfigTaskBudget(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesOutputConfigTaskBudget of(Object raw) {
        return raw == null ? null : new MessagesOutputConfigTaskBudget(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "tokens") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code remaining}, {@code null} (a list or map: empty) when absent
     */
    public Long remaining() {
        return get("remaining", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code total}, {@code null} (a list or map: empty) when absent
     */
    public Long total() {
        return get("total", Json::integer);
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
            json.put("type", "tokens");
        }

        /** Sets {@code remaining}.  */
        public Builder remaining(Long value) {
            Json.put(json, "remaining", value);
            return this;
        }

        /** Sets {@code remaining}.  */
        public Builder remaining(long value) {
            Json.put(json, "remaining", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code remaining}. */
        public Builder remainingNull() {
            json.put("remaining", JSONObject.NULL);
            return this;
        }

        /** Sets {@code total}.  */
        public Builder total(Long value) {
            Json.put(json, "total", value);
            return this;
        }

        /** Sets {@code total}.  */
        public Builder total(long value) {
            Json.put(json, "total", value);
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

        public MessagesOutputConfigTaskBudget build() {

            Json.require(json, "total");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
