package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PATCH /routing/shadow-rules/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateShadowRuleResponse extends OpenRouterResponse<UpdateShadowRuleRequest> {

    UpdateShadowRuleResponse(JSONObject json, UpdateShadowRuleRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ShadowRuleResponse body() {
        return ShadowRuleResponse.of(json);
    }

    /**
     * The shadow rule.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ShadowRule data() {
        return Json.get(json, "data", ShadowRule::of);
    }
}
