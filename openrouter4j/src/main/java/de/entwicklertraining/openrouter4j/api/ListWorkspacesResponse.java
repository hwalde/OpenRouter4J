package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /workspaces}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListWorkspacesResponse extends OpenRouterResponse<ListWorkspacesRequest> {

    ListWorkspacesResponse(JSONObject json, ListWorkspacesRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListWorkspacesResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListWorkspacesResponse.of(json);
    }

    /**
     * List of workspaces
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<Workspace> data() {
        return Json.getList(json, "data", Json.list(Workspace::of));
    }

    /**
     * Total number of workspaces
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
