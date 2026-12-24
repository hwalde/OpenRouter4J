package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /generation/feedback}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SubmitGenerationFeedbackResponse extends OpenRouterResponse<SubmitGenerationFeedbackRequest> {

    SubmitGenerationFeedbackResponse(JSONObject json, SubmitGenerationFeedbackRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.SubmitGenerationFeedbackResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.SubmitGenerationFeedbackResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public SubmitGenerationFeedbackResponseData data() {
        return Json.get(json, "data", SubmitGenerationFeedbackResponseData::of);
    }
}
