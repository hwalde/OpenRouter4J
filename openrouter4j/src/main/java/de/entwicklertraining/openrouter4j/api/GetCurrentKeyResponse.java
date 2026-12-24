package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /key}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetCurrentKeyResponse extends OpenRouterResponse<GetCurrentKeyRequest> {

    GetCurrentKeyResponse(JSONObject json, GetCurrentKeyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public GetCurrentKeyResult body() {
        return GetCurrentKeyResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public GetCurrentKeyResultData data() {
        return Json.get(json, "data", GetCurrentKeyResultData::of);
    }
}
