package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /guardrails/policies/capacity/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetCapacityPolicyResponse extends OpenRouterResponse<GetCapacityPolicyRequest> {

    GetCapacityPolicyResponse(JSONObject json, GetCapacityPolicyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public CapacityGuardrailPolicyDetailResponse body() {
        return CapacityGuardrailPolicyDetailResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public CapacityGuardrailPolicyDetail data() {
        return Json.get(json, "data", CapacityGuardrailPolicyDetail::of);
    }
}
