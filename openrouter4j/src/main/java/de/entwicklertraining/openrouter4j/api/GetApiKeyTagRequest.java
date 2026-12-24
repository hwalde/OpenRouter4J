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
 * Get an API key tag key: {@code GET /api-key-tags/{key}}
 *
 * <p>Get one defined API key tag key. Requires an organization-scoped management key. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetApiKeyTagRequest extends OpenRouterRequest<GetApiKeyTagResponse> {

    private final String url;

    private GetApiKeyTagRequest(Builder b) {
        super(b);
        this.url = "/api-key-tags/" + Json.segment(b.key) + b.query;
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
    public GetApiKeyTagResponse createResponse(String responseBody) {
        return new GetApiKeyTagResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String key) {
        return new Builder(client, key);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetApiKeyTagRequest> {

        private final OpenRouterClient client;
        private final String key;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String key) {
            super(client);
            this.client = client;
            this.key = key;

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
        public GetApiKeyTagRequest build() {

            return new GetApiKeyTagRequest(this);
        }

        @Override
        public GetApiKeyTagResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetApiKeyTagResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetApiKeyTagResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
