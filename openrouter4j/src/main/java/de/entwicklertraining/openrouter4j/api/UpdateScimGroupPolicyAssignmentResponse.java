package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PATCH /guardrails/policies/assignments/scim-groups/{mapping_id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateScimGroupPolicyAssignmentResponse extends OpenRouterResponse<UpdateScimGroupPolicyAssignmentRequest> {

    UpdateScimGroupPolicyAssignmentResponse(JSONObject json, UpdateScimGroupPolicyAssignmentRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ScimGroupPolicyAssignmentResponse body() {
        return ScimGroupPolicyAssignmentResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ScimGroupPolicyAssignment data() {
        return Json.get(json, "data", ScimGroupPolicyAssignment::of);
    }
}
