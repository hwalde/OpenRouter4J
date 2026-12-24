package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /workspaces/{id}/members}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListWorkspaceMembersResponse extends OpenRouterResponse<ListWorkspaceMembersRequest> {

    ListWorkspaceMembersResponse(JSONObject json, ListWorkspaceMembersRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListWorkspaceMembersResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListWorkspaceMembersResponse.of(json);
    }

    /**
     * List of workspace members
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<WorkspaceMember> data() {
        return Json.getList(json, "data", Json.list(WorkspaceMember::of));
    }

    /**
     * Total number of members in the workspace
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
