package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Log probabilities for the completion
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatTokenLogprobs extends JsonValue {

    private ChatTokenLogprobs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatTokenLogprobs of(Object raw) {
        return raw == null ? null : new ChatTokenLogprobs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Log probabilities for content tokens
     *
     * @return JSON field {@code content}, or {@code null} when absent
     */
    public List<ChatTokenLogprob> content() {
        return get("content", Json.list(ChatTokenLogprob::of));
    }

    /**
     * Log probabilities for refusal tokens
     *
     * @return JSON field {@code refusal}, or {@code null} when absent
     */
    public List<ChatTokenLogprob> refusal() {
        return get("refusal", Json.list(ChatTokenLogprob::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code content}. Log probabilities for content tokens */
        public Builder content(List<ChatTokenLogprob> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}. Log probabilities for content tokens */
        public Builder content(ChatTokenLogprob... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content}. */
        public Builder contentNull() {
            json.put("content", JSONObject.NULL);
            return this;
        }

        /** Sets {@code refusal}. Log probabilities for refusal tokens */
        public Builder refusal(List<ChatTokenLogprob> value) {
            Json.put(json, "refusal", value);
            return this;
        }

        /** Sets {@code refusal}. Log probabilities for refusal tokens */
        public Builder refusal(ChatTokenLogprob... values) {
            Json.put(json, "refusal", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code refusal}. */
        public Builder refusalNull() {
            json.put("refusal", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatTokenLogprobs build() {

            Json.require(json, "content");

            return of(json);
        }
    }
}
