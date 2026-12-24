package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /tools}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListToolsResponse extends OpenRouterResponse<ListToolsRequest> {

    ListToolsResponse(JSONObject json, ListToolsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListToolsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListToolsResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ServerTool> data() {
        return Json.getList(json, "data", Json.list(ServerTool::of));
    }

    /**
     *
     *
     * @return JSON field {@code links}, {@code null} (a list or map: empty) when absent
     */
    public ListToolsResponseLinks links() {
        return Json.get(json, "links", ListToolsResponseLinks::of);
    }

    /**
     * Total number of tools
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
