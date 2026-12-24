package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /keys/{hash}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteKeysResponse extends OpenRouterResponse<DeleteKeysRequest> {

    DeleteKeysResponse(JSONObject json, DeleteKeysRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public DeleteKeysResult body() {
        return DeleteKeysResult.of(json);
    }

    /**
     * Confirmation that the API key was deleted
     *
     * @return JSON field {@code deleted}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deleted() {
        return Json.get(json, "deleted", Json::bool);
    }

    /**
     * Requests using the deleted key may still succeed for up to this many seconds while the change propagates during normal operation.
     *
     * @return JSON field {@code propagation_seconds}, {@code null} (a list or map: empty) when absent
     */
    public Double propagationSeconds() {
        return Json.get(json, "propagation_seconds", Json::number);
    }
}
