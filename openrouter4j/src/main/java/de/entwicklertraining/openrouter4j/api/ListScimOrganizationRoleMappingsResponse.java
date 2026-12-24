package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /scim/organization-role-mappings}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListScimOrganizationRoleMappingsResponse extends OpenRouterResponse<ListScimOrganizationRoleMappingsRequest> {

    ListScimOrganizationRoleMappingsResponse(JSONObject json, ListScimOrganizationRoleMappingsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListScimOrganizationRoleMappingsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListScimOrganizationRoleMappingsResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ScimOrganizationRoleMapping> data() {
        return Json.getList(json, "data", Json.list(ScimOrganizationRoleMapping::of));
    }

    /**
     * Whether organization role mapping is enabled for the SCIM directory. Enable it in the dashboard before creating or deleting mappings.
     *
     * @return JSON field {@code role_mapping_enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean roleMappingEnabled() {
        return Json.get(json, "role_mapping_enabled", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
