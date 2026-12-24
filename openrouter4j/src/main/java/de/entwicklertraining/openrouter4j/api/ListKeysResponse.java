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
public final class ListKeysResponse extends OpenRouterResponse<ListKeysRequest> {

    ListKeysResponse(JSONObject json, ListKeysRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ListKeysResult body() {
        return ListKeysResult.of(json);
    }

    /**
     * List of API keys
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ListKeysResultDataItem> data() {
        return Json.getList(json, "data", Json.list(ListKeysResultDataItem::of));
    }
}
