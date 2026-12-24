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
public final class AnthropicCacheCreation extends JsonValue {

    private AnthropicCacheCreation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicCacheCreation of(Object raw) {
        return raw == null ? null : new AnthropicCacheCreation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "ephemeral_1h_input_tokens") && Json.has(raw, "ephemeral_5m_input_tokens") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code ephemeral_1h_input_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long ephemeral1hInputTokens() {
        return get("ephemeral_1h_input_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code ephemeral_5m_input_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long ephemeral5mInputTokens() {
        return get("ephemeral_5m_input_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code ephemeral_1h_input_tokens}.  */
        public Builder ephemeral1hInputTokens(Long value) {
            Json.put(json, "ephemeral_1h_input_tokens", value);
            return this;
        }

        /** Sets {@code ephemeral_1h_input_tokens}.  */
        public Builder ephemeral1hInputTokens(long value) {
            Json.put(json, "ephemeral_1h_input_tokens", value);
            return this;
        }

        /** Sets {@code ephemeral_5m_input_tokens}.  */
        public Builder ephemeral5mInputTokens(Long value) {
            Json.put(json, "ephemeral_5m_input_tokens", value);
            return this;
        }

        /** Sets {@code ephemeral_5m_input_tokens}.  */
        public Builder ephemeral5mInputTokens(long value) {
            Json.put(json, "ephemeral_5m_input_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AnthropicCacheCreation build() {

            Json.require(json, "ephemeral_1h_input_tokens");

            Json.require(json, "ephemeral_5m_input_tokens");

            return of(Json.copy(json));
        }
    }
}
