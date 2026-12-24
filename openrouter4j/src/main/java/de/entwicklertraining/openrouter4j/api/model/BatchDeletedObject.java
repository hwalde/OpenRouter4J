package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Confirms a terminal batch was removed from the API and its OpenRouter-held artifacts purged. Deletion is not cancellation and does not erase billing or audit records.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchDeletedObject extends JsonValue {

    private BatchDeletedObject(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchDeletedObject of(Object raw) {
        return raw == null ? null : new BatchDeletedObject(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "object", "batch") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code deletion}, {@code null} (a list or map: empty) when absent
     */
    public BatchDeletionTargets deletion() {
        return get("deletion", BatchDeletionTargets::of);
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
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return get("object", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("object", "batch");
        }

        /** Sets {@code deletion}.  */
        public Builder deletion(BatchDeletionTargets value) {
            Json.put(json, "deletion", value);
            return this;
        }

        /** Sets {@code deletion}.  */
        public Builder deletion(UnaryOperator<BatchDeletionTargets.Builder> spec) {
            Json.put(json, "deletion", spec.apply(BatchDeletionTargets.builder()).build());
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code object}.  */
        public Builder object(String value) {
            Json.put(json, "object", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchDeletedObject build() {

            Json.require(json, "deletion");

            Json.require(json, "id");

            Json.require(json, "object");

            return of(Json.copy(json));
        }
    }
}
