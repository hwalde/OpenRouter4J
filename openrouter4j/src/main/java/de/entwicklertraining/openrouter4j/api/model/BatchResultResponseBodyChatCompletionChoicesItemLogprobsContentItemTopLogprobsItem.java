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
public final class BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItemTopLogprobsItem extends JsonValue {

    private BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItemTopLogprobsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItemTopLogprobsItem of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItemTopLogprobsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "bytes") && Json.has(raw, "logprob") && Json.has(raw, "token") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code bytes}, {@code null} (a list or map: empty) when absent
     */
    public List<Long> bytes() {
        return getList("bytes", Json.list(Json::integer));
    }

    /**
     *
     *
     * @return JSON field {@code logprob}, {@code null} (a list or map: empty) when absent
     */
    public Double logprob() {
        return get("logprob", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code token}, {@code null} (a list or map: empty) when absent
     */
    public String token() {
        return get("token", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code bytes}.  */
        public Builder bytes(List<Long> value) {
            Json.put(json, "bytes", value);
            return this;
        }

        /** Sets {@code bytes}.  */
        public Builder bytes(Long... values) {
            Json.put(json, "bytes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code bytes}.  */
        public Builder addByte(Long value) {
            Json.add(json, "bytes", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code bytes}. */
        public Builder bytesNull() {
            json.put("bytes", JSONObject.NULL);
            return this;
        }

        /** Sets {@code logprob}.  */
        public Builder logprob(Double value) {
            Json.put(json, "logprob", value);
            return this;
        }

        /** Sets {@code logprob}.  */
        public Builder logprob(double value) {
            Json.put(json, "logprob", value);
            return this;
        }

        /** Sets {@code token}.  */
        public Builder token(String value) {
            Json.put(json, "token", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItemTopLogprobsItem build() {

            Json.require(json, "bytes");

            Json.require(json, "logprob");

            Json.require(json, "token");

            return of(Json.copy(json));
        }
    }
}
