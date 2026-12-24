package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Token log probability information
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatTokenLogprob extends JsonValue {

    private ChatTokenLogprob(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatTokenLogprob of(Object raw) {
        return raw == null ? null : new ChatTokenLogprob(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "bytes") && Json.has(raw, "logprob") && Json.has(raw, "token") && Json.has(raw, "top_logprobs") && raw != null;
    }

    /**
     * UTF-8 bytes of the token
     *
     * @return JSON field {@code bytes}, {@code null} (a list or map: empty) when absent
     */
    public List<Long> bytes() {
        return getList("bytes", Json.list(Json::integer));
    }

    /**
     * Log probability of the token
     *
     * @return JSON field {@code logprob}, {@code null} (a list or map: empty) when absent
     */
    public Double logprob() {
        return get("logprob", Json::number);
    }

    /**
     * The token
     *
     * @return JSON field {@code token}, {@code null} (a list or map: empty) when absent
     */
    public String token() {
        return get("token", Json::string);
    }

    /**
     * Top alternative tokens with probabilities
     *
     * @return JSON field {@code top_logprobs}, {@code null} (a list or map: empty) when absent
     */
    public List<ChatTokenLogprobTopLogprobsItem> topLogprobs() {
        return getList("top_logprobs", Json.list(ChatTokenLogprobTopLogprobsItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code bytes}. UTF-8 bytes of the token */
        public Builder bytes(List<Long> value) {
            Json.put(json, "bytes", value);
            return this;
        }

        /** Sets {@code bytes}. UTF-8 bytes of the token */
        public Builder bytes(Long... values) {
            Json.put(json, "bytes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code bytes}. UTF-8 bytes of the token */
        public Builder addByte(Long value) {
            Json.add(json, "bytes", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code bytes}. */
        public Builder bytesNull() {
            json.put("bytes", JSONObject.NULL);
            return this;
        }

        /** Sets {@code logprob}. Log probability of the token */
        public Builder logprob(Double value) {
            Json.put(json, "logprob", value);
            return this;
        }

        /** Sets {@code logprob}. Log probability of the token */
        public Builder logprob(double value) {
            Json.put(json, "logprob", value);
            return this;
        }

        /** Sets {@code token}. The token */
        public Builder token(String value) {
            Json.put(json, "token", value);
            return this;
        }

        /** Sets {@code top_logprobs}. Top alternative tokens with probabilities */
        public Builder topLogprobs(List<ChatTokenLogprobTopLogprobsItem> value) {
            Json.put(json, "top_logprobs", value);
            return this;
        }

        /** Sets {@code top_logprobs}. Top alternative tokens with probabilities */
        public Builder topLogprobs(ChatTokenLogprobTopLogprobsItem... values) {
            Json.put(json, "top_logprobs", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code top_logprobs}. Top alternative tokens with probabilities */
        public Builder addTopLogprob(ChatTokenLogprobTopLogprobsItem value) {
            Json.add(json, "top_logprobs", value);
            return this;
        }

        /** Adds one entry to {@code top_logprobs}. Top alternative tokens with probabilities */
        public Builder addTopLogprob(UnaryOperator<ChatTokenLogprobTopLogprobsItem.Builder> spec) {
            Json.add(json, "top_logprobs", spec.apply(ChatTokenLogprobTopLogprobsItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatTokenLogprob build() {

            Json.require(json, "bytes");

            Json.require(json, "logprob");

            Json.require(json, "token");

            Json.require(json, "top_logprobs");

            return of(Json.copy(json));
        }
    }
}
