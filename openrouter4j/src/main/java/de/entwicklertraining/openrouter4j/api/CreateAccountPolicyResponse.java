package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /guardrails/policies/account}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateAccountPolicyResponse extends OpenRouterResponse<CreateAccountPolicyRequest> {

    CreateAccountPolicyResponse(JSONObject json, CreateAccountPolicyRequest request) {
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
