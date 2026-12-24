package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Reasoning settings applied from this point in the conversation onward
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ConfigurationUpdateReasoning extends JsonValue {

    private ConfigurationUpdateReasoning(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ConfigurationUpdateReasoning of(Object raw) {
        return raw == null ? null : new ConfigurationUpdateReasoning(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "effort") && raw != null;
    }

    /**
     * Reasoning effort to apply from this point in the conversation onward
     *
     * @return JSON field {@code effort}, {@code null} (a list or map: empty) when absent
     */
    public String effort() {
        return get("effort", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code effort}. Reasoning effort to apply from this point in the conversation onward */
        public Builder effort(String value) {
            Json.put(json, "effort", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ConfigurationUpdateReasoning build() {

            Json.require(json, "effort");

            return of(Json.copy(json));
        }
    }
}
