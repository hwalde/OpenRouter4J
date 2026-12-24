package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /scim/group-mappings/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteScimGroupMappingResponse extends OpenRouterResponse<DeleteScimGroupMappingRequest> {

    DeleteScimGroupMappingResponse(JSONObject json, DeleteScimGroupMappingRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.DeleteScimGroupMappingResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.DeleteScimGroupMappingResponse.of(json);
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
