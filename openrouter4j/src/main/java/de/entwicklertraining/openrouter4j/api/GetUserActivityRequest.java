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
 * Get user activity grouped by endpoint: {@code GET /activity}
 *
 * <p>Returns user activity data grouped by endpoint for the last 30 (completed) UTC days. Pass `workspace_id` to scope the response to a single workspace. Pass `group_by=workspace` to split each row per workspace and include `workspace_id` on every item; by default rows are aggregated across workspaces and `workspace_id` is not returned. Activity recorded before workspace resolution existed is permanently attributed to the account default workspace (no backfill is possible). A workspace-scoped management key needs `activity:read` (or Read only / Read/write access) on its own workspace and reads only that workspace: an omitted `workspace_id` defaults to it, a `workspace_id` naming any other workspace returns 403, `api_key_hash` and `user_id` resolve only keys and members of that workspace, and legacy activity with no workspace is excluded (including for the default workspace). For Custom keys, `api_key_hash` also requires `api_keys:read` and does not resolve deleted keys, and organization-scoped Custom keys supplying `workspace_id` also require `workspace:read`. For `user_id`, non-default workspace-scoped Custom keys require `workspace_members:read` (whether or not `workspace_id` is passed), default-workspace Custom keys cannot use `user_id`, and organization-scoped Custom keys require `org_members:read` even when filtering by `workspace_id`. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetUserActivityRequest extends OpenRouterRequest<GetUserActivityResponse> {

    private final String url;

    private GetUserActivityRequest(Builder b) {
        super(b);
        this.url = "/activity" + b.query;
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
    public GetUserActivityResponse createResponse(String responseBody) {
        return new GetUserActivityResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetUserActivityRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code date}. Filter by a single UTC date in the last 30 days (YYYY-MM-DD format). */
        public Builder date(String value) {
            query.put("date", value);
            return this;
        }

        /** Query parameter {@code api_key_hash}. Filter by API key hash (SHA-256 hex string, as returned by the keys API). */
        public Builder apiKeyHash(String value) {
            query.put("api_key_hash", value);
            return this;
        }

        /** Query parameter {@code user_id}. Filter by org member user ID. Only applicable for organization accounts. */
        public Builder userId(String value) {
            query.put("user_id", value);
            return this;
        }

        /** Query parameter {@code group_by}. Set to 'workspace' to split each row per workspace and include `workspace_id` on every item. Omitted by default, in which case rows are aggregated across workspaces (by date, model, and endpoint) and `workspace_id` is not returned — preserving the historical response shape. */
        public Builder groupBy(String value) {
            query.put("group_by", value);
            return this;
        }

        /** Query parameter {@code workspace_id}. Filter by workspace ID (UUID). Returns only activity attributed to that workspace. The workspace must belong to the authenticated account. */
        public Builder workspaceId(String value) {
            query.put("workspace_id", value);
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
        public GetUserActivityRequest build() {

            return new GetUserActivityRequest(this);
        }

        @Override
        public GetUserActivityResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetUserActivityResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetUserActivityResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
