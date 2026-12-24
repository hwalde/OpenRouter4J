package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /scim/organization-role-mappings/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteScimOrganizationRoleMappingResponse extends OpenRouterResponse<DeleteScimOrganizationRoleMappingRequest> {

    DeleteScimOrganizationRoleMappingResponse(JSONObject json, DeleteScimOrganizationRoleMappingRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.DeleteScimOrganizationRoleMappingResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.DeleteScimOrganizationRoleMappingResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code deleted}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deleted() {
        return Json.get(json, "deleted", Json::bool);
    }
}
