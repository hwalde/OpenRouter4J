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
public final class BatchResultResponse extends JsonValue {

    private BatchResultResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponse of(Object raw) {
        return raw == null ? null : new BatchResultResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "body") && Json.has(raw, "request_id") && Json.has(raw, "status_code") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code body}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBody body() {
        return get("body", BatchResultResponseBody::of);
    }

    /**
     *
     *
     * @return JSON field {@code request_id}, {@code null} (a list or map: empty) when absent
     */
    public String requestId() {
        return get("request_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status_code}, {@code null} (a list or map: empty) when absent
     */
    public Long statusCode() {
        return get("status_code", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code body}.  */
        public Builder body(BatchResultResponseBody value) {
            Json.put(json, "body", value);
            return this;
        }

        /** Sets {@code body}.  */
        public Builder body(BatchResultResponseBodyChatCompletion value) {
            Json.put(json, "body", BatchResultResponseBody.of(value));
            return this;
        }

        /** Sets {@code body}.  */
        public Builder body(OpenResponsesResult value) {
            Json.put(json, "body", BatchResultResponseBody.of(value));
            return this;
        }

        /** Sets {@code body}.  */
        public Builder body(BatchResultResponseBodyMessage value) {
            Json.put(json, "body", BatchResultResponseBody.of(value));
            return this;
        }

        /** Sets {@code body}.  */
        public Builder body(BatchResultResponseBodyList value) {
            Json.put(json, "body", BatchResultResponseBody.of(value));
            return this;
        }

        /** Sets {@code body}.  */
        public Builder body(BatchResultResponseBodyAudioSpeech value) {
            Json.put(json, "body", BatchResultResponseBody.of(value));
            return this;
        }

        /** Sets {@code body}.  */
        public Builder body(STTResponse value) {
            Json.put(json, "body", BatchResultResponseBody.of(value));
            return this;
        }

        /** Sets {@code body}.  */
        public Builder body(BatchImageGenerationResponse value) {
            Json.put(json, "body", BatchResultResponseBody.of(value));
            return this;
        }

        /** Sets {@code request_id}.  */
        public Builder requestId(String value) {
            Json.put(json, "request_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code request_id}. */
        public Builder requestIdNull() {
            json.put("request_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code status_code}.  */
        public Builder statusCode(Long value) {
            Json.put(json, "status_code", value);
            return this;
        }

        /** Sets {@code status_code}.  */
        public Builder statusCode(long value) {
            Json.put(json, "status_code", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponse build() {

            Json.require(json, "body");

            Json.require(json, "request_id");

            Json.require(json, "status_code");

            return of(Json.copy(json));
        }
    }
}
