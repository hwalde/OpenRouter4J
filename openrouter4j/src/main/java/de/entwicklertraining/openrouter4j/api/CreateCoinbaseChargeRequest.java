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
 * Deprecated Coinbase Commerce charge endpoint: {@code POST /credits/coinbase}
 *
 * <p>Deprecated. The Coinbase APIs used by this endpoint have been deprecated, so Coinbase Commerce charges have been removed. Use the web credits purchase flow instead.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
@Deprecated
public final class CreateCoinbaseChargeRequest extends OpenRouterRequest<CreateCoinbaseChargeResponse> {

    private final String url;

    private CreateCoinbaseChargeRequest(Builder b) {
        super(b);
        this.url = "/credits/coinbase" + b.query;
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
        return null;
    }

    @Override
    public CreateCoinbaseChargeResponse createResponse(String responseBody) {
        return new CreateCoinbaseChargeResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateCoinbaseChargeRequest> {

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
        public CreateCoinbaseChargeRequest build() {

            return new CreateCoinbaseChargeRequest(this);
        }

        @Override
        public CreateCoinbaseChargeResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateCoinbaseChargeResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateCoinbaseChargeResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
