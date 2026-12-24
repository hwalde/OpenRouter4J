package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /observability/destinations}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListObservabilityDestinationsResponse extends OpenRouterResponse<ListObservabilityDestinationsRequest> {

    ListObservabilityDestinationsResponse(JSONObject json, ListObservabilityDestinationsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListObservabilityDestinationsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListObservabilityDestinationsResponse.of(json);
    }

    /**
     * List of observability destinations.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ObservabilityDestination> data() {
        return Json.getList(json, "data", Json.list(ObservabilityDestination::of));
    }

    /**
     * Total number of destinations matching the filters.
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
