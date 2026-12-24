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
public final class ChatNamedToolChoiceFunction extends JsonValue {

    private ChatNamedToolChoiceFunction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatNamedToolChoiceFunction of(Object raw) {
        return raw == null ? null : new ChatNamedToolChoiceFunction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "name") && raw != null;
    }

    /**
     * Function name to call
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code name}. Function name to call */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatNamedToolChoiceFunction build() {

            Json.require(json, "name");

            return of(Json.copy(json));
        }
    }
}
