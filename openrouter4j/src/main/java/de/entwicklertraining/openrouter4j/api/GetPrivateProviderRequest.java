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
 * Get a private provider: {@code GET /private-providers/{slug}}
 *
 * <p>Get one of the organization’s private providers by slug. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetPrivateProviderRequest extends OpenRouterRequest<GetPrivateProviderResponse> {

    private final String url;

    private GetPrivateProviderRequest(Builder b) {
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
        return "GET";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public GetPrivateProviderResponse createResponse(String responseBody) {
        return new GetPrivateProviderResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String slug) {
        return new Builder(client, slug);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetPrivateProviderRequest> {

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
        public GetPrivateProviderRequest build() {

            return new GetPrivateProviderRequest(this);
        }

        @Override
        public GetPrivateProviderResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetPrivateProviderResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetPrivateProviderResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
