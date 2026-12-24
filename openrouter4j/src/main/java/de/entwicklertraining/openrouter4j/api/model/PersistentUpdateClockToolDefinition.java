package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Hosted clock tool added when switching to persistent reasoning mid-session.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PersistentUpdateClockToolDefinition extends JsonValue {

    private PersistentUpdateClockToolDefinition(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PersistentUpdateClockToolDefinition of(Object raw) {
        return raw == null ? null : new PersistentUpdateClockToolDefinition(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "clock") && raw != null;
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
            json.put("type", "clock");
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

        public PersistentUpdateClockToolDefinition build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
