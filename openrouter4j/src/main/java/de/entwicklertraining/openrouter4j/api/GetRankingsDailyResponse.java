package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /datasets/rankings-daily}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetRankingsDailyResponse extends OpenRouterResponse<GetRankingsDailyRequest> {

    GetRankingsDailyResponse(JSONObject json, GetRankingsDailyRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public RankingsDailyResponse body() {
        return RankingsDailyResponse.of(json);
    }

    /**
     * Up to 51 rows per day — the top 50 public models by `total_tokens` for each UTC calendar date in the window, plus one aggregated `other` row summing every model outside that top 50 (omitted when the long tail is empty). Rows are sorted by `date` ascending, then by `total_tokens` descending, with `other` pinned last within its date. Ties between real models break alphabetically on `model_permaslug` so the order is stable across requests.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<RankingsDailyItem> data() {
        return Json.getList(json, "data", Json.list(RankingsDailyItem::of));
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
