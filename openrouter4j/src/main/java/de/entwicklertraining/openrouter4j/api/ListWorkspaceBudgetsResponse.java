package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /workspaces/{workspace_ref}/budgets}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListWorkspaceBudgetsResponse extends OpenRouterResponse<ListWorkspaceBudgetsRequest> {

    ListWorkspaceBudgetsResponse(JSONObject json, ListWorkspaceBudgetsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListWorkspaceBudgetsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListWorkspaceBudgetsResponse.of(json);
    }

    /**
     * List of budgets configured for the workspace
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<WorkspaceBudget> data() {
        return Json.getList(json, "data", Json.list(WorkspaceBudget::of));
    }

    /**
     * Whether BYOK (bring-your-own-key) spend is included when enforcing the workspace's budgets. This is a workspace-wide setting that applies to all budget intervals (daily, weekly, monthly, and lifetime).
     *
     * @return JSON field {@code include_byok_in_budgets}, {@code null} (a list or map: empty) when absent
     */
    public Boolean includeByokInBudgets() {
        return Json.get(json, "include_byok_in_budgets", Json::bool);
    }
}
