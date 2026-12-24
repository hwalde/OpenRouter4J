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
 * Exchange authorization code for API key: {@code POST /auth/keys}
 *
 * <p>Exchange an authorization code from the PKCE flow for a user-controlled API key
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ExchangeAuthCodeForAPIKeyRequest extends OpenRouterRequest<ExchangeAuthCodeForAPIKeyResponse> {

    private final String url;
    private final String body;

    private ExchangeAuthCodeForAPIKeyRequest(Builder b) {
        super(b);
        this.url = "/auth/keys" + b.query;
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
    public ExchangeAuthCodeForAPIKeyResponse createResponse(String responseBody) {
        return new ExchangeAuthCodeForAPIKeyResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ExchangeAuthCodeForAPIKeyRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code code}. The authorization code received from the OAuth redirect */
        public Builder code(String value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sets {@code code_challenge_method}. The method used to generate the code challenge */
        public Builder codeChallengeMethod(String value) {
            Json.put(json, "code_challenge_method", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code code_challenge_method}. */
        public Builder codeChallengeMethodNull() {
            json.put("code_challenge_method", JSONObject.NULL);
            return this;
        }

        /** Sets {@code code_verifier}. The `code_verifier` whose SHA-256 hash was sent as `code_challenge` in the authorization request. */
        public Builder codeVerifier(String value) {
            Json.put(json, "code_verifier", value);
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
        public ExchangeAuthCodeForAPIKeyRequest build() {
            if (whole == null) {

                Json.require(json, "code");

            }

            return new ExchangeAuthCodeForAPIKeyRequest(this);
        }

        @Override
        public ExchangeAuthCodeForAPIKeyResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ExchangeAuthCodeForAPIKeyResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ExchangeAuthCodeForAPIKeyResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
