package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /analytics/query}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class QueryAnalyticsResponse extends OpenRouterResponse<QueryAnalyticsRequest> {

    QueryAnalyticsResponse(JSONObject json, QueryAnalyticsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public QueryAnalyticsResult body() {
        return QueryAnalyticsResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public QueryAnalyticsResultData data() {
        return Json.get(json, "data", QueryAnalyticsResultData::of);
    }
}
