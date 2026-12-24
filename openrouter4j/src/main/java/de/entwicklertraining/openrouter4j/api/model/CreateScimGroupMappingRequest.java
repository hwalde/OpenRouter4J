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
public final class CreateScimGroupMappingRequest extends JsonValue {

    private CreateScimGroupMappingRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateScimGroupMappingRequest of(Object raw) {
        return raw == null ? null : new CreateScimGroupMappingRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "role") && Json.has(raw, "scim_group_id") && Json.has(raw, "workspace_id") && raw != null;
    }

    /**
     * Workspace role granted to members of the SCIM group. `viewer` is read-only for the whole workspace and `restricted_viewer` is read-only for the member’s own activity; both are available only to organizations with viewer roles enabled, and other organizations receive a 403 error.
     *
     * @return JSON field {@code role}, {@code null} (a list or map: empty) when absent
     */
    public String role() {
        return get("role", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code scim_group_id}, {@code null} (a list or map: empty) when absent
     */
    public String scimGroupId() {
        return get("scim_group_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code workspace_id}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspace_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code role}. Workspace role granted to members of the SCIM group. `viewer` is read-only for the whole workspace and `restricted_viewer` is read-only for the member’s own activity; both are available only to organizations with viewer roles enabled, and other organizations receive a 403 error. */
        public Builder role(String value) {
            Json.put(json, "role", value);
            return this;
        }

        /** Sets {@code scim_group_id}.  */
        public Builder scimGroupId(String value) {
            Json.put(json, "scim_group_id", value);
            return this;
        }

        /** Sets {@code workspace_id}.  */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateScimGroupMappingRequest build() {

            Json.require(json, "role");

            Json.require(json, "scim_group_id");

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}
