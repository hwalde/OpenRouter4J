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
 * List provider routing configurations: {@code GET /routing/provider-configs}
 *
 * <p>List saved routing configurations that your management key can access. Each configuration sets provider order, traffic splits, and request override rules for one workspace. Enterprise private beta feature. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListProviderRoutingConfigsRequest extends OpenRouterRequest<ListProviderRoutingConfigsResponse> {

    private final String url;

    private ListProviderRoutingConfigsRequest(Builder b) {
        super(b);
        this.url = "/routing/provider-configs" + b.query;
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
    public ListProviderRoutingConfigsResponse createResponse(String responseBody) {
        return new ListProviderRoutingConfigsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListProviderRoutingConfigsRequest> {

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
        public ListProviderRoutingConfigsRequest build() {

            return new ListProviderRoutingConfigsRequest(this);
        }

        @Override
        public ListProviderRoutingConfigsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListProviderRoutingConfigsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListProviderRoutingConfigsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
