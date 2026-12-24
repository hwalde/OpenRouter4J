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
public final class BatchPaymentRequiredResponseRequestCounts extends JsonValue {

    private BatchPaymentRequiredResponseRequestCounts(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchPaymentRequiredResponseRequestCounts of(Object raw) {
        return raw == null ? null : new BatchPaymentRequiredResponseRequestCounts(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "completed") && Json.has(raw, "failed") && Json.has(raw, "total") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code completed}, {@code null} (a list or map: empty) when absent
     */
    public Long completed() {
        return get("completed", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code failed}, {@code null} (a list or map: empty) when absent
     */
    public Long failed() {
        return get("failed", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code total}, {@code null} (a list or map: empty) when absent
     */
    public Long total() {
        return get("total", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code completed}.  */
        public Builder completed(Long value) {
            Json.put(json, "completed", value);
            return this;
        }

        /** Sets {@code completed}.  */
        public Builder completed(long value) {
            Json.put(json, "completed", value);
            return this;
        }

        /** Sets {@code failed}.  */
        public Builder failed(Long value) {
            Json.put(json, "failed", value);
            return this;
        }

        /** Sets {@code failed}.  */
        public Builder failed(long value) {
            Json.put(json, "failed", value);
            return this;
        }

        /** Sets {@code total}.  */
        public Builder total(Long value) {
            Json.put(json, "total", value);
            return this;
        }

        /** Sets {@code total}.  */
        public Builder total(long value) {
            Json.put(json, "total", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchPaymentRequiredResponseRequestCounts build() {

            Json.require(json, "completed");

            Json.require(json, "failed");

            Json.require(json, "total");

            return of(Json.copy(json));
        }
    }
}
