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
 * List batches: {@code GET /batches}
 *
 * <p>Lists batches in the workspace of the authenticating API key, newest first. To fetch the next page, pass the previous page's `last_id` as `after`. In list items, `results` is always `null`. Use `GET /batches/{id}` to retrieve results. See the [Batch API Quickstart](https://openrouter.ai/docs/batch-quickstart).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListBatchesRequest extends OpenRouterRequest<ListBatchesResponse> {

    private final String url;

    private ListBatchesRequest(Builder b) {
        super(b);
        this.url = "/batches" + b.query;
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
    public ListBatchesResponse createResponse(String responseBody) {
        return new ListBatchesResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListBatchesRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code limit}. Maximum number of batches to return, from 1 through 100. */
        public Builder limit(Long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of batches to return, from 1 through 100. */
        public Builder limit(long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code after}. Batch id from the previous page's `last_id`. */
        public Builder after(String value) {
            query.put("after", value);
            return this;
        }

        /** Query parameter {@code status}. Repeat this parameter to include more than one status. */
        public Builder status(List<String> value) {
            query.repeat("status", value);
            return this;
        }

        /** Query parameter {@code status}. Repeat this parameter to include more than one status. */
        public Builder status(String... values) {
            query.repeat("status", java.util.Arrays.asList(values));
            return this;
        }

        /** Query parameter {@code created_after}. Only include batches created strictly after this timestamp. */
        public Builder createdAfter(String value) {
            query.put("created_after", value);
            return this;
        }

        /** Query parameter {@code created_before}. Only include batches created strictly before this timestamp. */
        public Builder createdBefore(String value) {
            query.put("created_before", value);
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
        public ListBatchesRequest build() {

            return new ListBatchesRequest(this);
        }

        @Override
        public ListBatchesResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListBatchesResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListBatchesResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
