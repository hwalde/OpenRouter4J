package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /guardrails/policies/budget}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateBudgetPolicyResponse extends OpenRouterResponse<CreateBudgetPolicyRequest> {

    CreateBudgetPolicyResponse(JSONObject json, CreateBudgetPolicyRequest request) {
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
