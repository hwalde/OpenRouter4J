package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /guardrails/{id}/assignments/members}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListGuardrailMemberAssignmentsResponse extends OpenRouterResponse<ListGuardrailMemberAssignmentsRequest> {

    ListGuardrailMemberAssignmentsResponse(JSONObject json, ListGuardrailMemberAssignmentsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListMemberAssignmentsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListMemberAssignmentsResponse.of(json);
    }

    /**
     * List of member assignments
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<MemberAssignment> data() {
        return Json.getList(json, "data", Json.list(MemberAssignment::of));
    }

    /**
     * Total number of member assignments
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
