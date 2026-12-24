package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /private-endpoints}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListPrivateEndpointsResponse extends OpenRouterResponse<ListPrivateEndpointsRequest> {

    ListPrivateEndpointsResponse(JSONObject json, ListPrivateEndpointsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListPrivateEndpointsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListPrivateEndpointsResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<PrivateEndpointListItem> data() {
        return Json.getList(json, "data", Json.list(PrivateEndpointListItem::of));
    }
}
