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
 * OpenRouter access token signing keys: {@code GET /oauth/jwks}
 *
 * <p>RFC 7517 JWK Set containing the public keys OpenRouter signs access tokens with.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListOauthJwksRequest extends OpenRouterRequest<ListOauthJwksResponse> {

    private final String url;

    private ListOauthJwksRequest(Builder b) {
        super(b);
        this.url = "/oauth/jwks" + b.query;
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
    public ListOauthJwksResponse createResponse(String responseBody) {
        return new ListOauthJwksResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListOauthJwksRequest> {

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
        public ListOauthJwksRequest build() {

            return new ListOauthJwksRequest(this);
        }

        @Override
        public ListOauthJwksResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListOauthJwksResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListOauthJwksResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
