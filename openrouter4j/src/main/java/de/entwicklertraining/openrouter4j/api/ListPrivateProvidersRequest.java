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
 * List private providers: {@code GET /private-providers}
 *
 * <p>List the organization's private providers. Requires the private endpoints entitlement. [Management key](/docs/guides/overview/auth/management-api-keys) required. A key without access can get 404 instead of 401 or 403 (seen live, 2027-01).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListPrivateProvidersRequest extends OpenRouterRequest<ListPrivateProvidersResponse> {

    private final String url;

    private ListPrivateProvidersRequest(Builder b) {
        super(b);
        this.url = "/private-providers" + b.query;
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
    public ListPrivateProvidersResponse createResponse(String responseBody) {
        return new ListPrivateProvidersResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListPrivateProvidersRequest> {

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
        public ListPrivateProvidersRequest build() {

            return new ListPrivateProvidersRequest(this);
        }

        @Override
        public ListPrivateProvidersResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListPrivateProvidersResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListPrivateProvidersResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
