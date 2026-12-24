package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /byok}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListBYOKKeysResponse extends OpenRouterResponse<ListBYOKKeysRequest> {

    ListBYOKKeysResponse(JSONObject json, ListBYOKKeysRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListBYOKKeysResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListBYOKKeysResponse.of(json);
    }

    /**
     * List of BYOK credentials.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<BYOKKey> data() {
        return Json.getList(json, "data", Json.list(BYOKKey::of));
    }

    /**
     * Total number of BYOK credentials matching the filters.
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
