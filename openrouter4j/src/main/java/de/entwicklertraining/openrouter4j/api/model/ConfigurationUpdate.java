package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Mid-conversation configuration update. Changes reasoning effort from this point onward without invalidating the prompt cache for the preceding turns.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ConfigurationUpdate extends JsonValue {

    private ConfigurationUpdate(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ConfigurationUpdate of(Object raw) {
        return raw == null ? null : new ConfigurationUpdate(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "reasoning") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code reasoning}, {@code null} (a list or map: empty) when absent
     */
    public ConfigurationUpdateReasoning reasoning() {
        return get("reasoning", ConfigurationUpdateReasoning::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(ConfigurationUpdateReasoning value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(UnaryOperator<ConfigurationUpdateReasoning.Builder> spec) {
            Json.put(json, "reasoning", spec.apply(ConfigurationUpdateReasoning.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ConfigurationUpdate build() {

            Json.require(json, "reasoning");

            return of(Json.copy(json));
        }
    }
}
