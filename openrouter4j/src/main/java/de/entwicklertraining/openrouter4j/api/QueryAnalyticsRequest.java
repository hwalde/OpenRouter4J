package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Query analytics data: {@code POST /analytics/query}
 *
 * <p>Execute an analytics query with specified metrics, dimensions, filters, and time range. Custom access requires an organization-scoped key with `analytics:read`; grouping or filtering by `api_key_id` or `api_key_tag` also requires `api_keys:read`, and by `user` requires `org_members:read` for organization accounts. Key hash filters resolve only non-deleted ordinary keys. Workspace-scoped keys with base Read Only or Read Write access can query only their own workspace: a `workspace` filter naming another workspace is refused, legacy rows with no workspace are excluded (including for the default workspace), and possible-cache metrics such as `possible_cached_tokens` return 400. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class QueryAnalyticsRequest extends OpenRouterRequest<QueryAnalyticsResponse> {

    private final String url;
    private final String body;

    private QueryAnalyticsRequest(Builder b) {
        super(b);
        this.url = "/analytics/query" + b.query;
        this.body = Json.text(b.whole != null ? b.whole : b.json);
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public QueryAnalyticsResponse createResponse(String responseBody) {
        return new QueryAnalyticsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, QueryAnalyticsRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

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

        /** Sets any request header; {@code null} removes it. */
        public Builder header(String name, String value) {
            if (value == null) {
                headers.remove(name);
            } else {
                headers.put(name, value);
            }
            return this;
        }

        /** Sets any query parameter, for options newer than this library. */
        public Builder queryParam(String name, Object value) {
            query.put(name, value);
            return this;
        }

        /** Sets any body field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        @Override
        public QueryAnalyticsRequest build() {
            if (whole == null) {

                Json.require(json, "metrics");

            }

            return new QueryAnalyticsRequest(this);
        }

        @Override
        public QueryAnalyticsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public QueryAnalyticsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public QueryAnalyticsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
