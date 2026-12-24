package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /scim/group-mappings/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetScimGroupMappingResponse extends OpenRouterResponse<GetScimGroupMappingRequest> {

    GetScimGroupMappingResponse(JSONObject json, GetScimGroupMappingRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.GetScimGroupMappingResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.GetScimGroupMappingResponse.of(json);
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
