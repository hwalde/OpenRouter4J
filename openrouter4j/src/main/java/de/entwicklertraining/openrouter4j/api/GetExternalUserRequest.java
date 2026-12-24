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
 * Get a registered external user: {@code GET /external-users/{user}}
 *
 * <p>Retrieve an active or inactive registration by its URL-encoded, caller-supplied tracking ID. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetExternalUserRequest extends OpenRouterRequest<GetExternalUserResponse> {

    private final String url;

    private GetExternalUserRequest(Builder b) {
        super(b);
        this.url = "/external-users/" + Json.segment(b.user) + b.query;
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
    public GetExternalUserResponse createResponse(String responseBody) {
        return new GetExternalUserResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String user) {
        return new Builder(client, user);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetExternalUserRequest> {

        private final OpenRouterClient client;
        private final String user;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String user) {
            super(client);
            this.client = client;
            this.user = user;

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
        public GetExternalUserRequest build() {

            return new GetExternalUserRequest(this);
        }

        @Override
        public GetExternalUserResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetExternalUserResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetExternalUserResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
