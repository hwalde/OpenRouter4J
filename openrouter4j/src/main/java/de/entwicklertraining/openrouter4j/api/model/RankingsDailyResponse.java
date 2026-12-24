package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class RankingsDailyResponse extends JsonValue {

    private RankingsDailyResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static RankingsDailyResponse of(Object raw) {
        return raw == null ? null : new RankingsDailyResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "meta") && raw != null;
    }

    /**
     * Up to 51 rows per day — the top 50 public models by `total_tokens` for each UTC calendar date in the window, plus one aggregated `other` row summing every model outside that top 50 (omitted when the long tail is empty). Rows are sorted by `date` ascending, then by `total_tokens` descending, with `other` pinned last within its date. Ties between real models break alphabetically on `model_permaslug` so the order is stable across requests.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<RankingsDailyItem> data() {
        return getList("data", Json.list(RankingsDailyItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code meta}, {@code null} (a list or map: empty) when absent
     */
    public RankingsDailyMeta meta() {
        return get("meta", RankingsDailyMeta::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}. Up to 51 rows per day — the top 50 public models by `total_tokens` for each UTC calendar date in the window, plus one aggregated `other` row summing every model outside that top 50 (omitted when the long tail is empty). Rows are sorted by `date` ascending, then by `total_tokens` descending, with `other` pinned last within its date. Ties between real models break alphabetically on `model_permaslug` so the order is stable across requests. */
        public Builder data(List<RankingsDailyItem> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. Up to 51 rows per day — the top 50 public models by `total_tokens` for each UTC calendar date in the window, plus one aggregated `other` row summing every model outside that top 50 (omitted when the long tail is empty). Rows are sorted by `date` ascending, then by `total_tokens` descending, with `other` pinned last within its date. Ties between real models break alphabetically on `model_permaslug` so the order is stable across requests. */
        public Builder data(RankingsDailyItem... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}. Up to 51 rows per day — the top 50 public models by `total_tokens` for each UTC calendar date in the window, plus one aggregated `other` row summing every model outside that top 50 (omitted when the long tail is empty). Rows are sorted by `date` ascending, then by `total_tokens` descending, with `other` pinned last within its date. Ties between real models break alphabetically on `model_permaslug` so the order is stable across requests. */
        public Builder addData(RankingsDailyItem value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}. Up to 51 rows per day — the top 50 public models by `total_tokens` for each UTC calendar date in the window, plus one aggregated `other` row summing every model outside that top 50 (omitted when the long tail is empty). Rows are sorted by `date` ascending, then by `total_tokens` descending, with `other` pinned last within its date. Ties between real models break alphabetically on `model_permaslug` so the order is stable across requests. */
        public Builder addData(UnaryOperator<RankingsDailyItem.Builder> spec) {
            Json.add(json, "data", spec.apply(RankingsDailyItem.builder()).build());
            return this;
        }

        /** Sets {@code meta}.  */
        public Builder meta(RankingsDailyMeta value) {
            Json.put(json, "meta", value);
            return this;
        }

        /** Sets {@code meta}.  */
        public Builder meta(UnaryOperator<RankingsDailyMeta.Builder> spec) {
            Json.put(json, "meta", spec.apply(RankingsDailyMeta.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public RankingsDailyResponse build() {

            Json.require(json, "data");

            Json.require(json, "meta");

            return of(Json.copy(json));
        }
    }
}
