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
 * Delete a private provider: {@code DELETE /private-providers/{slug}}
 *
 * <p>Delete a private provider. Refuses (409) while any private endpoint still runs under it. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeletePrivateProviderRequest extends OpenRouterRequest<DeletePrivateProviderResponse> {

    private final String url;

    private DeletePrivateProviderRequest(Builder b) {
        super(b);
        this.url = "/private-providers/" + Json.segment(b.slug) + b.query;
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
    public DeletePrivateProviderResponse createResponse(String responseBody) {
        return new DeletePrivateProviderResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String slug) {
        return new Builder(client, slug);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DeletePrivateProviderRequest> {

        private final OpenRouterClient client;
        private final String slug;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String slug) {
            super(client);
            this.client = client;
            this.slug = slug;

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
        public DeletePrivateProviderRequest build() {

            return new DeletePrivateProviderRequest(this);
        }

        @Override
        public DeletePrivateProviderResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DeletePrivateProviderResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DeletePrivateProviderResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
