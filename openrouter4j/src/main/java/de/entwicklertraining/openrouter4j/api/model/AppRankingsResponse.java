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
public final class AppRankingsResponse extends JsonValue {

    private AppRankingsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AppRankingsResponse of(Object raw) {
        return raw == null ? null : new AppRankingsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "meta") && raw != null;
    }

    /**
     * Apps ranked per the requested `sort`, re-numbered 1..N after category filtering. `popular` sorts by `total_tokens` descending; `trending` sorts by absolute excess token growth descending and may return fewer than `limit` rows when few apps are growing.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<AppRankingsItem> data() {
        return getList("data", Json.list(AppRankingsItem::of));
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

        /** Sets {@code data}. Apps ranked per the requested `sort`, re-numbered 1..N after category filtering. `popular` sorts by `total_tokens` descending; `trending` sorts by absolute excess token growth descending and may return fewer than `limit` rows when few apps are growing. */
        public Builder data(List<AppRankingsItem> value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code data}. Apps ranked per the requested `sort`, re-numbered 1..N after category filtering. `popular` sorts by `total_tokens` descending; `trending` sorts by absolute excess token growth descending and may return fewer than `limit` rows when few apps are growing. */
        public Builder data(AppRankingsItem... values) {
            Json.put(json, "data", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code data}. Apps ranked per the requested `sort`, re-numbered 1..N after category filtering. `popular` sorts by `total_tokens` descending; `trending` sorts by absolute excess token growth descending and may return fewer than `limit` rows when few apps are growing. */
        public Builder addData(AppRankingsItem value) {
            Json.add(json, "data", value);
            return this;
        }

        /** Adds one entry to {@code data}. Apps ranked per the requested `sort`, re-numbered 1..N after category filtering. `popular` sorts by `total_tokens` descending; `trending` sorts by absolute excess token growth descending and may return fewer than `limit` rows when few apps are growing. */
        public Builder addData(UnaryOperator<AppRankingsItem.Builder> spec) {
            Json.add(json, "data", spec.apply(AppRankingsItem.builder()).build());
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

        public AppRankingsResponse build() {

            Json.require(json, "data");

            Json.require(json, "meta");

            return of(Json.copy(json));
        }
    }
}
