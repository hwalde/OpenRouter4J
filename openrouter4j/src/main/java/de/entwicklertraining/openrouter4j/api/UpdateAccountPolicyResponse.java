package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PUT /guardrails/policies/account/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateAccountPolicyResponse extends OpenRouterResponse<UpdateAccountPolicyRequest> {

    UpdateAccountPolicyResponse(JSONObject json, UpdateAccountPolicyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public AccountGuardrailPolicyResponse body() {
        return AccountGuardrailPolicyResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public AccountGuardrailPolicy data() {
        return Json.get(json, "data", AccountGuardrailPolicy::of);
    }
}
