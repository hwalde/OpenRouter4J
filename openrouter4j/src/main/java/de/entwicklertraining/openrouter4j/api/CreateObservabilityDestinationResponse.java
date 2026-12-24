package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /observability/destinations}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateObservabilityDestinationResponse extends OpenRouterResponse<CreateObservabilityDestinationRequest> {

    CreateObservabilityDestinationResponse(JSONObject json, CreateObservabilityDestinationRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.CreateObservabilityDestinationResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.CreateObservabilityDestinationResponse.of(json);
    }

    /**
     * The newly created observability destination.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ObservabilityDestination data() {
        return Json.get(json, "data", ObservabilityDestination::of);
    }
}
