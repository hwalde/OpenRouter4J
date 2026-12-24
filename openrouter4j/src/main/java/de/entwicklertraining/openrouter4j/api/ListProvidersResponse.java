package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /providers}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListProvidersResponse extends OpenRouterResponse<ListProvidersRequest> {

    ListProvidersResponse(JSONObject json, ListProvidersRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ListProvidersResult body() {
        return ListProvidersResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ListProvidersResultDataItem> data() {
        return Json.getList(json, "data", Json.list(ListProvidersResultDataItem::of));
    }
}
