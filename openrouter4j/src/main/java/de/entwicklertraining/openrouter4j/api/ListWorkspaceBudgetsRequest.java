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
 * List workspace budgets: {@code GET /workspaces/{workspace_ref}/budgets}
 *
 * <p>List all budgets configured for a workspace. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListWorkspaceBudgetsRequest extends OpenRouterRequest<ListWorkspaceBudgetsResponse> {

    private final String url;

    private ListWorkspaceBudgetsRequest(Builder b) {
        super(b);
        this.url = "/workspaces/" + Json.segment(b.workspaceRef) + "/budgets" + b.query;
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
    public ListWorkspaceBudgetsResponse createResponse(String responseBody) {
        return new ListWorkspaceBudgetsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String workspaceRef) {
        return new Builder(client, workspaceRef);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListWorkspaceBudgetsRequest> {

        private final OpenRouterClient client;
        private final String workspaceRef;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String workspaceRef) {
            super(client);
            this.client = client;
            this.workspaceRef = workspaceRef;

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
        public ListWorkspaceBudgetsRequest build() {

            return new ListWorkspaceBudgetsRequest(this);
        }

        @Override
        public ListWorkspaceBudgetsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListWorkspaceBudgetsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListWorkspaceBudgetsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
