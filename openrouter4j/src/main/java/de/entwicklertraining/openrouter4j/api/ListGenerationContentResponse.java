package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /generation/content}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListGenerationContentResponse extends OpenRouterResponse<ListGenerationContentRequest> {

    ListGenerationContentResponse(JSONObject json, ListGenerationContentRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public GenerationContentResponse body() {
        return GenerationContentResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public GenerationContentData data() {
        return Json.get(json, "data", GenerationContentData::of);
    }
}
