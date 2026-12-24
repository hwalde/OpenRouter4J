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
public final class QueryAnalyticsBody extends JsonValue {

    private QueryAnalyticsBody(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static QueryAnalyticsBody of(Object raw) {
        return raw == null ? null : new QueryAnalyticsBody(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "metrics") && raw != null;
    }

    /**
     * Tag key to group by when `dimensions` includes `api_key_tag`, e.g. `team`. Each API key has at most one value per tag key, so groups do not overlap: keys with the tag group under its value, and keys with the tag but no value under the key name. Keys without the tag are left out of the results. Without this field, each `key:value` tag is its own group and a key with several tags counts toward each.
     *
     * @return JSON field {@code api_key_tag_key}, {@code null} (a list or map: empty) when absent
     */
    public String apiKeyTagKey() {
        return get("api_key_tag_key", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code classifier_dimensions}, {@code null} (a list or map: empty) when absent
     */
    public QueryAnalyticsBodyClassifierDimensions classifierDimensions() {
        return get("classifier_dimensions", QueryAnalyticsBodyClassifierDimensions::of);
    }

    /**
     *
     *
     * @return JSON field {@code classifier_filters}, {@code null} (a list or map: empty) when absent
     */
    public QueryAnalyticsBodyClassifierFilters classifierFilters() {
        return get("classifier_filters", QueryAnalyticsBodyClassifierFilters::of);
    }

    /**
     *
     *
     * @return JSON field {@code dimensions}, {@code null} (a list or map: empty) when absent
     */
    public List<String> dimensions() {
        return getList("dimensions", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code filters}, {@code null} (a list or map: empty) when absent
     */
    public List<Filter> filters() {
        return getList("filters", Json.list(Filter::of));
    }

    /**
     * Time granularity
     *
     * @return JSON field {@code granularity}, {@code null} (a list or map: empty) when absent
     */
    public String granularity() {
        return get("granularity", Json::string);
    }

    /**
     * Maximum rows per distinct combination of dimensions. When omitted on time-series queries (granularity + dimensions), auto-computed to avoid truncating time windows. Explicit values override the default and may truncate time buckets if set lower than the number of buckets in the range. Ignored when no dimensions are specified.
     *
     * @return JSON field {@code group_limit}, {@code null} (a list or map: empty) when absent
     */
    public Long groupLimit() {
        return get("group_limit", Json::integer);
    }

    /**
     * Maximum total rows returned. Defaults to 1000. On time-series queries with dimensions and no explicit group_limit, the server may raise this to accommodate the expected number of unique time-bucket/dimension combinations.
     *
     * @return JSON field {@code limit}, {@code null} (a list or map: empty) when absent
     */
    public Long limit() {
        return get("limit", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code metrics}, {@code null} (a list or map: empty) when absent
     */
    public List<String> metrics() {
        return getList("metrics", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code order_by}, {@code null} (a list or map: empty) when absent
     */
    public QueryAnalyticsBodyOrderBy orderBy() {
        return get("order_by", QueryAnalyticsBodyOrderBy::of);
    }

    /**
     *
     *
     * @return JSON field {@code time_range}, {@code null} (a list or map: empty) when absent
     */
    public QueryAnalyticsBodyTimeRange timeRange() {
        return get("time_range", QueryAnalyticsBodyTimeRange::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code api_key_tag_key}. Tag key to group by when `dimensions` includes `api_key_tag`, e.g. `team`. Each API key has at most one value per tag key, so groups do not overlap: keys with the tag group under its value, and keys with the tag but no value under the key name. Keys without the tag are left out of the results. Without this field, each `key:value` tag is its own group and a key with several tags counts toward each. */
        public Builder apiKeyTagKey(String value) {
            Json.put(json, "api_key_tag_key", value);
            return this;
        }

        /** Sets {@code classifier_dimensions}.  */
        public Builder classifierDimensions(QueryAnalyticsBodyClassifierDimensions value) {
            Json.put(json, "classifier_dimensions", value);
            return this;
        }

        /** Sets {@code classifier_dimensions}.  */
        public Builder classifierDimensions(UnaryOperator<QueryAnalyticsBodyClassifierDimensions.Builder> spec) {
            Json.put(json, "classifier_dimensions", spec.apply(QueryAnalyticsBodyClassifierDimensions.builder()).build());
            return this;
        }

        /** Sets {@code classifier_filters}.  */
        public Builder classifierFilters(QueryAnalyticsBodyClassifierFilters value) {
            Json.put(json, "classifier_filters", value);
            return this;
        }

        /** Sets {@code classifier_filters}.  */
        public Builder classifierFilters(UnaryOperator<QueryAnalyticsBodyClassifierFilters.Builder> spec) {
            Json.put(json, "classifier_filters", spec.apply(QueryAnalyticsBodyClassifierFilters.builder()).build());
            return this;
        }

        /** Sets {@code dimensions}.  */
        public Builder dimensions(List<String> value) {
            Json.put(json, "dimensions", value);
            return this;
        }

        /** Sets {@code dimensions}.  */
        public Builder dimensions(String... values) {
            Json.put(json, "dimensions", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code dimensions}.  */
        public Builder addDimension(String value) {
            Json.add(json, "dimensions", value);
            return this;
        }

        /** Sets {@code filters}.  */
        public Builder filters(List<Filter> value) {
            Json.put(json, "filters", value);
            return this;
        }

        /** Sets {@code filters}.  */
        public Builder filters(Filter... values) {
            Json.put(json, "filters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code filters}.  */
        public Builder addFilter(Filter value) {
            Json.add(json, "filters", value);
            return this;
        }

        /** Adds one entry to {@code filters}.  */
        public Builder addFilter(ScalarFilter value) {
            Json.add(json, "filters", Filter.of(value));
            return this;
        }

        /** Adds one entry to {@code filters}.  */
        public Builder addFilter(SetFilter value) {
            Json.add(json, "filters", Filter.of(value));
            return this;
        }

        /** Sets {@code granularity}. Time granularity */
        public Builder granularity(String value) {
            Json.put(json, "granularity", value);
            return this;
        }

        /** Sets {@code group_limit}. Maximum rows per distinct combination of dimensions. When omitted on time-series queries (granularity + dimensions), auto-computed to avoid truncating time windows. Explicit values override the default and may truncate time buckets if set lower than the number of buckets in the range. Ignored when no dimensions are specified. */
        public Builder groupLimit(Long value) {
            Json.put(json, "group_limit", value);
            return this;
        }

        /** Sets {@code group_limit}. Maximum rows per distinct combination of dimensions. When omitted on time-series queries (granularity + dimensions), auto-computed to avoid truncating time windows. Explicit values override the default and may truncate time buckets if set lower than the number of buckets in the range. Ignored when no dimensions are specified. */
        public Builder groupLimit(long value) {
            Json.put(json, "group_limit", value);
            return this;
        }

        /** Sets {@code limit}. Maximum total rows returned. Defaults to 1000. On time-series queries with dimensions and no explicit group_limit, the server may raise this to accommodate the expected number of unique time-bucket/dimension combinations. */
        public Builder limit(Long value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sets {@code limit}. Maximum total rows returned. Defaults to 1000. On time-series queries with dimensions and no explicit group_limit, the server may raise this to accommodate the expected number of unique time-bucket/dimension combinations. */
        public Builder limit(long value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sets {@code metrics}.  */
        public Builder metrics(List<String> value) {
            Json.put(json, "metrics", value);
            return this;
        }

        /** Sets {@code metrics}.  */
        public Builder metrics(String... values) {
            Json.put(json, "metrics", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code metrics}.  */
        public Builder addMetric(String value) {
            Json.add(json, "metrics", value);
            return this;
        }

        /** Sets {@code order_by}.  */
        public Builder orderBy(QueryAnalyticsBodyOrderBy value) {
            Json.put(json, "order_by", value);
            return this;
        }

        /** Sets {@code order_by}.  */
        public Builder orderBy(UnaryOperator<QueryAnalyticsBodyOrderBy.Builder> spec) {
            Json.put(json, "order_by", spec.apply(QueryAnalyticsBodyOrderBy.builder()).build());
            return this;
        }

        /** Sets {@code time_range}.  */
        public Builder timeRange(QueryAnalyticsBodyTimeRange value) {
            Json.put(json, "time_range", value);
            return this;
        }

        /** Sets {@code time_range}.  */
        public Builder timeRange(UnaryOperator<QueryAnalyticsBodyTimeRange.Builder> spec) {
            Json.put(json, "time_range", spec.apply(QueryAnalyticsBodyTimeRange.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public QueryAnalyticsBody build() {

            Json.require(json, "metrics");

            return of(Json.copy(json));
        }
    }
}
