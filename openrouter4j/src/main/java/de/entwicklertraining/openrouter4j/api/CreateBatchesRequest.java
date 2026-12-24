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
 * Create a batch: {@code POST /batches}
 *
 * <p>Creates a batch of requests that run asynchronously against a single endpoint (`/v1/chat/completions`, `/v1/responses`, `/v1/messages`, `/v1/embeddings`, `/v1/audio/speech`, `/v1/audio/transcriptions`, `/v1/images/generations`). Returns `202` with `status: "validating"`. Poll `GET /batches/{id}` for progress and results. See the [Batch API Quickstart](https://openrouter.ai/docs/batch-quickstart).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateBatchesRequest extends OpenRouterRequest<CreateBatchesResponse> {

    private final String url;
    private final String body;

    private CreateBatchesRequest(Builder b) {
        super(b);
        this.url = "/batches" + b.query;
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
    public CreateBatchesResponse createResponse(String responseBody) {
        return new CreateBatchesResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateBatchesRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code callback_url}. HTTPS URL that receives a `batch.completed`, `batch.failed`, `batch.cancelled` or `batch.expired` webhook event when the batch reaches a terminal status. Must appear before `requests` in the request body. */
        public Builder callbackUrl(String value) {
            Json.put(json, "callback_url", value);
            return this;
        }

        /** Sets {@code completion_window}.  */
        public Builder completionWindow(String value) {
            Json.put(json, "completion_window", value);
            return this;
        }

        /** Sets {@code endpoint}.  */
        public Builder endpoint(String value) {
            Json.put(json, "endpoint", value);
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(BatchInputReference value) {
            Json.put(json, "input", value);
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(UnaryOperator<BatchInputReference.Builder> spec) {
            Json.put(json, "input", spec.apply(BatchInputReference.builder()).build());
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(BatchProviderPreferences value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(UnaryOperator<BatchProviderPreferences.Builder> spec) {
            Json.put(json, "provider", spec.apply(BatchProviderPreferences.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider}. */
        public Builder providerNull() {
            json.put("provider", JSONObject.NULL);
            return this;
        }

        /** Sets {@code requests}. The batch requests. Send exactly one of `requests` or `input`; `requests` must be the last field in the request body. */
        public Builder requests(List<BatchSubmitBodyRequestsItem> value) {
            Json.put(json, "requests", value);
            return this;
        }

        /** Sets {@code requests}. The batch requests. Send exactly one of `requests` or `input`; `requests` must be the last field in the request body. */
        public Builder requests(BatchSubmitBodyRequestsItem... values) {
            Json.put(json, "requests", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code requests}. The batch requests. Send exactly one of `requests` or `input`; `requests` must be the last field in the request body. */
        public Builder addRequest(BatchSubmitBodyRequestsItem value) {
            Json.add(json, "requests", value);
            return this;
        }

        /** Adds one entry to {@code requests}. The batch requests. Send exactly one of `requests` or `input`; `requests` must be the last field in the request body. */
        public Builder addRequest(UnaryOperator<BatchSubmitBodyRequestsItem.Builder> spec) {
            Json.add(json, "requests", spec.apply(BatchSubmitBodyRequestsItem.builder()).build());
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
        public CreateBatchesRequest build() {
            if (whole == null) {

                Json.require(json, "endpoint");

                Json.require(json, "model");

            }

            return new CreateBatchesRequest(this);
        }

        @Override
        public CreateBatchesResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateBatchesResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateBatchesResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
