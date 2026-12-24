package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /guardrails/{id}/assignments/keys}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListGuardrailKeyAssignmentsResponse extends OpenRouterResponse<ListGuardrailKeyAssignmentsRequest> {

    ListGuardrailKeyAssignmentsResponse(JSONObject json, ListGuardrailKeyAssignmentsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListKeyAssignmentsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListKeyAssignmentsResponse.of(json);
    }

    /**
     * List of key assignments
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<KeyAssignment> data() {
        return Json.getList(json, "data", Json.list(KeyAssignment::of));
    }

    /**
     * Total number of key assignments for this guardrail
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
