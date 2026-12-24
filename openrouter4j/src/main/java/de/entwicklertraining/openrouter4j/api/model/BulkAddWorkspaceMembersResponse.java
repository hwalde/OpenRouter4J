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
public final class BulkAddWorkspaceMembersResponse extends JsonValue {

    private BulkAddWorkspaceMembersResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BulkAddWorkspaceMembersResponse of(Object raw) {
        return raw == null ? null : new BulkAddWorkspaceMembersResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Number of workspace memberships created
     *
     * @return JSON field {@code added_count}, or {@code null} when absent
     */
    public Long addedCount() {
        return get("added_count", Json::integer);
    }

    /**
     * List of added workspace memberships
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<WorkspaceMember> data() {
        return get("data", Json.list(WorkspaceMember::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code added_count}. Number of workspace memberships created */
        public Builder addedCount(Long value) {
            Json.put(json, "added_count", value);
            return this;
        }

        /** Sets {@code added_count}. Number of workspace memberships created */
        public Builder addedCount(long value) {
            Json.put(json, "added_count", value);
            return this;
        }

        /** Sets {@code data}. List of added workspace memberships */
        public Builder data(List<WorkspaceMember> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. List of added workspace memberships */
        public Builder data(WorkspaceMember... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BulkAddWorkspaceMembersResponse build() {

            Json.require(json, "added_count");

            Json.require(json, "data");

            return of(json);
        }
    }
}
