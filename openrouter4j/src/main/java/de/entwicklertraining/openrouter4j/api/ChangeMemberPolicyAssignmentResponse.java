package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PUT /guardrails/policies/assignments/members/{member_id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChangeMemberPolicyAssignmentResponse extends OpenRouterResponse<ChangeMemberPolicyAssignmentRequest> {

    ChangeMemberPolicyAssignmentResponse(JSONObject json, ChangeMemberPolicyAssignmentRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ChangeGuardrailPolicyAssignmentResponse body() {
        return ChangeGuardrailPolicyAssignmentResponse.of(json);
    }

    /**
     * Whether the assignment changed
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public Boolean data() {
        return Json.get(json, "data", Json::bool);
    }
}
