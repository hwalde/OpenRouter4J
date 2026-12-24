package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /classifications/task}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetTaskClassificationsResponse extends OpenRouterResponse<GetTaskClassificationsRequest> {

    GetTaskClassificationsResponse(JSONObject json, GetTaskClassificationsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public TaskClassificationResponse body() {
        return TaskClassificationResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public TaskClassificationResponseData data() {
        return Json.get(json, "data", TaskClassificationResponseData::of);
    }
}
