package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /benchmarks}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetBenchmarksResponse extends OpenRouterResponse<GetBenchmarksRequest> {

    GetBenchmarksResponse(JSONObject json, GetBenchmarksRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public UnifiedBenchmarksResponse body() {
        return UnifiedBenchmarksResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<UnifiedBenchmarksResponseDataItem> data() {
        return Json.getList(json, "data", Json.list(UnifiedBenchmarksResponseDataItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code meta}, {@code null} (a list or map: empty) when absent
     */
    public UnifiedBenchmarksMeta meta() {
        return Json.get(json, "meta", UnifiedBenchmarksMeta::of);
    }
}
