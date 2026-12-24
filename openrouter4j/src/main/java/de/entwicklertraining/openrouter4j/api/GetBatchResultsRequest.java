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
 * Get batch results: {@code GET /batches/{id}/results}
 *
 * <p>Returns a cursor-paginated page of normalized OpenRouter-format results for a finished batch. Pass the previous page's `next_cursor` as `cursor` to read the next page. Pages are stable across retries for the 30-day artifact retention window. See the [Batch API Quickstart](https://openrouter.ai/docs/batch-quickstart).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetBatchResultsRequest extends OpenRouterRequest<GetBatchResultsResponse> {

    private final String url;

    private GetBatchResultsRequest(Builder b) {
        super(b);
        this.url = "/batches/" + Json.segment(b.id) + "/results" + b.query;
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
    public GetBatchResultsResponse createResponse(String responseBody) {
        return new GetBatchResultsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetBatchResultsRequest> {

        private final OpenRouterClient client;
        private final String id;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String id) {
            super(client);
            this.client = client;
            this.id = id;

        }

        /** Query parameter {@code limit}. Maximum number of result items to return, from 1 through 1000. */
        public Builder limit(Long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of result items to return, from 1 through 1000. */
        public Builder limit(long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code cursor}. Opaque pagination cursor from the previous page's `next_cursor`. Omit for the first page. */
        public Builder cursor(String value) {
            query.put("cursor", value);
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
        public GetBatchResultsRequest build() {

            return new GetBatchResultsRequest(this);
        }

        @Override
        public GetBatchResultsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetBatchResultsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetBatchResultsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
