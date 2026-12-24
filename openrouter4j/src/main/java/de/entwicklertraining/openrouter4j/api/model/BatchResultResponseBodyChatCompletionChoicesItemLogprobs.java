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
        return Json.has(raw, "content") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItem> content() {
        return getList("content", Json.list(BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code refusal}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchResultResponseBodyChatCompletionChoicesItemLogprobsRefusalItem> refusal() {
        return getList("refusal", Json.list(BatchResultResponseBodyChatCompletionChoicesItemLogprobsRefusalItem::of));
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

        /** Adds one entry to {@code content}.  */
        public Builder addContent(BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItem value) {
            Json.add(json, "content", value);
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(UnaryOperator<BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItem.Builder> spec) {
            Json.add(json, "content", spec.apply(BatchResultResponseBodyChatCompletionChoicesItemLogprobsContentItem.builder()).build());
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

        /** Adds one entry to {@code refusal}.  */
        public Builder addRefusal(BatchResultResponseBodyChatCompletionChoicesItemLogprobsRefusalItem value) {
            Json.add(json, "refusal", value);
            return this;
        }

        /** Adds one entry to {@code refusal}.  */
        public Builder addRefusal(UnaryOperator<BatchResultResponseBodyChatCompletionChoicesItemLogprobsRefusalItem.Builder> spec) {
            Json.add(json, "refusal", spec.apply(BatchResultResponseBodyChatCompletionChoicesItemLogprobsRefusalItem.builder()).build());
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

            return of(Json.copy(json));
        }
    }
}
