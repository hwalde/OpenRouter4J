package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /private-endpoints/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetPrivateEndpointResponse extends OpenRouterResponse<GetPrivateEndpointRequest> {

    GetPrivateEndpointResponse(JSONObject json, GetPrivateEndpointRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public PrivateEndpointResponse body() {
        return PrivateEndpointResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpoint data() {
        return Json.get(json, "data", PrivateEndpoint::of);
    }
}
