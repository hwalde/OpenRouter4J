package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /private-endpoints/{id}/validate}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ValidatePrivateEndpointResponse extends OpenRouterResponse<ValidatePrivateEndpointRequest> {

    ValidatePrivateEndpointResponse(JSONObject json, ValidatePrivateEndpointRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public PrivateEndpointValidationResponse body() {
        return PrivateEndpointValidationResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointValidation data() {
        return Json.get(json, "data", PrivateEndpointValidation::of);
    }
}
