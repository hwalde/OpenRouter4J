package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PUT /guardrails/policies/capacity/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateCapacityPolicyResponse extends OpenRouterResponse<UpdateCapacityPolicyRequest> {

    UpdateCapacityPolicyResponse(JSONObject json, UpdateCapacityPolicyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public CapacityGuardrailPolicyResponse body() {
        return CapacityGuardrailPolicyResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public CapacityGuardrailPolicy data() {
        return Json.get(json, "data", CapacityGuardrailPolicy::of);
    }
}
