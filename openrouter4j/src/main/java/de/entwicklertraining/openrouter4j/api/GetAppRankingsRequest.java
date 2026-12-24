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
 * Top apps by token usage: {@code GET /datasets/app-rankings}
 *
 * <p>Returns the top public apps on OpenRouter ranked by token usage inside the requested
     * date window, matching the public apps marketplace on openrouter.ai/apps. Token totals
     * are `prompt_tokens + completion_tokens`; hidden and private apps are excluded and
     * traffic from related app aliases is merged into the canonical visible app.
     *
     * `sort=popular` (default) ranks by total token volume inside the window.
     * `sort=trending` ranks by absolute excess token growth: window volume minus the average
     * volume of the three equal-length periods immediately preceding the window. Apps with
     * no excess growth are omitted, so `trending` may return fewer than `limit` rows.
     *
     * Filter with `category` (marketplace category group, e.g. `coding`) or `subcategory`
     * (e.g. `cli-agent`). Ranks are re-numbered 1..N after filtering. Page with `offset` —
     * `rank` stays absolute, so the first row of `offset=50` is `rank: 51`.
     *
     * Authenticate with any valid OpenRouter API key (same key used for inference).
     * Rate-limited to 30 requests/minute per key and 500 requests/day per account.
     *
     * When republishing or quoting this dataset, OpenRouter must be cited as:
     * "Source: OpenRouter (openrouter.ai/apps), as of {as_of}."
     *
     * Token counts come from each upstream provider's own tokenizer, so a token attributed
     * to one app is not directly comparable to a token attributed to another app whose
     * traffic flows through a different provider.
     *
     * Licensed under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/): reuse and republish with attribution to OpenRouter.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetAppRankingsRequest extends OpenRouterRequest<GetAppRankingsResponse> {

    private final String url;

    private GetAppRankingsRequest(Builder b) {
        super(b);
        this.url = "/datasets/app-rankings" + b.query;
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
    public GetAppRankingsResponse createResponse(String responseBody) {
        return new GetAppRankingsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetAppRankingsRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code category}. Marketplace category group to filter by (e.g. `coding`). Only apps tagged with a subcategory inside this group are returned. Mutually combinable with `subcategory` — when both are supplied the `subcategory` must belong to the `category` group. */
        public Builder category(String value) {
            query.put("category", value);
            return this;
        }

        /** Query parameter {@code subcategory}. Marketplace subcategory to filter by (e.g. `cli-agent`). Takes precedence over `category` for the actual filter; when `category` is also supplied the pair must be consistent. */
        public Builder subcategory(String value) {
            query.put("subcategory", value);
            return this;
        }

        /** Query parameter {@code sort}. `popular` ranks apps by total token volume inside the date window. `trending` ranks apps by absolute excess token growth: window volume minus the average volume of the three equal-length periods immediately preceding the window. Apps with no excess growth are omitted from `trending` results. */
        public Builder sort(String value) {
            query.put("sort", value);
            return this;
        }

        /** Query parameter {@code start_date}. Start of the date window in YYYY-MM-DD (UTC), inclusive. Defaults to 30 days before `end_date`. The dataset begins at 2025-01-01; earlier values are clamped forward to that floor and the resolved value is echoed in `meta.start_date`. */
        public Builder startDate(String value) {
            query.put("start_date", value);
            return this;
        }

        /** Query parameter {@code end_date}. End of the date window in YYYY-MM-DD (UTC), inclusive. Defaults to the most recent completed UTC day. Must be on or after 2025-01-01; earlier values are rejected with a 400. */
        public Builder endDate(String value) {
            query.put("end_date", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of apps to return (1-100). Defaults to 50. */
        public Builder limit(Long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of apps to return (1-100). Defaults to 50. */
        public Builder limit(long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code offset}. Number of ranked apps to skip before the first returned row (0-100). Defaults to 0. `rank` stays absolute, so the first row of `offset=50` is `rank: 51`. */
        public Builder offset(Long value) {
            query.put("offset", value);
            return this;
        }

        /** Query parameter {@code offset}. Number of ranked apps to skip before the first returned row (0-100). Defaults to 0. `rank` stays absolute, so the first row of `offset=50` is `rank: 51`. */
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
        public GetAppRankingsRequest build() {

            return new GetAppRankingsRequest(this);
        }

        @Override
        public GetAppRankingsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetAppRankingsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetAppRankingsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
