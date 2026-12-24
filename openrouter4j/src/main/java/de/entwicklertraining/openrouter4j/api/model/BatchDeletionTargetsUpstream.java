package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The upstream batch deletion outcome; omitted when no provider was assigned.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchDeletionTargetsUpstream extends JsonValue {

    private BatchDeletionTargetsUpstream(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchDeletionTargetsUpstream of(Object raw) {
        return raw == null ? null : new BatchDeletionTargetsUpstream(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "provider") && Json.has(raw, "status") && raw != null;
    }

    /**
     * The provider name stored on the batch.
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public String provider() {
        return get("provider", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public BatchDeletionOutcome status() {
        return get("status", BatchDeletionOutcome::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code provider}. The provider name stored on the batch. */
        public Builder provider(String value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(BatchDeletionOutcome value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", BatchDeletionOutcome.of(value));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchDeletionTargetsUpstream build() {

            Json.require(json, "provider");

            Json.require(json, "status");

            return of(Json.copy(json));
        }
    }
}
