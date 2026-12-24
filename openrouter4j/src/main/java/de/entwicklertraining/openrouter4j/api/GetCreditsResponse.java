package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /credits}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetCreditsResponse extends OpenRouterResponse<GetCreditsRequest> {

    GetCreditsResponse(JSONObject json, GetCreditsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public GetCreditsResult body() {
        return GetCreditsResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public GetCreditsResultData data() {
        return Json.get(json, "data", GetCreditsResultData::of);
    }
}
