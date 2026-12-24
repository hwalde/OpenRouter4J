package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /batches/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteBatchResponse extends OpenRouterResponse<DeleteBatchRequest> {

    DeleteBatchResponse(JSONObject json, DeleteBatchRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public BatchDeletedObject body() {
        return BatchDeletedObject.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code deletion}, {@code null} (a list or map: empty) when absent
     */
    public BatchDeletionTargets deletion() {
        return Json.get(json, "deletion", BatchDeletionTargets::of);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return Json.get(json, "object", Json::string);
    }
}
