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
 * Create or update a workspace budget: {@code PUT /workspaces/{workspace_ref}/budgets/{interval}}
 *
 * <p>Create or update the budget for a given interval. Budget limits must strictly decrease as the interval narrows (lifetime &gt; monthly &gt; weekly &gt; daily). Requires an organization-scoped management key with both budgets:view and budgets:update. The optional `include_byok_in_budgets` flag is a workspace-wide setting: when provided it applies to every budget interval for the workspace, not just the interval in this request. Note that a change made here is applied to budget enforcement immediately, but an already-open workspace settings page in the web dashboard may keep showing the previous value until it is reloaded. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpsertWorkspaceBudgetRequest extends OpenRouterRequest<UpsertWorkspaceBudgetResponse> {

    private final String url;
    private final String body;

    private UpsertWorkspaceBudgetRequest(Builder b) {
        super(b);
        this.url = "/workspaces/" + Json.segment(b.workspaceRef) + "/budgets/" + Json.segment(b.interval) + b.query;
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
        return "PUT";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public UpsertWorkspaceBudgetResponse createResponse(String responseBody) {
        return new UpsertWorkspaceBudgetResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String workspaceRef, String interval) {
        return new Builder(client, workspaceRef, interval);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpsertWorkspaceBudgetRequest> {

        private final OpenRouterClient client;
        private final String workspaceRef;
        private final String interval;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String workspaceRef, String interval) {
            super(client);
            this.client = client;
            this.workspaceRef = workspaceRef;
            this.interval = interval;

        }

        /** Sets {@code include_byok_in_budgets}. Whether to include BYOK (bring-your-own-key) spend when enforcing the workspace's budgets. This is a workspace-wide setting: it applies to every budget interval (daily, weekly, monthly, and lifetime), not just the interval being upserted in this request. Omit to leave the current setting unchanged. */
        public Builder includeByokInBudgets(Boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets {@code include_byok_in_budgets}. Whether to include BYOK (bring-your-own-key) spend when enforcing the workspace's budgets. This is a workspace-wide setting: it applies to every budget interval (daily, weekly, monthly, and lifetime), not just the interval being upserted in this request. Omit to leave the current setting unchanged. */
        public Builder includeByokInBudgets(boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets {@code limit_usd}. Spending limit in USD. Must be at least 0.000001 and less than 100000000. */
        public Builder limitUsd(Double value) {
            Json.put(json, "limit_usd", value);
            return this;
        }

        /** Sets {@code limit_usd}. Spending limit in USD. Must be at least 0.000001 and less than 100000000. */
        public Builder limitUsd(double value) {
            Json.put(json, "limit_usd", value);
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
        public UpsertWorkspaceBudgetRequest build() {
            if (whole == null) {

                Json.require(json, "limit_usd");

            }

            return new UpsertWorkspaceBudgetRequest(this);
        }

        @Override
        public UpsertWorkspaceBudgetResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpsertWorkspaceBudgetResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpsertWorkspaceBudgetResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
