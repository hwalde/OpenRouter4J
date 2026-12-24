package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /private-endpoints/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeletePrivateEndpointResponse extends OpenRouterResponse<DeletePrivateEndpointRequest> {

    DeletePrivateEndpointResponse(JSONObject json, DeletePrivateEndpointRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.DeletePrivateEndpointResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.DeletePrivateEndpointResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public DeletePrivateEndpointResponseData data() {
        return Json.get(json, "data", DeletePrivateEndpointResponseData::of);
    }
}
