package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Chat completion choice
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatChoice extends JsonValue {

    private ChatChoice(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatChoice of(Object raw) {
        return raw == null ? null : new ChatChoice(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "finish_reason") && Json.has(raw, "index") && Json.has(raw, "message") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code finish_reason}, {@code null} (a list or map: empty) when absent
     */
    public ChatFinishReasonEnum finishReason() {
        return get("finish_reason", ChatFinishReasonEnum::of);
    }

    /**
     * Choice index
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
    public ChatTokenLogprobs logprobs() {
        return get("logprobs", ChatTokenLogprobs::of);
    }

    /**
     *
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public ChatAssistantMessage message() {
        return get("message", ChatAssistantMessage::of);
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
        public Builder finishReason(ChatFinishReasonEnum value) {
            Json.put(json, "finish_reason", value);
            return this;
        }

        /** Sets {@code finish_reason}.  */
        public Builder finishReason(String value) {
            Json.put(json, "finish_reason", ChatFinishReasonEnum.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code finish_reason}. */
        public Builder finishReasonNull() {
            json.put("finish_reason", JSONObject.NULL);
            return this;
        }

        /** Sets {@code index}. Choice index */
        public Builder index(Long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code index}. Choice index */
        public Builder index(long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code logprobs}.  */
        public Builder logprobs(ChatTokenLogprobs value) {
            Json.put(json, "logprobs", value);
            return this;
        }

        /** Sets {@code logprobs}.  */
        public Builder logprobs(UnaryOperator<ChatTokenLogprobs.Builder> spec) {
            Json.put(json, "logprobs", spec.apply(ChatTokenLogprobs.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code logprobs}. */
        public Builder logprobsNull() {
            json.put("logprobs", JSONObject.NULL);
            return this;
        }

        /** Sets {@code message}.  */
        public Builder message(ChatAssistantMessage value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets {@code message}.  */
        public Builder message(UnaryOperator<ChatAssistantMessage.Builder> spec) {
            Json.put(json, "message", spec.apply(ChatAssistantMessage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatChoice build() {

            Json.require(json, "finish_reason");

            Json.require(json, "index");

            Json.require(json, "message");

            return of(Json.copy(json));
        }
    }
}
