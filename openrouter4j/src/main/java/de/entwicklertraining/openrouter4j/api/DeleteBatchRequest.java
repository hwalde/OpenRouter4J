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
 * Delete a batch: {@code DELETE /batches/{id}}
 *
 * <p>Deletes a batch in a terminal status (`completed`, `failed`, `expired`, or `cancelled`) and its stored requests and results. Batches still in progress return `409`. Billing and usage records are kept. See the [Batch API Quickstart](https://openrouter.ai/docs/batch-quickstart).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteBatchRequest extends OpenRouterRequest<DeleteBatchResponse> {

    private final String url;

    private DeleteBatchRequest(Builder b) {
        super(b);
        this.url = "/batches/" + Json.segment(b.id) + b.query;
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "DELETE";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public DeleteBatchResponse createResponse(String responseBody) {
        return new DeleteBatchResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DeleteBatchRequest> {

        private final OpenRouterClient client;
        private final String id;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String id) {
            super(client);
            this.client = client;
            this.id = id;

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
        public DeleteBatchRequest build() {

            return new DeleteBatchRequest(this);
        }

        @Override
        public DeleteBatchResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DeleteBatchResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DeleteBatchResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
