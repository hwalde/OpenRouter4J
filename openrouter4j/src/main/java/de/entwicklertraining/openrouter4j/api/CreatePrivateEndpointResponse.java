package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /private-endpoints}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreatePrivateEndpointResponse extends OpenRouterResponse<CreatePrivateEndpointRequest> {

    CreatePrivateEndpointResponse(JSONObject json, CreatePrivateEndpointRequest request) {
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
