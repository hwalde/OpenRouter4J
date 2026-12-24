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
public final class PrivateEndpointSettingsCompletions extends JsonValue {

    private PrivateEndpointSettingsCompletions(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointSettingsCompletions of(Object raw) {
        return raw == null ? null : new PrivateEndpointSettingsCompletions(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "chat") && Json.has(raw, "text") && raw != null;
    }

    /**
     * Serves `/chat/completions`; `null` uses the provider default.
     *
     * @return JSON field {@code chat}, {@code null} (a list or map: empty) when absent
     */
    public Boolean chat() {
        return get("chat", Json::bool);
    }

    /**
     * Serves `/completions`; `null` uses the provider default.
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public Boolean text() {
        return get("text", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code chat}. Serves `/chat/completions`; `null` uses the provider default. */
        public Builder chat(Boolean value) {
            Json.put(json, "chat", value);
            return this;
        }

        /** Sets {@code chat}. Serves `/chat/completions`; `null` uses the provider default. */
        public Builder chat(boolean value) {
            Json.put(json, "chat", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code chat}. */
        public Builder chatNull() {
            json.put("chat", JSONObject.NULL);
            return this;
        }

        /** Sets {@code text}. Serves `/completions`; `null` uses the provider default. */
        public Builder text(Boolean value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets {@code text}. Serves `/completions`; `null` uses the provider default. */
        public Builder text(boolean value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code text}. */
        public Builder textNull() {
            json.put("text", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointSettingsCompletions build() {

            Json.require(json, "chat");

            Json.require(json, "text");

            return of(Json.copy(json));
        }
    }
}
