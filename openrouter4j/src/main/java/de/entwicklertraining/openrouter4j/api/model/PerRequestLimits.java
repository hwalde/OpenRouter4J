package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Per-request token limits
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PerRequestLimits extends JsonValue {

    private PerRequestLimits(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PerRequestLimits of(Object raw) {
        return raw == null ? null : new PerRequestLimits(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "completion_tokens") && Json.has(raw, "prompt_tokens") && raw != null;
    }

    /**
     * Maximum completion tokens per request
     *
     * @return JSON field {@code completion_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Double completionTokens() {
        return get("completion_tokens", Json::number);
    }

    /**
     * Maximum prompt tokens per request
     *
     * @return JSON field {@code prompt_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Double promptTokens() {
        return get("prompt_tokens", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code completion_tokens}. Maximum completion tokens per request */
        public Builder completionTokens(Double value) {
            Json.put(json, "completion_tokens", value);
            return this;
        }

        /** Sets {@code completion_tokens}. Maximum completion tokens per request */
        public Builder completionTokens(double value) {
            Json.put(json, "completion_tokens", value);
            return this;
        }

        /** Sets {@code prompt_tokens}. Maximum prompt tokens per request */
        public Builder promptTokens(Double value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets {@code prompt_tokens}. Maximum prompt tokens per request */
        public Builder promptTokens(double value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PerRequestLimits build() {

            Json.require(json, "completion_tokens");

            Json.require(json, "prompt_tokens");

            return of(Json.copy(json));
        }
    }
}
