package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PATCH /guardrails/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateGuardrailResponse extends OpenRouterResponse<UpdateGuardrailRequest> {

    UpdateGuardrailResponse(JSONObject json, UpdateGuardrailRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.UpdateGuardrailResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.UpdateGuardrailResponse.of(json);
    }

    /**
     * The updated guardrail
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public Guardrail data() {
        return Json.get(json, "data", Guardrail::of);
    }
}
