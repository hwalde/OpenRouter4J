package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PUT /guardrails/policies/budget/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateBudgetPolicyResponse extends OpenRouterResponse<UpdateBudgetPolicyRequest> {

    UpdateBudgetPolicyResponse(JSONObject json, UpdateBudgetPolicyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public BudgetGuardrailPolicyResponse body() {
        return BudgetGuardrailPolicyResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public BudgetGuardrailPolicy data() {
        return Json.get(json, "data", BudgetGuardrailPolicy::of);
    }
}
