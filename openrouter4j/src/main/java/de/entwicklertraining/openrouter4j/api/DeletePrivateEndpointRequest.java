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
 * Delete a private endpoint: {@code DELETE /private-endpoints/{id}}
 *
 * <p>Delete a private endpoint and stop routing to it. Pass `draft_only=true` to refuse (409) when the endpoint has been activated. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeletePrivateEndpointRequest extends OpenRouterRequest<DeletePrivateEndpointResponse> {

    private final String url;

    private DeletePrivateEndpointRequest(Builder b) {
        super(b);
        this.url = "/private-endpoints/" + Json.segment(b.id) + b.query;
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
    public DeletePrivateEndpointResponse createResponse(String responseBody) {
        return new DeletePrivateEndpointResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DeletePrivateEndpointRequest> {

        private final OpenRouterClient client;
        private final String id;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String id) {
            super(client);
            this.client = client;
            this.id = id;

        }

        /** Query parameter {@code draft_only}. When `true`, only delete the endpoint if it is still a draft (409 otherwise). */
        public Builder draftOnly(String value) {
            query.put("draft_only", value);
            return this;
        }

        /** Query parameter {@code draft_only}. When `true`, only delete the endpoint if it is still a draft (409 otherwise). */
        public Builder draftOnly(boolean value) {
            query.put("draft_only", value);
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

        @Override
        public DeletePrivateEndpointRequest build() {

            return new DeletePrivateEndpointRequest(this);
        }

        @Override
        public DeletePrivateEndpointResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DeletePrivateEndpointResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DeletePrivateEndpointResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
