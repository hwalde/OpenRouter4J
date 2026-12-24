package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /guardrails}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListGuardrailsResponse extends OpenRouterResponse<ListGuardrailsRequest> {

    ListGuardrailsResponse(JSONObject json, ListGuardrailsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListGuardrailsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListGuardrailsResponse.of(json);
    }

    /**
     * List of guardrails
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<Guardrail> data() {
        return Json.getList(json, "data", Json.list(Guardrail::of));
    }

    /**
     * Total number of guardrails
     *
     * @return JSON field {@code total_count}, {@code null} (a list or map: empty) when absent
     */
    public Long totalCount() {
        return Json.get(json, "total_count", Json::integer);
    }
}
