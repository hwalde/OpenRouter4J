package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /guardrails/policies/model-availability/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteModelAvailabilityPolicyResponse extends OpenRouterResponse<DeleteModelAvailabilityPolicyRequest> {

    DeleteModelAvailabilityPolicyResponse(JSONObject json, DeleteModelAvailabilityPolicyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public DeleteGuardrailPolicyResponse body() {
        return DeleteGuardrailPolicyResponse.of(json);
    }

    /**
     * Whether the policy was deleted
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public Boolean data() {
        return Json.get(json, "data", Json::bool);
    }
}
