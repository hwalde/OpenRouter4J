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
 * List image generation models: {@code GET /images/models}
 *
 * <p>Lists every image generation model with its top-level supported-parameter superset and a URL to its full per-endpoint records.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListImageModelsRequest extends OpenRouterRequest<ListImageModelsResponse> {

    private final String url;

    private ListImageModelsRequest(Builder b) {
        super(b);
        this.url = "/images/models" + b.query;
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
    public ListImageModelsResponse createResponse(String responseBody) {
        return new ListImageModelsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListImageModelsRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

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
        public ListImageModelsRequest build() {

            return new ListImageModelsRequest(this);
        }

        @Override
        public ListImageModelsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListImageModelsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListImageModelsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
