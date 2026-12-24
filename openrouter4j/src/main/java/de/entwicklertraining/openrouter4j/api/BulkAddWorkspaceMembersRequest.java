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
 * Bulk add members to a workspace: {@code POST /workspaces/{id}/members/add}
 *
 * <p>Add multiple organization members to a workspace. New members are assigned the workspace role that matches their organization role. Users who are already members of the workspace keep their current role and are not included in the response. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BulkAddWorkspaceMembersRequest extends OpenRouterRequest<BulkAddWorkspaceMembersResponse> {

    private final String url;
    private final String body;

    private BulkAddWorkspaceMembersRequest(Builder b) {
        super(b);
        this.url = "/workspaces/" + Json.segment(b.id) + "/members/add" + b.query;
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
        return "POST";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public BulkAddWorkspaceMembersResponse createResponse(String responseBody) {
        return new BulkAddWorkspaceMembersResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, BulkAddWorkspaceMembersRequest> {

        private final OpenRouterClient client;
        private final String id;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String id) {
            super(client);
            this.client = client;
            this.id = id;

        }

        /** Sets {@code user_ids}. List of user IDs to add to the workspace. New members are assigned the workspace role that matches their organization role; users already in the workspace keep their current role. */
        public Builder userIds(List<String> value) {
            Json.put(json, "user_ids", value);
            return this;
        }

        /** Sets {@code user_ids}. List of user IDs to add to the workspace. New members are assigned the workspace role that matches their organization role; users already in the workspace keep their current role. */
        public Builder userIds(String... values) {
            Json.put(json, "user_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code user_ids}. List of user IDs to add to the workspace. New members are assigned the workspace role that matches their organization role; users already in the workspace keep their current role. */
        public Builder addUserId(String value) {
            Json.add(json, "user_ids", value);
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
        public BulkAddWorkspaceMembersRequest build() {
            if (whole == null) {

                Json.require(json, "user_ids");

            }

            return new BulkAddWorkspaceMembersRequest(this);
        }

        @Override
        public BulkAddWorkspaceMembersResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public BulkAddWorkspaceMembersResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public BulkAddWorkspaceMembersResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
