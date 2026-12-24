package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /rerank/models}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListRerankModelsResponse extends OpenRouterResponse<ListRerankModelsRequest> {

    ListRerankModelsResponse(JSONObject json, ListRerankModelsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public RerankModelsListResponse body() {
        return RerankModelsListResponse.of(json);
    }

    /**
     * List of available rerank models
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<RerankModel> data() {
        return Json.getList(json, "data", Json.list(RerankModel::of));
    }

    /**
     *
     *
     * @return JSON field {@code links}, {@code null} (a list or map: empty) when absent
     */
    public ModelsListResponseLinks links() {
        return Json.get(json, "links", ModelsListResponseLinks::of);
    }

    /**
     * Total number of models matching the query
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
