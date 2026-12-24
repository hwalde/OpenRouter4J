package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /batches}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListBatchesResponse extends OpenRouterResponse<ListBatchesRequest> {

    ListBatchesResponse(JSONObject json, ListBatchesRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public BatchListResponse body() {
        return BatchListResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<BatchListItem> data() {
        return Json.getList(json, "data", Json.list(BatchListItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code first_id}, {@code null} (a list or map: empty) when absent
     */
    public String firstId() {
        return Json.get(json, "first_id", Json::string);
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
     * @return JSON field {@code last_id}, {@code null} (a list or map: empty) when absent
     */
    public String lastId() {
        return Json.get(json, "last_id", Json::string);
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
