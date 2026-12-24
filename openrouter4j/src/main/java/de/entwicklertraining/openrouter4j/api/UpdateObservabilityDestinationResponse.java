package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PATCH /observability/destinations/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateObservabilityDestinationResponse extends OpenRouterResponse<UpdateObservabilityDestinationRequest> {

    UpdateObservabilityDestinationResponse(JSONObject json, UpdateObservabilityDestinationRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.UpdateObservabilityDestinationResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.UpdateObservabilityDestinationResponse.of(json);
    }

    /**
     * The updated observability destination.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ObservabilityDestination data() {
        return Json.get(json, "data", ObservabilityDestination::of);
    }
}
