package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /activity}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetUserActivityResponse extends OpenRouterResponse<GetUserActivityRequest> {

    GetUserActivityResponse(JSONObject json, GetUserActivityRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ActivityResponse body() {
        return ActivityResponse.of(json);
    }

    /**
     * List of activity items
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ActivityItem> data() {
        return Json.getList(json, "data", Json.list(ActivityItem::of));
    }
}
