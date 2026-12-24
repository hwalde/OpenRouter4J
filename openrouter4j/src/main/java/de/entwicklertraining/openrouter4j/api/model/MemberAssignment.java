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
public final class MemberAssignment extends JsonValue {

    private MemberAssignment(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MemberAssignment of(Object raw) {
        return raw == null ? null : new MemberAssignment(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "assigned_by") && Json.has(raw, "created_at") && Json.has(raw, "guardrail_id") && Json.has(raw, "id") && Json.has(raw, "organization_id") && Json.has(raw, "user_id") && raw != null;
    }

    /**
     * User ID of who made the assignment
     *
     * @return JSON field {@code assigned_by}, {@code null} (a list or map: empty) when absent
     */
    public String assignedBy() {
        return get("assigned_by", Json::string);
    }

    /**
     * ISO 8601 timestamp of when the assignment was created
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * ID of the guardrail
     *
     * @return JSON field {@code guardrail_id}, {@code null} (a list or map: empty) when absent
     */
    public String guardrailId() {
        return get("guardrail_id", Json::string);
    }

    /**
     * Unique identifier for the assignment
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Organization ID
     *
     * @return JSON field {@code organization_id}, {@code null} (a list or map: empty) when absent
     */
    public String organizationId() {
        return get("organization_id", Json::string);
    }

    /**
     * Clerk user ID of the assigned member
     *
     * @return JSON field {@code user_id}, {@code null} (a list or map: empty) when absent
     */
    public String userId() {
        return get("user_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code assigned_by}. User ID of who made the assignment */
        public Builder assignedBy(String value) {
            Json.put(json, "assigned_by", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code assigned_by}. */
        public Builder assignedByNull() {
            json.put("assigned_by", JSONObject.NULL);
            return this;
        }

        /** Sets {@code created_at}. ISO 8601 timestamp of when the assignment was created */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code guardrail_id}. ID of the guardrail */
        public Builder guardrailId(String value) {
            Json.put(json, "guardrail_id", value);
            return this;
        }

        /** Sets {@code id}. Unique identifier for the assignment */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code organization_id}. Organization ID */
        public Builder organizationId(String value) {
            Json.put(json, "organization_id", value);
            return this;
        }

        /** Sets {@code user_id}. Clerk user ID of the assigned member */
        public Builder userId(String value) {
            Json.put(json, "user_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MemberAssignment build() {

            Json.require(json, "assigned_by");

            Json.require(json, "created_at");

            Json.require(json, "guardrail_id");

            Json.require(json, "id");

            Json.require(json, "organization_id");

            Json.require(json, "user_id");

            return of(Json.copy(json));
        }
    }
}
