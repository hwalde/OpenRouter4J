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
public final class BatchResult extends JsonValue {

    private BatchResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResult of(Object raw) {
        return raw == null ? null : new BatchResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "custom_id") && Json.has(raw, "error") && Json.has(raw, "id") && Json.has(raw, "response") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code custom_id}, {@code null} (a list or map: empty) when absent
     */
    public String customId() {
        return get("custom_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultError error() {
        return get("error", BatchResultError::of);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code response}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponse response() {
        return get("response", BatchResultResponse::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code custom_id}.  */
        public Builder customId(String value) {
            Json.put(json, "custom_id", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(BatchResultError value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(UnaryOperator<BatchResultError.Builder> spec) {
            Json.put(json, "error", spec.apply(BatchResultError.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code error}. */
        public Builder errorNull() {
            json.put("error", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code response}.  */
        public Builder response(BatchResultResponse value) {
            Json.put(json, "response", value);
            return this;
        }

        /** Sets {@code response}.  */
        public Builder response(UnaryOperator<BatchResultResponse.Builder> spec) {
            Json.put(json, "response", spec.apply(BatchResultResponse.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code response}. */
        public Builder responseNull() {
            json.put("response", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResult build() {

            Json.require(json, "custom_id");

            Json.require(json, "error");

            Json.require(json, "id");

            Json.require(json, "response");

            return of(Json.copy(json));
        }
    }
}
