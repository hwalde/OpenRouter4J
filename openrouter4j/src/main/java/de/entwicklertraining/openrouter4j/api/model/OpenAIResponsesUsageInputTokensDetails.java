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
public final class OpenAIResponsesUsageInputTokensDetails extends JsonValue {

    private OpenAIResponsesUsageInputTokensDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponsesUsageInputTokensDetails of(Object raw) {
        return raw == null ? null : new OpenAIResponsesUsageInputTokensDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "cached_tokens") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cache_write_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long cacheWriteTokens() {
        return get("cache_write_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code cache_write_tokens_details}, {@code null} (a list or map: empty) when absent
     */
    public CacheWriteTokensDetails cacheWriteTokensDetails() {
        return get("cache_write_tokens_details", CacheWriteTokensDetails::of);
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

        /** Sets {@code cache_write_tokens}.  */
        public Builder cacheWriteTokens(Long value) {
            Json.put(json, "cache_write_tokens", value);
            return this;
        }

        /** Sets {@code cache_write_tokens}.  */
        public Builder cacheWriteTokens(long value) {
            Json.put(json, "cache_write_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cache_write_tokens}. */
        public Builder cacheWriteTokensNull() {
            json.put("cache_write_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code cache_write_tokens_details}.  */
        public Builder cacheWriteTokensDetails(CacheWriteTokensDetails value) {
            Json.put(json, "cache_write_tokens_details", value);
            return this;
        }

        /** Sets {@code cache_write_tokens_details}.  */
        public Builder cacheWriteTokensDetails(UnaryOperator<CacheWriteTokensDetails.Builder> spec) {
            Json.put(json, "cache_write_tokens_details", spec.apply(CacheWriteTokensDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cache_write_tokens_details}. */
        public Builder cacheWriteTokensDetailsNull() {
            json.put("cache_write_tokens_details", JSONObject.NULL);
            return this;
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

        public OpenAIResponsesUsageInputTokensDetails build() {

            Json.require(json, "cached_tokens");

            return of(Json.copy(json));
        }
    }
}
