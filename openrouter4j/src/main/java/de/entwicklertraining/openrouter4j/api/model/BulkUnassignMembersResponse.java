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
public final class BulkUnassignMembersResponse extends JsonValue {

    private BulkUnassignMembersResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BulkUnassignMembersResponse of(Object raw) {
        return raw == null ? null : new BulkUnassignMembersResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "unassigned_count") && raw != null;
    }

    /**
     * Number of members successfully unassigned
     *
     * @return JSON field {@code unassigned_count}, {@code null} (a list or map: empty) when absent
     */
    public Long unassignedCount() {
        return get("unassigned_count", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code unassigned_count}. Number of members successfully unassigned */
        public Builder unassignedCount(Long value) {
            Json.put(json, "unassigned_count", value);
            return this;
        }

        /** Sets {@code unassigned_count}. Number of members successfully unassigned */
        public Builder unassignedCount(long value) {
            Json.put(json, "unassigned_count", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BulkUnassignMembersResponse build() {

            Json.require(json, "unassigned_count");

            return of(Json.copy(json));
        }
    }
}
