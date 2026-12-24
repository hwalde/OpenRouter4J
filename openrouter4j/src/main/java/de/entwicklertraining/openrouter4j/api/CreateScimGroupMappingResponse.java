package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /scim/group-mappings}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateScimGroupMappingResponse extends OpenRouterResponse<CreateScimGroupMappingRequest> {

    CreateScimGroupMappingResponse(JSONObject json, CreateScimGroupMappingRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.CreateScimGroupMappingResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.CreateScimGroupMappingResponse.of(json);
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
