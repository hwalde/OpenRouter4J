package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /scim/organization-role-mappings}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateScimOrganizationRoleMappingResponse extends OpenRouterResponse<CreateScimOrganizationRoleMappingRequest> {

    CreateScimOrganizationRoleMappingResponse(JSONObject json, CreateScimOrganizationRoleMappingRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.CreateScimOrganizationRoleMappingResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.CreateScimOrganizationRoleMappingResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ScimOrganizationRoleMapping data() {
        return Json.get(json, "data", ScimOrganizationRoleMapping::of);
    }
}
