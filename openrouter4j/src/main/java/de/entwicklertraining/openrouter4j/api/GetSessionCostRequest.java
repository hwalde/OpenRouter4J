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
 * Cost per session by harness and model: {@code GET /datasets/session-cost}
 *
 * <p>Returns weekly refreshed, aggregated cost-per-session cells for the published harnesses.
     * Sessions are never pooled across apps. Medians are of per-session USD spend, and
     * privacy-preserving aggregation never exposes clerk_user_id values or per-session rows.
     *
     * Filter by `app_slug`, `model`, or `turn_range`. Filtering by `model` alone works across apps
     * for harness-vs-harness comparison at a fixed model. Results refresh weekly and include the source snapshot
     * window in `meta`.
     *
     * Licensed under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/): reuse and republish with attribution to OpenRouter.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetSessionCostRequest extends OpenRouterRequest<GetSessionCostResponse> {

    private final String url;

    private GetSessionCostRequest(Builder b) {
        super(b);
        this.url = "/datasets/session-cost" + b.query;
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
    public GetSessionCostResponse createResponse(String responseBody) {
        return new GetSessionCostResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetSessionCostRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code app_slug}. Filter to one published harness slug. */
        public Builder appSlug(String value) {
            query.put("app_slug", value);
            return this;
        }

        /** Query parameter {@code model}. Exact model permaslug filter. Works across all harness apps. */
        public Builder model(String value) {
            query.put("model", value);
            return this;
        }

        /** Query parameter {@code turn_range}. Filter by the inclusive number of turns in a session. */
        public Builder turnRange(String value) {
            query.put("turn_range", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of cells to return (1-500). Defaults to 100. */
        public Builder limit(Long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of cells to return (1-500). Defaults to 100. */
        public Builder limit(long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code offset}. Number of sorted cells to skip (0-5000). Defaults to 0. */
        public Builder offset(Long value) {
            query.put("offset", value);
            return this;
        }

        /** Query parameter {@code offset}. Number of sorted cells to skip (0-5000). Defaults to 0. */
        public Builder offset(long value) {
            query.put("offset", value);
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
        public GetSessionCostRequest build() {

            return new GetSessionCostRequest(this);
        }

        @Override
        public GetSessionCostResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetSessionCostResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetSessionCostResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
