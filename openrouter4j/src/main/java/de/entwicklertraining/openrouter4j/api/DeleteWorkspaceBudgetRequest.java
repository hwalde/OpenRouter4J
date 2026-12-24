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
 * Delete a workspace budget: {@code DELETE /workspaces/{workspace_ref}/budgets/{interval}}
 *
 * <p>Remove the budget for a given interval. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteWorkspaceBudgetRequest extends OpenRouterRequest<DeleteWorkspaceBudgetResponse> {

    private final String url;

    private DeleteWorkspaceBudgetRequest(Builder b) {
        super(b);
        this.url = "/workspaces/" + Json.segment(b.workspaceRef) + "/budgets/" + Json.segment(b.interval) + b.query;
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
    public DeleteWorkspaceBudgetResponse createResponse(String responseBody) {
        return new DeleteWorkspaceBudgetResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String workspaceRef, String interval) {
        return new Builder(client, workspaceRef, interval);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DeleteWorkspaceBudgetRequest> {

        private final OpenRouterClient client;
        private final String workspaceRef;
        private final String interval;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String workspaceRef, String interval) {
            super(client);
            this.client = client;
            this.workspaceRef = workspaceRef;
            this.interval = interval;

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
        public DeleteWorkspaceBudgetRequest build() {

            return new DeleteWorkspaceBudgetRequest(this);
        }

        @Override
        public DeleteWorkspaceBudgetResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DeleteWorkspaceBudgetResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DeleteWorkspaceBudgetResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
