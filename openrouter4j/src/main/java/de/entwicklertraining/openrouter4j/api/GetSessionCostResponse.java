package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /datasets/session-cost}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetSessionCostResponse extends OpenRouterResponse<GetSessionCostRequest> {

    GetSessionCostResponse(JSONObject json, GetSessionCostRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public SessionCostResponse body() {
        return SessionCostResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, or {@code null} when absent
     */
    public List<SessionCostItem> data() {
        return Json.get(json, "data", Json.list(SessionCostItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code meta}, or {@code null} when absent
     */
    public SessionCostMeta meta() {
        return Json.get(json, "meta", SessionCostMeta::of);
    }
}
