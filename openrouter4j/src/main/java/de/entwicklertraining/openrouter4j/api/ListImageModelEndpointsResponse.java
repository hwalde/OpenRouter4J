package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /images/models/{author}/{slug}/endpoints}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListImageModelEndpointsResponse extends OpenRouterResponse<ListImageModelEndpointsRequest> {

    ListImageModelEndpointsResponse(JSONObject json, ListImageModelEndpointsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ImageModelEndpointsResponse body() {
        return ImageModelEndpointsResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code endpoints}, {@code null} (a list or map: empty) when absent
     */
    public List<ImageEndpoint> endpoints() {
        return Json.getList(json, "endpoints", Json.list(ImageEndpoint::of));
    }

    /**
     * Model slug
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }
}
