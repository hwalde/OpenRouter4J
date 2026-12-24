package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PATCH /keys/{hash}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateKeysResponse extends OpenRouterResponse<UpdateKeysRequest> {

    UpdateKeysResponse(JSONObject json, UpdateKeysRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public UpdateKeysResult body() {
        return UpdateKeysResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public UpdateKeysResultData data() {
        return Json.get(json, "data", UpdateKeysResultData::of);
    }

    /**
     * Present when the request disabled the key. Requests using the key may still succeed for up to this many seconds while the change propagates during normal operation.
     *
     * @return JSON field {@code propagation_seconds}, {@code null} (a list or map: empty) when absent
     */
    public Double propagationSeconds() {
        return Json.get(json, "propagation_seconds", Json::number);
    }
}
