package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /workspaces/{workspace_ref}/budgets/{interval}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteWorkspaceBudgetResponse extends OpenRouterResponse<DeleteWorkspaceBudgetRequest> {

    DeleteWorkspaceBudgetResponse(JSONObject json, DeleteWorkspaceBudgetRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.DeleteWorkspaceBudgetResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.DeleteWorkspaceBudgetResponse.of(json);
    }

    /**
     * Confirmation that the budget was deleted (or did not exist)
     *
     * @return JSON field {@code deleted}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deleted() {
        return Json.get(json, "deleted", Json::bool);
    }
}
