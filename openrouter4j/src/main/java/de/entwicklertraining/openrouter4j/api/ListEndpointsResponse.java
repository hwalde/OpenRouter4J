package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /models/{author}/{slug}/endpoints}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListEndpointsResponse extends OpenRouterResponse<ListEndpointsRequest> {

    ListEndpointsResponse(JSONObject json, ListEndpointsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ListEndpointsResult body() {
        return ListEndpointsResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public de.entwicklertraining.openrouter4j.api.model.ListEndpointsResponse data() {
        return Json.get(json, "data", de.entwicklertraining.openrouter4j.api.model.ListEndpointsResponse::of);
    }
}
