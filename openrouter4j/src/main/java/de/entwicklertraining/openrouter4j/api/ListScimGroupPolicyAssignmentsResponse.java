package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /guardrails/policies/assignments/scim-groups}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListScimGroupPolicyAssignmentsResponse extends OpenRouterResponse<ListScimGroupPolicyAssignmentsRequest> {

    ListScimGroupPolicyAssignmentsResponse(JSONObject json, ListScimGroupPolicyAssignmentsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListScimGroupPolicyAssignmentsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListScimGroupPolicyAssignmentsResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ScimGroupPolicyAssignment> data() {
        return Json.getList(json, "data", Json.list(ScimGroupPolicyAssignment::of));
    }
}
