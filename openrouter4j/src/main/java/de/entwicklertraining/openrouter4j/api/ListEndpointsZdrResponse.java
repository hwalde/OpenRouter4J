package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /endpoints/zdr}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListEndpointsZdrResponse extends OpenRouterResponse<ListEndpointsZdrRequest> {

    ListEndpointsZdrResponse(JSONObject json, ListEndpointsZdrRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ListEndpointsZdrResult body() {
        return ListEndpointsZdrResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<PublicZdrEndpoint> data() {
        return Json.getList(json, "data", Json.list(PublicZdrEndpoint::of));
    }
}
