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
 * List Benchmarks: {@code GET /benchmarks}
 *
 * <p>Unified benchmark endpoint that aggregates scores from multiple benchmark sources (Artificial Analysis, Design Arena, and OpenRouter's own tau-bench, GPQA, and web-search evals). Filter by source to reproduce the exact shapes from the legacy per-source endpoints, or use task_type to find models suited for specific workloads. Artificial Analysis items carry one score per Artificial Analysis index (Intelligence Index, Finance &amp; Accounting Index, Strategy &amp; Ops Index, Legal Index, Healthcare &amp; Medical Index, Engineering Index, Economics Index, Cyber Index, Openness Index, Multilingual Index, Decision Index, Coding Agent Index); attribute Artificial Analysis when you republish them. A response whose items all come from one source carries that source's citation in meta; in a mixed response, attribute each item by its source. Use task_type=search (or a search_* benchmark_type) for OpenRouter's search benchmarks, which publish each model's highest-scoring eligible evaluation configuration with same-configuration runs combined by task-weighted mean. Authenticate with any valid OpenRouter API key. Rate-limited to 30 requests/minute per key and 500 requests/day per account.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetBenchmarksRequest extends OpenRouterRequest<GetBenchmarksResponse> {

    private final String url;

    private GetBenchmarksRequest(Builder b) {
        super(b);
        this.url = "/benchmarks" + b.query;
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "GET";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public GetBenchmarksResponse createResponse(String responseBody) {
        return new GetBenchmarksResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetBenchmarksRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code source}. Benchmark source to query. Determines the shape of the returned items. When omitted, returns results from all sources. */
        public Builder source(String value) {
            query.put("source", value);
            return this;
        }

        /** Query parameter {@code task_type}. Filter results by task type. Every value except `search` names the Artificial Analysis index of the same name and returns only models scored on it, best first (`coding` and `agentic` are deprecated: Artificial Analysis has retired those indexes and returns no item for them). Design Arena answers only `coding`, `intelligence` and `agentic`, and OpenRouter's own evals only `intelligence` and `agentic`. `search` returns OpenRouter search benchmark results only. */
        public Builder taskType(String value) {
            query.put("task_type", value);
            return this;
        }

        /** Query parameter {@code benchmark_type}. Return results for one exact OpenRouter benchmark. A `search_*` value narrows the response to search results only; a classic value narrows the OpenRouter items and leaves other sources' items as they are. */
        public Builder benchmarkType(String value) {
            query.put("benchmark_type", value);
            return this;
        }

        /** Query parameter {@code include_run_config}. Search benchmarks only: include the published lane configuration whitelist in each search item. Defaults to false. The whitelist is limited to agent turn count, reasoning effort, and temperature so future harness configuration changes do not change the public contract. */
        public Builder includeRunConfig(Boolean value) {
            query.put("include_run_config", value);
            return this;
        }

        /** Query parameter {@code include_run_config}. Search benchmarks only: include the published lane configuration whitelist in each search item. Defaults to false. The whitelist is limited to agent turn count, reasoning effort, and temperature so future harness configuration changes do not change the public contract. */
        public Builder includeRunConfig(boolean value) {
            query.put("include_run_config", value);
            return this;
        }

        /** Query parameter {@code search_engine}. OpenRouter search benchmarks only: filter by the search engine used. */
        public Builder searchEngine(String value) {
            query.put("search_engine", value);
            return this;
        }

        /** Query parameter {@code search_surface}. OpenRouter search benchmarks only: filter by the request surface the lane ran on. */
        public Builder searchSurface(String value) {
            query.put("search_surface", value);
            return this;
        }

        /** Query parameter {@code arena}. Design Arena only: arena to query. Defaults to `models` when source is `design-arena`. */
        public Builder arena(String value) {
            query.put("arena", value);
            return this;
        }

        /** Query parameter {@code category}. Design Arena only: category within the arena (e.g. `codecategories`, `uicomponent`, `gamedev`, `3d`, `dataviz`, `image`, `video`, `svg`). When omitted, returns all categories. */
        public Builder category(String value) {
            query.put("category", value);
            return this;
        }

        /** Query parameter {@code max_results}. Maximum number of items to return. When omitted, all matching results are returned. */
        public Builder maxResults(Long value) {
            query.put("max_results", value);
            return this;
        }

        /** Query parameter {@code max_results}. Maximum number of items to return. When omitted, all matching results are returned. */
        public Builder maxResults(long value) {
            query.put("max_results", value);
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

        @Override
        public GetBenchmarksRequest build() {

            return new GetBenchmarksRequest(this);
        }

        @Override
        public GetBenchmarksResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetBenchmarksResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetBenchmarksResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
