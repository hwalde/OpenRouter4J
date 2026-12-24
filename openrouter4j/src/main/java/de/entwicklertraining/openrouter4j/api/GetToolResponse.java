package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /tools/{name}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetToolResponse extends OpenRouterResponse<GetToolRequest> {

    GetToolResponse(JSONObject json, GetToolRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.GetToolResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.GetToolResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ServerToolDetails data() {
        return Json.get(json, "data", ServerToolDetails::of);
    }
}
