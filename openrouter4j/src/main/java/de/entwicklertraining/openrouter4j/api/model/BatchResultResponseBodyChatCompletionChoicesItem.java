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
public final class BatchResultResponseBodyChatCompletionChoicesItem extends JsonValue {

    private BatchResultResponseBodyChatCompletionChoicesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionChoicesItem of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionChoicesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "finish_reason") && Json.has(raw, "index") && Json.has(raw, "logprobs") && Json.has(raw, "message") && Json.has(raw, "native_finish_reason") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code finish_reason}, {@code null} (a list or map: empty) when absent
     */
    public FinishReason finishReason() {
        return get("finish_reason", FinishReason::of);
    }

    /**
     *
     *
     * @return JSON field {@code index}, {@code null} (a list or map: empty) when absent
     */
    public Long index() {
        return get("index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code logprobs}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyChatCompletionChoicesItemLogprobs logprobs() {
        return get("logprobs", BatchResultResponseBodyChatCompletionChoicesItemLogprobs::of);
    }

    /**
     *
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyChatCompletionChoicesItemMessage message() {
        return get("message", BatchResultResponseBodyChatCompletionChoicesItemMessage::of);
    }

    /**
     *
     *
     * @return JSON field {@code native_finish_reason}, {@code null} (a list or map: empty) when absent
     */
    public String nativeFinishReason() {
        return get("native_finish_reason", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code finish_reason}.  */
        public Builder finishReason(FinishReason value) {
            Json.put(json, "finish_reason", value);
            return this;
        }

        /** Sets {@code finish_reason}.  */
        public Builder finishReason(String value) {
            Json.put(json, "finish_reason", FinishReason.of(value));
            return this;
        }

        /** Sets {@code index}.  */
        public Builder index(Long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code index}.  */
        public Builder index(long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code logprobs}.  */
        public Builder logprobs(BatchResultResponseBodyChatCompletionChoicesItemLogprobs value) {
            Json.put(json, "logprobs", value);
            return this;
        }

        /** Sets {@code logprobs}.  */
        public Builder logprobs(UnaryOperator<BatchResultResponseBodyChatCompletionChoicesItemLogprobs.Builder> spec) {
            Json.put(json, "logprobs", spec.apply(BatchResultResponseBodyChatCompletionChoicesItemLogprobs.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code logprobs}. */
        public Builder logprobsNull() {
            json.put("logprobs", JSONObject.NULL);
            return this;
        }

        /** Sets {@code message}.  */
        public Builder message(BatchResultResponseBodyChatCompletionChoicesItemMessage value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets {@code message}.  */
        public Builder message(UnaryOperator<BatchResultResponseBodyChatCompletionChoicesItemMessage.Builder> spec) {
            Json.put(json, "message", spec.apply(BatchResultResponseBodyChatCompletionChoicesItemMessage.builder()).build());
            return this;
        }

        /** Sets {@code native_finish_reason}.  */
        public Builder nativeFinishReason(String value) {
            Json.put(json, "native_finish_reason", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code native_finish_reason}. */
        public Builder nativeFinishReasonNull() {
            json.put("native_finish_reason", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyChatCompletionChoicesItem build() {

            Json.require(json, "finish_reason");

            Json.require(json, "index");

            Json.require(json, "logprobs");

            Json.require(json, "message");

            Json.require(json, "native_finish_reason");

            return of(Json.copy(json));
        }
    }
}
