package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PUT /guardrails/policies/moderation/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateModerationPolicyResponse extends OpenRouterResponse<UpdateModerationPolicyRequest> {

    UpdateModerationPolicyResponse(JSONObject json, UpdateModerationPolicyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ModerationGuardrailPolicyResponse body() {
        return ModerationGuardrailPolicyResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ModerationGuardrailPolicy data() {
        return Json.get(json, "data", ModerationGuardrailPolicy::of);
    }
}
