package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /api/alpha/3d/models}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class List3dModelsResponse extends OpenRouterResponse<List3dModelsRequest> {

    List3dModelsResponse(JSONObject json, List3dModelsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ThreeDModelsResponse body() {
        return ThreeDModelsResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ThreeDModel> data() {
        return Json.getList(json, "data", Json.list(ThreeDModel::of));
    }
}
