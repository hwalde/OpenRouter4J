package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /private-endpoints/{id}/activate}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ActivatePrivateEndpointResponse extends OpenRouterResponse<ActivatePrivateEndpointRequest> {

    ActivatePrivateEndpointResponse(JSONObject json, ActivatePrivateEndpointRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ManagedPrivateEndpointResponse body() {
        return ManagedPrivateEndpointResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ManagedPrivateEndpoint data() {
        return Json.get(json, "data", ManagedPrivateEndpoint::of);
    }
}
