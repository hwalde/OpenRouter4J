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
public final class OpenAIResponsesUsageOutputTokensDetails extends JsonValue {

    private OpenAIResponsesUsageOutputTokensDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponsesUsageOutputTokensDetails of(Object raw) {
        return raw == null ? null : new OpenAIResponsesUsageOutputTokensDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "reasoning_tokens") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code reasoning_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long reasoningTokens() {
        return get("reasoning_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code reasoning_tokens}.  */
        public Builder reasoningTokens(Long value) {
            Json.put(json, "reasoning_tokens", value);
            return this;
        }

        /** Sets {@code reasoning_tokens}.  */
        public Builder reasoningTokens(long value) {
            Json.put(json, "reasoning_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OpenAIResponsesUsageOutputTokensDetails build() {

            Json.require(json, "reasoning_tokens");

            return of(Json.copy(json));
        }
    }
}
