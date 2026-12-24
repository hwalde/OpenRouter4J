package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Breakdown of cache_write_tokens by cache TTL. Only returned when the provider bills cache writes by TTL.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchResultResponseBodyChatCompletionUsagePromptTokensDetailsCacheWriteTokensDetails extends JsonValue {

    private BatchResultResponseBodyChatCompletionUsagePromptTokensDetailsCacheWriteTokensDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionUsagePromptTokensDetailsCacheWriteTokensDetails of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionUsagePromptTokensDetailsCacheWriteTokensDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Cache-write tokens written with a 12-hour TTL.
     *
     * @return JSON field {@code ttl_12h_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long ttl12hTokens() {
        return get("ttl_12h_tokens", Json::integer);
    }

    /**
     * Cache-write tokens written with a 30-minute TTL.
     *
     * @return JSON field {@code ttl_30m_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long ttl30mTokens() {
        return get("ttl_30m_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code ttl_12h_tokens}. Cache-write tokens written with a 12-hour TTL. */
        public Builder ttl12hTokens(Long value) {
            Json.put(json, "ttl_12h_tokens", value);
            return this;
        }

        /** Sets {@code ttl_12h_tokens}. Cache-write tokens written with a 12-hour TTL. */
        public Builder ttl12hTokens(long value) {
            Json.put(json, "ttl_12h_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ttl_12h_tokens}. */
        public Builder ttl12hTokensNull() {
            json.put("ttl_12h_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code ttl_30m_tokens}. Cache-write tokens written with a 30-minute TTL. */
        public Builder ttl30mTokens(Long value) {
            Json.put(json, "ttl_30m_tokens", value);
            return this;
        }

        /** Sets {@code ttl_30m_tokens}. Cache-write tokens written with a 30-minute TTL. */
        public Builder ttl30mTokens(long value) {
            Json.put(json, "ttl_30m_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ttl_30m_tokens}. */
        public Builder ttl30mTokensNull() {
            json.put("ttl_30m_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyChatCompletionUsagePromptTokensDetailsCacheWriteTokensDetails build() {

            return of(Json.copy(json));
        }
    }
}
