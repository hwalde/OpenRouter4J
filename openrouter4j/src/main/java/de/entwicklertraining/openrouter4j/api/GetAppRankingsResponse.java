package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /datasets/app-rankings}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetAppRankingsResponse extends OpenRouterResponse<GetAppRankingsRequest> {

    GetAppRankingsResponse(JSONObject json, GetAppRankingsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public AppRankingsResponse body() {
        return AppRankingsResponse.of(json);
    }

    /**
     * Apps ranked per the requested `sort`, re-numbered 1..N after category filtering. `popular` sorts by `total_tokens` descending; `trending` sorts by absolute excess token growth descending and may return fewer than `limit` rows when few apps are growing.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<AppRankingsItem> data() {
        return Json.getList(json, "data", Json.list(AppRankingsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code meta}, {@code null} (a list or map: empty) when absent
     */
    public RankingsDailyMeta meta() {
        return Json.get(json, "meta", RankingsDailyMeta::of);
    }
}
