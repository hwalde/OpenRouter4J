package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /guardrails/policies/moderation/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetModerationPolicyResponse extends OpenRouterResponse<GetModerationPolicyRequest> {

    GetModerationPolicyResponse(JSONObject json, GetModerationPolicyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ModerationGuardrailPolicyDetailResponse body() {
        return ModerationGuardrailPolicyDetailResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ModerationGuardrailPolicyDetail data() {
        return Json.get(json, "data", ModerationGuardrailPolicyDetail::of);
    }
}
