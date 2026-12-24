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
public final class BulkRemoveWorkspaceMembersRequest extends JsonValue {

    private BulkRemoveWorkspaceMembersRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BulkRemoveWorkspaceMembersRequest of(Object raw) {
        return raw == null ? null : new BulkRemoveWorkspaceMembersRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "user_ids") && raw != null;
    }

    /**
     * List of user IDs to remove from the workspace
     *
     * @return JSON field {@code user_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> userIds() {
        return getList("user_ids", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code user_ids}. List of user IDs to remove from the workspace */
        public Builder userIds(List<String> value) {
            Json.put(json, "user_ids", value);
            return this;
        }

        /** Sets {@code user_ids}. List of user IDs to remove from the workspace */
        public Builder userIds(String... values) {
            Json.put(json, "user_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code user_ids}. List of user IDs to remove from the workspace */
        public Builder addUserId(String value) {
            Json.add(json, "user_ids", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BulkRemoveWorkspaceMembersRequest build() {

            Json.require(json, "user_ids");

            return of(Json.copy(json));
        }
    }
}
