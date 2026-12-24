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
 * Delete a workspace provider routing configuration: {@code DELETE /routing/provider-configs/{workspace_id}}
 *
 * <p>Delete the saved routing configuration for a workspace to restore default OpenRouter routing. Send updated_at as a query parameter to enforce optimistic concurrency. On restricted (HIPAA) workspaces, DELETE works only for configurations without request_overrides. If a restricted configuration contains request_overrides, clear provider lists in the workspace dashboard instead. Enterprise private beta feature. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteProviderRoutingConfigRequest extends OpenRouterRequest<DeleteProviderRoutingConfigResponse> {

    private final String url;

    private DeleteProviderRoutingConfigRequest(Builder b) {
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
        return "DELETE";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public DeleteProviderRoutingConfigResponse createResponse(String responseBody) {
        return new DeleteProviderRoutingConfigResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String workspaceId) {
        return new Builder(client, workspaceId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DeleteProviderRoutingConfigRequest> {

        private final OpenRouterClient client;
        private final String workspaceId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String workspaceId) {
            super(client);
            this.client = client;
            this.workspaceId = workspaceId;

        }

        /** Query parameter {@code updated_at}. Optional concurrency timestamp from a prior read. When sent, the delete returns 409 Conflict if the stored configuration changed. */
        public Builder updatedAt(String value) {
            query.put("updated_at", value);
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
        public DeleteProviderRoutingConfigRequest build() {

            return new DeleteProviderRoutingConfigRequest(this);
        }

        @Override
        public DeleteProviderRoutingConfigResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DeleteProviderRoutingConfigResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DeleteProviderRoutingConfigResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
