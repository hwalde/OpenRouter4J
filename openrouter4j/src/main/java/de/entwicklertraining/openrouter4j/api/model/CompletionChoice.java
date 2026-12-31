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
public final class CompletionChoice extends JsonValue {

    private CompletionChoice(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CompletionChoice of(Object raw) {
        return raw == null ? null : new CompletionChoice(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "index") && Json.has(raw, "text") && raw != null;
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
     * The generated continuation.
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code reasoning}, {@code null} (a list or map: empty) when absent
     */
    public String reasoning() {
        return get("reasoning", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code finish_reason}, {@code null} (a list or map: empty) when absent
     */
    public String finishReason() {
        return get("finish_reason", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code native_finish_reason}, {@code null} (a list or map: empty) when absent
     */
    public String nativeFinishReason() {
        return get("native_finish_reason", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code logprobs}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> logprobs() {
        return getMap("logprobs", Json.map(Json::any));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets {@code text}. The generated continuation. */
        public Builder text(String value) {
            Json.put(json, "text", value);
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

        /** Sets {@code finish_reason}.  */
        public Builder finishReason(String value) {
            Json.put(json, "finish_reason", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code finish_reason}. */
        public Builder finishReasonNull() {
            json.put("finish_reason", JSONObject.NULL);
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

        /** Sets {@code logprobs}.  */
        public Builder logprobs(Map<String, Object> value) {
            Json.put(json, "logprobs", value);
            return this;
        }

        /** Sets {@code logprobs}.  */
        public Builder logprobs(org.json.JSONObject value) {
            Json.put(json, "logprobs", value);
            return this;
        }

        /** Adds one entry to {@code logprobs}.  */
        public Builder addLogprob(String key, Object value) {
            Json.entry(json, "logprobs", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code logprobs}. */
        public Builder logprobsNull() {
            json.put("logprobs", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CompletionChoice build() {

            Json.require(json, "index");

            Json.require(json, "text");

            return of(Json.copy(json));
        }
    }
}
