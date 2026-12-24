package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Breakdown of tokens used in the prompt.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchResultResponseBodyChatCompletionUsagePromptTokensDetails extends JsonValue {

    private BatchResultResponseBodyChatCompletionUsagePromptTokensDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionUsagePromptTokensDetails of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionUsagePromptTokensDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Tokens used for input audio.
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
    public BatchResultResponseBodyChatCompletionUsagePromptTokensDetailsCacheWriteTokensDetails cacheWriteTokensDetails() {
        return get("cache_write_tokens_details", BatchResultResponseBodyChatCompletionUsagePromptTokensDetailsCacheWriteTokensDetails::of);
    }

    /**
     * Tokens cached by the endpoint.
     *
     * @return JSON field {@code cached_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long cachedTokens() {
        return get("cached_tokens", Json::integer);
    }

    /**
     * Tokens used for input files/documents.
     *
     * @return JSON field {@code file_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long fileTokens() {
        return get("file_tokens", Json::integer);
    }

    /**
     * Tokens used for input video.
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

        /** Sets {@code audio_tokens}. Tokens used for input audio. */
        public Builder audioTokens(Long value) {
            Json.put(json, "audio_tokens", value);
            return this;
        }

        /** Sets {@code audio_tokens}. Tokens used for input audio. */
        public Builder audioTokens(long value) {
            Json.put(json, "audio_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code audio_tokens}. */
        public Builder audioTokensNull() {
            json.put("audio_tokens", JSONObject.NULL);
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

        /** Sends an explicit JSON {@code null} for {@code cache_write_tokens}. */
        public Builder cacheWriteTokensNull() {
            json.put("cache_write_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code cache_write_tokens_details}.  */
        public Builder cacheWriteTokensDetails(BatchResultResponseBodyChatCompletionUsagePromptTokensDetailsCacheWriteTokensDetails value) {
            Json.put(json, "cache_write_tokens_details", value);
            return this;
        }

        /** Sets {@code cache_write_tokens_details}.  */
        public Builder cacheWriteTokensDetails(UnaryOperator<BatchResultResponseBodyChatCompletionUsagePromptTokensDetailsCacheWriteTokensDetails.Builder> spec) {
            Json.put(json, "cache_write_tokens_details", spec.apply(BatchResultResponseBodyChatCompletionUsagePromptTokensDetailsCacheWriteTokensDetails.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cache_write_tokens_details}. */
        public Builder cacheWriteTokensDetailsNull() {
            json.put("cache_write_tokens_details", JSONObject.NULL);
            return this;
        }

        /** Sets {@code cached_tokens}. Tokens cached by the endpoint. */
        public Builder cachedTokens(Long value) {
            Json.put(json, "cached_tokens", value);
            return this;
        }

        /** Sets {@code cached_tokens}. Tokens cached by the endpoint. */
        public Builder cachedTokens(long value) {
            Json.put(json, "cached_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cached_tokens}. */
        public Builder cachedTokensNull() {
            json.put("cached_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code file_tokens}. Tokens used for input files/documents. */
        public Builder fileTokens(Long value) {
            Json.put(json, "file_tokens", value);
            return this;
        }

        /** Sets {@code file_tokens}. Tokens used for input files/documents. */
        public Builder fileTokens(long value) {
            Json.put(json, "file_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code file_tokens}. */
        public Builder fileTokensNull() {
            json.put("file_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code video_tokens}. Tokens used for input video. */
        public Builder videoTokens(Long value) {
            Json.put(json, "video_tokens", value);
            return this;
        }

        /** Sets {@code video_tokens}. Tokens used for input video. */
        public Builder videoTokens(long value) {
            Json.put(json, "video_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code video_tokens}. */
        public Builder videoTokensNull() {
            json.put("video_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyChatCompletionUsagePromptTokensDetails build() {

            return of(Json.copy(json));
        }
    }
}
