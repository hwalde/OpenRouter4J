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
public final class BulkUnassignMembersRequest extends JsonValue {

    private BulkUnassignMembersRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BulkUnassignMembersRequest of(Object raw) {
        return raw == null ? null : new BulkUnassignMembersRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "member_user_ids") && raw != null;
    }

    /**
     * Array of member user IDs to unassign from the guardrail
     *
     * @return JSON field {@code member_user_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> memberUserIds() {
        return getList("member_user_ids", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code member_user_ids}. Array of member user IDs to unassign from the guardrail */
        public Builder memberUserIds(List<String> value) {
            Json.put(json, "member_user_ids", value);
            return this;
        }

        /** Sets {@code member_user_ids}. Array of member user IDs to unassign from the guardrail */
        public Builder memberUserIds(String... values) {
            Json.put(json, "member_user_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code member_user_ids}. Array of member user IDs to unassign from the guardrail */
        public Builder addMemberUserId(String value) {
            Json.add(json, "member_user_ids", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BulkUnassignMembersRequest build() {

            Json.require(json, "member_user_ids");

            return of(Json.copy(json));
        }
    }
}
