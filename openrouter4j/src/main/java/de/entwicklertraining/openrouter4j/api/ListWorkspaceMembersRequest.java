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
 * List workspace members: {@code GET /workspaces/{id}/members}
 *
 * <p>List all members of a workspace. Returns paginated results. For the default workspace, returns all organization members (implicit membership). [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListWorkspaceMembersRequest extends OpenRouterRequest<ListWorkspaceMembersResponse> {

    private final String url;

    private ListWorkspaceMembersRequest(Builder b) {
        super(b);
        this.url = "/workspaces/" + Json.segment(b.id) + "/members" + b.query;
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
    public ListWorkspaceMembersResponse createResponse(String responseBody) {
        return new ListWorkspaceMembersResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListWorkspaceMembersRequest> {

        private final OpenRouterClient client;
        private final String id;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String id) {
            super(client);
            this.client = client;
            this.id = id;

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
        public ListWorkspaceMembersRequest build() {

            return new ListWorkspaceMembersRequest(this);
        }

        @Override
        public ListWorkspaceMembersResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListWorkspaceMembersResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListWorkspaceMembersResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
