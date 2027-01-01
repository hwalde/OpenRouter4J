package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /api/alpha/realtime/models}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListRealtimeModelsResponse extends OpenRouterResponse<ListRealtimeModelsRequest> {

    ListRealtimeModelsResponse(JSONObject json, ListRealtimeModelsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public RealtimeModelsResponse body() {
        return RealtimeModelsResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<RealtimeModel> data() {
        return Json.getList(json, "data", Json.list(RealtimeModel::of));
    }
}
