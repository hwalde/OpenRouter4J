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
public final class ListScimOrganizationRoleMappingsResponse extends JsonValue {

    private ListScimOrganizationRoleMappingsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ListScimOrganizationRoleMappingsResponse of(Object raw) {
        return raw == null ? null : new ListScimOrganizationRoleMappingsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "role_mapping_enabled") && Json.has(raw, "total_count") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ScimOrganizationRoleMapping> data() {
        return getList("data", Json.list(ScimOrganizationRoleMapping::of));
    }

    /**
     * Whether organization role mapping is enabled for the SCIM directory. Enable it in the dashboard before creating or deleting mappings.
     *
     * @return JSON field {@code role_mapping_enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean roleMappingEnabled() {
        return get("role_mapping_enabled", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return get("total_count", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(List<ScimOrganizationRoleMapping> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}.  */
        public Builder data(ScimOrganizationRoleMapping... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(ScimOrganizationRoleMapping value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}.  */
        public Builder addData(UnaryOperator<ScimOrganizationRoleMapping.Builder> spec) {
            Json.add(json, "data", spec.apply(ScimOrganizationRoleMapping.builder()).build());
            return this;
        }

        /** Sets {@code role_mapping_enabled}. Whether organization role mapping is enabled for the SCIM directory. Enable it in the dashboard before creating or deleting mappings. */
        public Builder roleMappingEnabled(Boolean value) {
            Json.put(json, "role_mapping_enabled", value);
            return this;
        }

        /** Sets {@code role_mapping_enabled}. Whether organization role mapping is enabled for the SCIM directory. Enable it in the dashboard before creating or deleting mappings. */
        public Builder roleMappingEnabled(boolean value) {
            Json.put(json, "role_mapping_enabled", value);
            return this;
        }

        /** Sets {@code total_count}.  */
        public Builder totalCount(Long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets {@code total_count}.  */
        public Builder totalCount(long value) {
            Json.put(json, "total_count", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ListScimOrganizationRoleMappingsResponse build() {

            Json.require(json, "data");

            Json.require(json, "role_mapping_enabled");

            Json.require(json, "total_count");

            return of(Json.copy(json));
        }
    }
}
