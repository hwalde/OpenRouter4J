package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /guardrails/policies/model-availability/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetModelAvailabilityPolicyResponse extends OpenRouterResponse<GetModelAvailabilityPolicyRequest> {

    GetModelAvailabilityPolicyResponse(JSONObject json, GetModelAvailabilityPolicyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ModelAvailabilityGuardrailPolicyDetailResponse body() {
        return ModelAvailabilityGuardrailPolicyDetailResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ModelAvailabilityGuardrailPolicyDetail data() {
        return Json.get(json, "data", ModelAvailabilityGuardrailPolicyDetail::of);
    }
}
