package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /workspaces/{id}/members/add}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BulkAddWorkspaceMembersResponse extends OpenRouterResponse<BulkAddWorkspaceMembersRequest> {

    BulkAddWorkspaceMembersResponse(JSONObject json, BulkAddWorkspaceMembersRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.BulkAddWorkspaceMembersResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.BulkAddWorkspaceMembersResponse.of(json);
    }

    /**
     * Number of workspace memberships created
     *
     * @return JSON field {@code added_count}, {@code null} (a list or map: empty) when absent
     */
    public Long addedCount() {
        return Json.get(json, "added_count", Json::integer);
    }

    /**
     * List of added workspace memberships
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<WorkspaceMember> data() {
        return Json.getList(json, "data", Json.list(WorkspaceMember::of));
    }
}
