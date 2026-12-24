package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /guardrails/policies/moderation}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListModerationPoliciesResponse extends OpenRouterResponse<ListModerationPoliciesRequest> {

    ListModerationPoliciesResponse(JSONObject json, ListModerationPoliciesRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ListModerationGuardrailPoliciesResponse body() {
        return ListModerationGuardrailPoliciesResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ModerationGuardrailPolicySummary> data() {
        return Json.getList(json, "data", Json.list(ModerationGuardrailPolicySummary::of));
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
