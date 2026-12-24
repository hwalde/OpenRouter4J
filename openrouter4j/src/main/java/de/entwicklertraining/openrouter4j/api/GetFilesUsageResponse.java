package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /files/usage}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetFilesUsageResponse extends OpenRouterResponse<GetFilesUsageRequest> {

    GetFilesUsageResponse(JSONObject json, GetFilesUsageRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public GetFilesUsageResult body() {
        return GetFilesUsageResult.of(json);
    }

    /**
     * Entity storage cap in bytes; `null` when the entity has no cap.
     *
     * @return JSON field {@code limit_bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long limitBytes() {
        return Json.get(json, "limit_bytes", Json::integer);
    }

    /**
     * Bytes stored across every workspace of the entity.
     *
     * @return JSON field {@code used_bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long usedBytes() {
        return Json.get(json, "used_bytes", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code workspace}, {@code null} (a list or map: empty) when absent
     */
    public GetFilesUsageResultWorkspace workspace() {
        return Json.get(json, "workspace", GetFilesUsageResultWorkspace::of);
    }
}
