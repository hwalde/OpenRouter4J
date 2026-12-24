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
public final class BatchResultResponseBodyChatCompletionChoicesItemMessage extends JsonValue {

    private BatchResultResponseBodyChatCompletionChoicesItemMessage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionChoicesItemMessage of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionChoicesItemMessage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "role", "assistant") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code annotations}, or {@code null} when absent
     */
    public List<ChatAnnotation> annotations() {
        return get("annotations", Json.list(ChatAnnotation::of));
    }

    /**
     *
     *
     * @return JSON field {@code content}, or {@code null} when absent
     */
    public String content() {
        return get("content", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code images}, or {@code null} when absent
     */
    public List<BatchResultResponseBodyChatCompletionChoicesItemMessageImagesItem> images() {
        return get("images", Json.list(BatchResultResponseBodyChatCompletionChoicesItemMessageImagesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code reasoning}, or {@code null} when absent
     */
    public String reasoning() {
        return get("reasoning", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code reasoning_details}, or {@code null} when absent
     */
    public List<BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem> reasoningDetails() {
        return get("reasoning_details", Json.list(BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code refusal}, or {@code null} when absent
     */
    public String refusal() {
        return get("refusal", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code role}, or {@code null} when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tool_calls}, or {@code null} when absent
     */
    public List<BatchResultResponseBodyChatCompletionChoicesItemMessageToolCallsItem> toolCalls() {
        return get("tool_calls", Json.list(BatchResultResponseBodyChatCompletionChoicesItemMessageToolCallsItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("role", "assistant");
        }

        /** Sets {@code annotations}.  */
        public Builder annotations(List<ChatAnnotation> value) {
            Json.put(json, "annotations", value);
            return this;
        }

        /** Sets {@code annotations}.  */
        public Builder annotations(ChatAnnotation... values) {
            Json.put(json, "annotations", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code content}. */
        public Builder contentNull() {
            json.put("content", JSONObject.NULL);
            return this;
        }

        /** Sets {@code images}.  */
        public Builder images(List<BatchResultResponseBodyChatCompletionChoicesItemMessageImagesItem> value) {
            Json.put(json, "images", value);
            return this;
        }

        /** Sets {@code images}.  */
        public Builder images(BatchResultResponseBodyChatCompletionChoicesItemMessageImagesItem... values) {
            Json.put(json, "images", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code images}. */
        public Builder imagesNull() {
            json.put("images", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(String value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reasoning}. */
        public Builder reasoningNull() {
            json.put("reasoning", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reasoning_details}.  */
        public Builder reasoningDetails(List<BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem> value) {
            Json.put(json, "reasoning_details", value);
            return this;
        }

        /** Sets {@code reasoning_details}.  */
        public Builder reasoningDetails(BatchResultResponseBodyChatCompletionChoicesItemMessageReasoningDetailsItem... values) {
            Json.put(json, "reasoning_details", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reasoning_details}. */
        public Builder reasoningDetailsNull() {
            json.put("reasoning_details", JSONObject.NULL);
            return this;
        }

        /** Sets {@code refusal}.  */
        public Builder refusal(String value) {
            Json.put(json, "refusal", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code refusal}. */
        public Builder refusalNull() {
            json.put("refusal", JSONObject.NULL);
            return this;
        }

        /** Sets {@code role}.  */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code tool_calls}.  */
        public Builder toolCalls(List<BatchResultResponseBodyChatCompletionChoicesItemMessageToolCallsItem> value) {
            Json.put(json, "tool_calls", value);
            return this;
        }

        /** Sets {@code tool_calls}.  */
        public Builder toolCalls(BatchResultResponseBodyChatCompletionChoicesItemMessageToolCallsItem... values) {
            Json.put(json, "tool_calls", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyChatCompletionChoicesItemMessage build() {

            Json.require(json, "content");

            Json.require(json, "refusal");

            Json.require(json, "role");

            return of(json);
        }
    }
}
