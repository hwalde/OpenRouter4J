package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /guardrails/policies/assignments/members/{member_id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetMemberPolicyAssignmentResponse extends OpenRouterResponse<GetMemberPolicyAssignmentRequest> {

    GetMemberPolicyAssignmentResponse(JSONObject json, GetMemberPolicyAssignmentRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public GuardrailPolicyAssignmentResponse body() {
        return GuardrailPolicyAssignmentResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public GuardrailPolicyAssignmentState data() {
        return Json.get(json, "data", GuardrailPolicyAssignmentState::of);
    }
}
