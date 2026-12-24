package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Detailed prompt token usage
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatUsagePromptTokensDetails extends JsonValue {

    private ChatUsagePromptTokensDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatUsagePromptTokensDetails of(Object raw) {
        return raw == null ? null : new ChatUsagePromptTokensDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Audio input tokens
     *
     * @return JSON field {@code audio_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long audioTokens() {
        return get("audio_tokens", Json::integer);
    }

    /**
     * Tokens written to cache. Only returned for models with explicit caching and cache write pricing.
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
     * Cached prompt tokens
     *
     * @return JSON field {@code cached_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long cachedTokens() {
        return get("cached_tokens", Json::integer);
    }

    /**
     * Video input tokens
     *
     * @return JSON field {@code video_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long videoTokens() {
        return get("video_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code audio_tokens}. Audio input tokens */
        public Builder audioTokens(Long value) {
            Json.put(json, "audio_tokens", value);
            return this;
        }

        /** Sets {@code audio_tokens}. Audio input tokens */
        public Builder audioTokens(long value) {
            Json.put(json, "audio_tokens", value);
            return this;
        }

        /** Sets {@code cache_write_tokens}. Tokens written to cache. Only returned for models with explicit caching and cache write pricing. */
        public Builder cacheWriteTokens(Long value) {
            Json.put(json, "cache_write_tokens", value);
            return this;
        }

        /** Sets {@code cache_write_tokens}. Tokens written to cache. Only returned for models with explicit caching and cache write pricing. */
        public Builder cacheWriteTokens(long value) {
            Json.put(json, "cache_write_tokens", value);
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

        /** Sets {@code cached_tokens}. Cached prompt tokens */
        public Builder cachedTokens(Long value) {
            Json.put(json, "cached_tokens", value);
            return this;
        }

        /** Sets {@code cached_tokens}. Cached prompt tokens */
        public Builder cachedTokens(long value) {
            Json.put(json, "cached_tokens", value);
            return this;
        }

        /** Sets {@code video_tokens}. Video input tokens */
        public Builder videoTokens(Long value) {
            Json.put(json, "video_tokens", value);
            return this;
        }

        /** Sets {@code video_tokens}. Video input tokens */
        public Builder videoTokens(long value) {
            Json.put(json, "video_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatUsagePromptTokensDetails build() {

            return of(Json.copy(json));
        }
    }
}
