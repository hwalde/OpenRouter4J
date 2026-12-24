package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PATCH /scim/group-mappings/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateScimGroupMappingResponse extends OpenRouterResponse<UpdateScimGroupMappingRequest> {

    UpdateScimGroupMappingResponse(JSONObject json, UpdateScimGroupMappingRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.UpdateScimGroupMappingResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.UpdateScimGroupMappingResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ScimGroupMapping data() {
        return Json.get(json, "data", ScimGroupMapping::of);
    }
}
