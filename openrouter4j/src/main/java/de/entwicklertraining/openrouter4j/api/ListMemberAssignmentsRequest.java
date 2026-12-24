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
 * List all member assignments: {@code GET /guardrails/assignments/members}
 *
 * <p>List all organization member guardrail assignments for the authenticated user. A workspace-scoped management key lists only its own workspace, which `workspace_id` defaults to; naming another workspace returns 403. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListMemberAssignmentsRequest extends OpenRouterRequest<ListMemberAssignmentsResponse> {

    private final String url;

    private ListMemberAssignmentsRequest(Builder b) {
        super(b);
        this.url = "/guardrails/assignments/members" + b.query;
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
    public ListMemberAssignmentsResponse createResponse(String responseBody) {
        return new ListMemberAssignmentsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListMemberAssignmentsRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code offset}. Number of records to skip for pagination */
        public Builder offset(Long value) {
            query.put("offset", value);
            return this;
        }

        /** Query parameter {@code offset}. Number of records to skip for pagination */
        public Builder offset(long value) {
            query.put("offset", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of records to return (max 100) */
        public Builder limit(Long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of records to return (max 100) */
        public Builder limit(long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code workspace_id}. Only list assignments of guardrails in this workspace. When omitted, an organization management key lists every workspace and a workspace-scoped key lists its own workspace. A workspace-scoped key gets 403 for any other workspace. */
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
        public ListMemberAssignmentsRequest build() {

            return new ListMemberAssignmentsRequest(this);
        }

        @Override
        public ListMemberAssignmentsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListMemberAssignmentsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListMemberAssignmentsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
