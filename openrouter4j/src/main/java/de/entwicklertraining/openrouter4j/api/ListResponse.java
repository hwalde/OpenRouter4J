package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /keys}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListResponse extends OpenRouterResponse<ListRequest> {

    ListResponse(JSONObject json, ListRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ListResult body() {
        return ListResult.of(json);
    }

    /**
     * List of API keys
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<ListResultDataItem> data() {
        return Json.get(json, "data", Json.list(ListResultDataItem::of));
    }
}
