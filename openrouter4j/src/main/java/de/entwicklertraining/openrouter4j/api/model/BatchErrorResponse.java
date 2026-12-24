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
public final class BatchErrorResponse extends JsonValue {

    private BatchErrorResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchErrorResponse of(Object raw) {
        return raw == null ? null : new BatchErrorResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "error") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public BatchErrorResponseError error() {
        return get("error", BatchErrorResponseError::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code error}.  */
        public Builder error(BatchErrorResponseError value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(UnaryOperator<BatchErrorResponseError.Builder> spec) {
            Json.put(json, "error", spec.apply(BatchErrorResponseError.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchErrorResponse build() {

            Json.require(json, "error");

            return of(Json.copy(json));
        }
    }
}
