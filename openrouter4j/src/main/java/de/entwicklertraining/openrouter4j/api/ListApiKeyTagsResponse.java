package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /api-key-tags}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListApiKeyTagsResponse extends OpenRouterResponse<ListApiKeyTagsRequest> {

    ListApiKeyTagsResponse(JSONObject json, ListApiKeyTagsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListApiKeyTagsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListApiKeyTagsResponse.of(json);
    }

    /**
     * Defined tag keys, sorted by key
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ApiKeyTag> data() {
        return Json.getList(json, "data", Json.list(ApiKeyTag::of));
    }
}
