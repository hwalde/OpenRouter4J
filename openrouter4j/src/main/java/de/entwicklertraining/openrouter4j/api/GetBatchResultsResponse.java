package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /batches/{id}/results}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetBatchResultsResponse extends OpenRouterResponse<GetBatchResultsRequest> {

    GetBatchResultsResponse(JSONObject json, GetBatchResultsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public BatchResultsPageResponse body() {
        return BatchResultsPageResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchResult> data() {
        return Json.getList(json, "data", Json.list(BatchResult::of));
    }

    /**
     *
     *
     * @return JSON field {@code has_more}, {@code null} (a list or map: empty) when absent
     */
    public Boolean hasMore() {
        return Json.get(json, "has_more", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code next_cursor}, {@code null} (a list or map: empty) when absent
     */
    public String nextCursor() {
        return Json.get(json, "next_cursor", Json::string);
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
