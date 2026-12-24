package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Of `input_tokens`, those the provider served from its prompt cache.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsUsageInputTokensDetails extends JsonValue {

    private DecisionsUsageInputTokensDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsUsageInputTokensDetails of(Object raw) {
        return raw == null ? null : new DecisionsUsageInputTokensDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "cached_tokens") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cached_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long cachedTokens() {
        return get("cached_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code cached_tokens}.  */
        public Builder cachedTokens(Long value) {
            Json.put(json, "cached_tokens", value);
            return this;
        }

        /** Sets {@code cached_tokens}.  */
        public Builder cachedTokens(long value) {
            Json.put(json, "cached_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsUsageInputTokensDetails build() {

            Json.require(json, "cached_tokens");

            return of(Json.copy(json));
        }
    }
}
