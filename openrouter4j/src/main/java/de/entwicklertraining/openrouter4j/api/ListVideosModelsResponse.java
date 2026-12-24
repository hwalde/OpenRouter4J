package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /videos/models}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListVideosModelsResponse extends OpenRouterResponse<ListVideosModelsRequest> {

    ListVideosModelsResponse(JSONObject json, ListVideosModelsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public VideoModelsListResponse body() {
        return VideoModelsListResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<VideoModel> data() {
        return Json.getList(json, "data", Json.list(VideoModel::of));
    }
}
