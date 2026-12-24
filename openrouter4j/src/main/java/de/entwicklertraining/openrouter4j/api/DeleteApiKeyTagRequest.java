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
 * Delete an API key tag key: {@code DELETE /api-key-tags/{key}}
 *
 * <p>Delete a defined tag key. This also removes the tag from every API key that carries it and from the required tag keys of the organization and every workspace. Deleting the last defined key while a policy requires tags and allows only defined keys returns 400. Requires an organization-scoped management key that can update organization settings and every API key. Deleting a key that a workspace requires also needs permission to update the settings of every workspace, and returns 403 without it. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteApiKeyTagRequest extends OpenRouterRequest<DeleteApiKeyTagResponse> {

    private final String url;

    private DeleteApiKeyTagRequest(Builder b) {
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
        return "DELETE";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public DeleteApiKeyTagResponse createResponse(String responseBody) {
        return new DeleteApiKeyTagResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String key) {
        return new Builder(client, key);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DeleteApiKeyTagRequest> {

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
        public DeleteApiKeyTagRequest build() {

            return new DeleteApiKeyTagRequest(this);
        }

        @Override
        public DeleteApiKeyTagResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DeleteApiKeyTagResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DeleteApiKeyTagResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
