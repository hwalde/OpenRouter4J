package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /model/{author}/{slug}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetModelResponse extends OpenRouterResponse<GetModelRequest> {

    GetModelResponse(JSONObject json, GetModelRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ModelResponse body() {
        return ModelResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public Model data() {
        return Json.get(json, "data", Model::of);
    }
}
