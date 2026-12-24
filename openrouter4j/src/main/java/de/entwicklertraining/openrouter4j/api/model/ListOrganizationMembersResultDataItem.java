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
public final class ListOrganizationMembersResultDataItem extends JsonValue {

    private ListOrganizationMembersResultDataItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListOrganizationMembersResultDataItem of(Object raw) {
        return raw == null ? null : new ListOrganizationMembersResultDataItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "email") && Json.has(raw, "external_id") && Json.has(raw, "first_name") && Json.has(raw, "id") && Json.has(raw, "last_name") && Json.has(raw, "role") && raw != null;
    }

    /**
     * Email address of the member
     *
     * @return JSON field {@code email}, {@code null} (a list or map: empty) when absent
     */
    public String email() {
        return get("email", Json::string);
    }

    /**
     * The member's user ID at your identity provider. When OpenRouter has set your organization's SSO connection to copy a SCIM attribute (for Entra, the object ID), it is that value, recorded when your SCIM directory provisions the member. Otherwise it is the user ID your identity provider sends when the member signs in through that connection (for Okta, `id` = `user.id`; for other identity providers, contact support), recorded after that sign-in. Set for members your organization's SCIM directory provisioned, once OpenRouter syncs them. Null before then, or when this organization's directory did not provision the member. Members can keep their last synced value after the directory is removed.
     *
     * @return JSON field {@code external_id}, {@code null} (a list or map: empty) when absent
     */
    public String externalId() {
        return get("external_id", Json::string);
    }

    /**
     * First name of the member
     *
     * @return JSON field {@code first_name}, {@code null} (a list or map: empty) when absent
     */
    public String firstName() {
        return get("first_name", Json::string);
    }

    /**
     * User ID of the organization member
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Last name of the member
     *
     * @return JSON field {@code last_name}, {@code null} (a list or map: empty) when absent
     */
    public String lastName() {
        return get("last_name", Json::string);
    }

    /**
     * Role of the member in the organization. `org:viewer` is coming soon and not yet available. Once launched, it has read-only organization access: it can view organization settings, billing and workspaces but not change them. Workspace roles can still grant write access in specific workspaces.
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code email}. Email address of the member */
        public Builder email(String value) {
            Json.put(json, "email", value);
            return this;
        }

        /** Sets {@code external_id}. The member's user ID at your identity provider. When OpenRouter has set your organization's SSO connection to copy a SCIM attribute (for Entra, the object ID), it is that value, recorded when your SCIM directory provisions the member. Otherwise it is the user ID your identity provider sends when the member signs in through that connection (for Okta, `id` = `user.id`; for other identity providers, contact support), recorded after that sign-in. Set for members your organization's SCIM directory provisioned, once OpenRouter syncs them. Null before then, or when this organization's directory did not provision the member. Members can keep their last synced value after the directory is removed. */
        public Builder externalId(String value) {
            Json.put(json, "external_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code external_id}. */
        public Builder externalIdNull() {
            json.put("external_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code first_name}. First name of the member */
        public Builder firstName(String value) {
            Json.put(json, "first_name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code first_name}. */
        public Builder firstNameNull() {
            json.put("first_name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. User ID of the organization member */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code last_name}. Last name of the member */
        public Builder lastName(String value) {
            Json.put(json, "last_name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code last_name}. */
        public Builder lastNameNull() {
            json.put("last_name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code role}. Role of the member in the organization. `org:viewer` is coming soon and not yet available. Once launched, it has read-only organization access: it can view organization settings, billing and workspaces but not change them. Workspace roles can still grant write access in specific workspaces. */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListOrganizationMembersResultDataItem build() {

            Json.require(json, "email");

            Json.require(json, "external_id");

            Json.require(json, "first_name");

            Json.require(json, "id");

            Json.require(json, "last_name");

            Json.require(json, "role");

            return of(Json.copy(json));
        }
    }
}
