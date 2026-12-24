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
public final class ScimOrganizationRoleMapping extends JsonValue {

    private ScimOrganizationRoleMapping(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ScimOrganizationRoleMapping of(Object raw) {
        return raw == null ? null : new ScimOrganizationRoleMapping(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "created_at") && Json.has(raw, "id") && Json.has(raw, "precedence") && Json.has(raw, "role") && Json.has(raw, "scim_group_display_name") && Json.has(raw, "scim_group_id") && Json.has(raw, "updated_at") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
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
     * Resolution order when a user is in several mapped groups; lower wins.
     *
     * @return JSON field {@code precedence}, {@code null} (a list or map: empty) when absent
     */
    public Long precedence() {
        return get("precedence", Json::integer);
    }

    /**
     * Organization role granted to members of the mapped SCIM group. `viewer` grants read-only organization access and is available only to organizations with viewer roles enabled; other organizations receive a 400 error.
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code scim_group_display_name}, {@code null} (a list or map: empty) when absent
     */
    public String scimGroupDisplayName() {
        return get("scim_group_display_name", Json::string);
    }

    /**
     * ID of the SCIM group (from `GET /scim/groups`). `null` when the identity provider group has not been synced yet.
     *
     * @return JSON field {@code scim_group_id}, {@code null} (a list or map: empty) when absent
     */
    public String scimGroupId() {
        return get("scim_group_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code created_at}.  */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code precedence}. Resolution order when a user is in several mapped groups; lower wins. */
        public Builder precedence(Long value) {
            Json.put(json, "precedence", value);
            return this;
        }

        /** Sets {@code precedence}. Resolution order when a user is in several mapped groups; lower wins. */
        public Builder precedence(long value) {
            Json.put(json, "precedence", value);
            return this;
        }

        /** Sets {@code role}. Organization role granted to members of the mapped SCIM group. `viewer` grants read-only organization access and is available only to organizations with viewer roles enabled; other organizations receive a 400 error. */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code scim_group_display_name}.  */
        public Builder scimGroupDisplayName(String value) {
            Json.put(json, "scim_group_display_name", value);
            return this;
        }

        /** Sets {@code scim_group_id}. ID of the SCIM group (from `GET /scim/groups`). `null` when the identity provider group has not been synced yet. */
        public Builder scimGroupId(String value) {
            Json.put(json, "scim_group_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code scim_group_id}. */
        public Builder scimGroupIdNull() {
            json.put("scim_group_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code updated_at}.  */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ScimOrganizationRoleMapping build() {

            Json.require(json, "created_at");

            Json.require(json, "id");

            Json.require(json, "precedence");

            Json.require(json, "role");

            Json.require(json, "scim_group_display_name");

            Json.require(json, "scim_group_id");

            Json.require(json, "updated_at");

            return of(Json.copy(json));
        }
    }
}
