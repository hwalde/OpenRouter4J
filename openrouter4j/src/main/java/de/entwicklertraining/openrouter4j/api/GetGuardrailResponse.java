package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /guardrails/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetGuardrailResponse extends OpenRouterResponse<GetGuardrailRequest> {

    GetGuardrailResponse(JSONObject json, GetGuardrailRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.GetGuardrailResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.GetGuardrailResponse.of(json);
    }

    /**
     * The guardrail
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public Guardrail data() {
        return Json.get(json, "data", Guardrail::of);
    }
}
