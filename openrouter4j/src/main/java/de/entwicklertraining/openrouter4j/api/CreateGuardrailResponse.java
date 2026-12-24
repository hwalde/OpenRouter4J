package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /guardrails}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateGuardrailResponse extends OpenRouterResponse<CreateGuardrailRequest> {

    CreateGuardrailResponse(JSONObject json, CreateGuardrailRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.CreateGuardrailResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.CreateGuardrailResponse.of(json);
    }

    /**
     * The created guardrail
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public Guardrail data() {
        return Json.get(json, "data", Guardrail::of);
    }
}
