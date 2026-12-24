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
public final class BatchResultResponseBodyChatCompletionChoicesItemLogprobs extends JsonValue {

    private BatchResultResponseBodyChatCompletionChoicesItemLogprobs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionChoicesItemLogprobs of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionChoicesItemLogprobs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, or {@code null} when absent
     */
    public List<BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItem> content() {
        return get("content", Json.list(BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code refusal}, or {@code null} when absent
     */
    public List<BatchResultResponseBodyChatCompletionChoicesItemLogprobsRefusalItem> refusal() {
        return get("refusal", Json.list(BatchResultResponseBodyChatCompletionChoicesItemLogprobsRefusalItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code content}.  */
        public Builder content(List<BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItem> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItem... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content}. */
        public Builder contentNull() {
            json.put("content", JSONObject.NULL);
            return this;
        }

        /** Sets {@code refusal}.  */
        public Builder refusal(List<BatchResultResponseBodyChatCompletionChoicesItemLogprobsRefusalItem> value) {
            Json.put(json, "refusal", value);
            return this;
        }

        /** Sets {@code refusal}.  */
        public Builder refusal(BatchResultResponseBodyChatCompletionChoicesItemLogprobsRefusalItem... values) {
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

        public BatchResultResponseBodyChatCompletionChoicesItemLogprobs build() {

            Json.require(json, "content");

            return of(json);
        }
    }
}
