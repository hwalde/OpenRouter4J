package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /guardrails/policies/model-availability}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListModelAvailabilityPoliciesResponse extends OpenRouterResponse<ListModelAvailabilityPoliciesRequest> {

    ListModelAvailabilityPoliciesResponse(JSONObject json, ListModelAvailabilityPoliciesRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ListModelAvailabilityGuardrailPoliciesResponse body() {
        return ListModelAvailabilityGuardrailPoliciesResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ModelAvailabilityGuardrailPolicySummary> data() {
        return Json.getList(json, "data", Json.list(ModelAvailabilityGuardrailPolicySummary::of));
    }

    /**
     * Total number of policies
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
