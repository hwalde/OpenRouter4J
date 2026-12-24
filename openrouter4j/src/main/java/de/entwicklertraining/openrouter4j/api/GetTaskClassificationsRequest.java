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
 * Task classification market share: {@code GET /classifications/task}
 *
 * <p>Returns the market-share breakdown of OpenRouter traffic by task classification
     * (e.g. code generation, web search, summarization) over a trailing time window.
     *
     * Each classification reports its share of classified sampled requests (`usage_share`)
     * and classified sampled token volume (`token_share`) as fractions between 0 and 1.
     * The unclassified `other` bucket is excluded. Absolute volumes are not exposed
     * because the underlying data is sampled.
     *
     * Each classification also includes a `models` array listing the top models by
     * request volume within that classification, with their within-tag usage and token shares.
     *
     * Classifications are grouped into macro-categories (Code, Data, Agent, General)
     * with aggregate shares provided for each.
     *
     * Authenticate with any valid OpenRouter API key (same key used for inference).
     * Rate-limited to 30 requests/minute per key and 500 requests/day per account.
     *
     * When republishing or quoting this data, cite as:
     * "Source: OpenRouter (openrouter.ai/rankings), as of {as_of}."
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetTaskClassificationsRequest extends OpenRouterRequest<GetTaskClassificationsResponse> {

    private final String url;

    private GetTaskClassificationsRequest(Builder b) {
        super(b);
        this.url = "/classifications/task" + b.query;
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
    public GetTaskClassificationsResponse createResponse(String responseBody) {
        return new GetTaskClassificationsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetTaskClassificationsRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code window}. Trailing time window for the classification data. Currently only `7d` (trailing 7 days) is supported. */
        public Builder window(String value) {
            query.put("window", value);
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
        public GetTaskClassificationsRequest build() {

            return new GetTaskClassificationsRequest(this);
        }

        @Override
        public GetTaskClassificationsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetTaskClassificationsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetTaskClassificationsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
