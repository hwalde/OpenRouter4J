package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Detailed completion token usage
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatUsageCompletionTokensDetails extends JsonValue {

    private ChatUsageCompletionTokensDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatUsageCompletionTokensDetails of(Object raw) {
        return raw == null ? null : new ChatUsageCompletionTokensDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Accepted prediction tokens
     *
     * @return JSON field {@code accepted_prediction_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long acceptedPredictionTokens() {
        return get("accepted_prediction_tokens", Json::integer);
    }

    /**
     * Tokens used for audio output
     *
     * @return JSON field {@code audio_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long audioTokens() {
        return get("audio_tokens", Json::integer);
    }

    /**
     * Tokens used for reasoning
     *
     * @return JSON field {@code reasoning_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long reasoningTokens() {
        return get("reasoning_tokens", Json::integer);
    }

    /**
     * Rejected prediction tokens
     *
     * @return JSON field {@code rejected_prediction_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long rejectedPredictionTokens() {
        return get("rejected_prediction_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code accepted_prediction_tokens}. Accepted prediction tokens */
        public Builder acceptedPredictionTokens(Long value) {
            Json.put(json, "accepted_prediction_tokens", value);
            return this;
        }

        /** Sets {@code accepted_prediction_tokens}. Accepted prediction tokens */
        public Builder acceptedPredictionTokens(long value) {
            Json.put(json, "accepted_prediction_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code accepted_prediction_tokens}. */
        public Builder acceptedPredictionTokensNull() {
            json.put("accepted_prediction_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code audio_tokens}. Tokens used for audio output */
        public Builder audioTokens(Long value) {
            Json.put(json, "audio_tokens", value);
            return this;
        }

        /** Sets {@code audio_tokens}. Tokens used for audio output */
        public Builder audioTokens(long value) {
            Json.put(json, "audio_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code audio_tokens}. */
        public Builder audioTokensNull() {
            json.put("audio_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reasoning_tokens}. Tokens used for reasoning */
        public Builder reasoningTokens(Long value) {
            Json.put(json, "reasoning_tokens", value);
            return this;
        }

        /** Sets {@code reasoning_tokens}. Tokens used for reasoning */
        public Builder reasoningTokens(long value) {
            Json.put(json, "reasoning_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reasoning_tokens}. */
        public Builder reasoningTokensNull() {
            json.put("reasoning_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code rejected_prediction_tokens}. Rejected prediction tokens */
        public Builder rejectedPredictionTokens(Long value) {
            Json.put(json, "rejected_prediction_tokens", value);
            return this;
        }

        /** Sets {@code rejected_prediction_tokens}. Rejected prediction tokens */
        public Builder rejectedPredictionTokens(long value) {
            Json.put(json, "rejected_prediction_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code rejected_prediction_tokens}. */
        public Builder rejectedPredictionTokensNull() {
            json.put("rejected_prediction_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatUsageCompletionTokensDetails build() {

            return of(Json.copy(json));
        }
    }
}
