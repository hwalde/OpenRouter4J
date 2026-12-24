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
public final class BatchResultResponseBodyAudioSpeechUsage extends JsonValue {

    private BatchResultResponseBodyAudioSpeechUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyAudioSpeechUsage of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyAudioSpeechUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "completion_tokens") && Json.has(raw, "prompt_tokens") && Json.has(raw, "total_tokens") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code completion_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long completionTokens() {
        return get("completion_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code prompt_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long promptTokens() {
        return get("prompt_tokens", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code total_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long totalTokens() {
        return get("total_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code completion_tokens}.  */
        public Builder completionTokens(Long value) {
            Json.put(json, "completion_tokens", value);
            return this;
        }

        /** Sets {@code completion_tokens}.  */
        public Builder completionTokens(long value) {
            Json.put(json, "completion_tokens", value);
            return this;
        }

        /** Sets {@code prompt_tokens}.  */
        public Builder promptTokens(Long value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets {@code prompt_tokens}.  */
        public Builder promptTokens(long value) {
            Json.put(json, "prompt_tokens", value);
            return this;
        }

        /** Sets {@code total_tokens}.  */
        public Builder totalTokens(Long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets {@code total_tokens}.  */
        public Builder totalTokens(long value) {
            Json.put(json, "total_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyAudioSpeechUsage build() {

            Json.require(json, "completion_tokens");

            Json.require(json, "prompt_tokens");

            Json.require(json, "total_tokens");

            return of(Json.copy(json));
        }
    }
}
