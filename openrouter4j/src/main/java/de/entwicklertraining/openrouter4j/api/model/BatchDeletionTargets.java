package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * OpenRouter cleanup and, when a provider was assigned, the upstream batch deletion outcome.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchDeletionTargets extends JsonValue {

    private BatchDeletionTargets(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchDeletionTargets of(Object raw) {
        return raw == null ? null : new BatchDeletionTargets(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "openrouter", "deleted") && raw != null;
    }

    /**
     * OpenRouter-held request and result artifacts were purged.
     *
     * @return JSON field {@code openrouter}, {@code null} (a list or map: empty) when absent
     */
    public String openrouter() {
        return get("openrouter", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code upstream}, {@code null} (a list or map: empty) when absent
     */
    public BatchDeletionTargetsUpstream upstream() {
        return get("upstream", BatchDeletionTargetsUpstream::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("openrouter", "deleted");
        }

        /** Sets {@code openrouter}. OpenRouter-held request and result artifacts were purged. */
        public Builder openrouter(String value) {
            Json.put(json, "openrouter", value);
            return this;
        }

        /** Sets {@code upstream}.  */
        public Builder upstream(BatchDeletionTargetsUpstream value) {
            Json.put(json, "upstream", value);
            return this;
        }

        /** Sets {@code upstream}.  */
        public Builder upstream(UnaryOperator<BatchDeletionTargetsUpstream.Builder> spec) {
            Json.put(json, "upstream", spec.apply(BatchDeletionTargetsUpstream.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchDeletionTargets build() {

            Json.require(json, "openrouter");

            return of(Json.copy(json));
        }
    }
}
