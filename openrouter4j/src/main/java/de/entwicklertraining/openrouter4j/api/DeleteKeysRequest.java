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
 * Delete an API key: {@code DELETE /keys/{hash}}
 *
 * <p>Delete an existing API key. Authenticate with a [management key](/docs/guides/overview/auth/management-api-keys).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteKeysRequest extends OpenRouterRequest<DeleteKeysResponse> {

    private final String url;

    private DeleteKeysRequest(Builder b) {
        super(b);
        this.url = "/keys/" + Json.segment(b.hash) + b.query;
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
    public DeleteKeysResponse createResponse(String responseBody) {
        return new DeleteKeysResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String hash) {
        return new Builder(client, hash);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DeleteKeysRequest> {

        private final OpenRouterClient client;
        private final String hash;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String hash) {
            super(client);
            this.client = client;
            this.hash = hash;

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
        public DeleteKeysRequest build() {

            return new DeleteKeysRequest(this);
        }

        @Override
        public DeleteKeysResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DeleteKeysResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DeleteKeysResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
