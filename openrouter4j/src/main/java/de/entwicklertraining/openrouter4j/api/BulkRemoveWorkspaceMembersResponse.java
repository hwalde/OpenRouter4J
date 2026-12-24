package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /workspaces/{id}/members/remove}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BulkRemoveWorkspaceMembersResponse extends OpenRouterResponse<BulkRemoveWorkspaceMembersRequest> {

    BulkRemoveWorkspaceMembersResponse(JSONObject json, BulkRemoveWorkspaceMembersRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.BulkRemoveWorkspaceMembersResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.BulkRemoveWorkspaceMembersResponse.of(json);
    }

    /**
     * Number of members removed
     *
     * @return JSON field {@code removed_count}, {@code null} (a list or map: empty) when absent
     */
    public Long removedCount() {
        return Json.get(json, "removed_count", Json::integer);
    }
}
