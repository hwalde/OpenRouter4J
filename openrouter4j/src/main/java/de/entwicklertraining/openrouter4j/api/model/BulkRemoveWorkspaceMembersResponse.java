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
public final class BulkRemoveWorkspaceMembersResponse extends JsonValue {

    private BulkRemoveWorkspaceMembersResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BulkRemoveWorkspaceMembersResponse of(Object raw) {
        return raw == null ? null : new BulkRemoveWorkspaceMembersResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "removed_count") && raw != null;
    }

    /**
     * Number of members removed
     *
     * @return JSON field {@code removed_count}, {@code null} (a list or map: empty) when absent
     */
    public Long removedCount() {
        return get("removed_count", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code removed_count}. Number of members removed */
        public Builder removedCount(Long value) {
            Json.put(json, "removed_count", value);
            return this;
        }

        /** Sets {@code removed_count}. Number of members removed */
        public Builder removedCount(long value) {
            Json.put(json, "removed_count", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BulkRemoveWorkspaceMembersResponse build() {

            Json.require(json, "removed_count");

            return of(Json.copy(json));
        }
    }
}
