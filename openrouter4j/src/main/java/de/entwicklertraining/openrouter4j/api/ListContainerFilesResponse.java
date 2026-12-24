package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /containers/{container_id}/files}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListContainerFilesResponse extends OpenRouterResponse<ListContainerFilesRequest> {

    ListContainerFilesResponse(JSONObject json, ListContainerFilesRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ContainerFileListResponse body() {
        return ContainerFileListResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ContainerFile> data() {
        return Json.getList(json, "data", Json.list(ContainerFile::of));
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
     * True when another page can be fetched by passing `after=last_id`; `last_id` is non-null whenever this is true.
     *
     * @return JSON field {@code has_more}, {@code null} (a list or map: empty) when absent
     */
    public Boolean hasMore() {
        return Json.get(json, "has_more", Json::bool);
    }

    /**
     * Cursor for the next page (pass as `after`). The last entry’s id, except when the page stopped at the per-request scan bound on hidden bookkeeping objects: then it names the scan position and may not appear in `data`. Null only when `has_more` is false and `data` is empty.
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
