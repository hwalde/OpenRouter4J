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
 * Get a workspace provider routing configuration: {@code GET /routing/provider-configs/{workspace_id}}
 *
 * <p>Get the saved routing configuration for a workspace. The response includes provider order, traffic splits, request override rules, and catalog warnings. Enterprise private beta feature. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetProviderRoutingConfigRequest extends OpenRouterRequest<GetProviderRoutingConfigResponse> {

    private final String url;

    private GetProviderRoutingConfigRequest(Builder b) {
        super(b);
        this.url = "/routing/provider-configs/" + Json.segment(b.workspaceId) + b.query;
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
    public GetProviderRoutingConfigResponse createResponse(String responseBody) {
        return new GetProviderRoutingConfigResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String workspaceId) {
        return new Builder(client, workspaceId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetProviderRoutingConfigRequest> {

        private final OpenRouterClient client;
        private final String workspaceId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String workspaceId) {
            super(client);
            this.client = client;
            this.workspaceId = workspaceId;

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
        public GetProviderRoutingConfigRequest build() {

            return new GetProviderRoutingConfigRequest(this);
        }

        @Override
        public GetProviderRoutingConfigResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetProviderRoutingConfigResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetProviderRoutingConfigResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
