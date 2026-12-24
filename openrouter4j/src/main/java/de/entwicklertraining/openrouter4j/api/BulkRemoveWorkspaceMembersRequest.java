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
 * Bulk remove members from a workspace: {@code POST /workspaces/{id}/members/remove}
 *
 * <p>Remove multiple members from a workspace. Members with active API keys in the workspace cannot be removed. SCIM-managed members cannot be removed; changes must be made in your identity provider. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BulkRemoveWorkspaceMembersRequest extends OpenRouterRequest<BulkRemoveWorkspaceMembersResponse> {

    private final String url;
    private final String body;

    private BulkRemoveWorkspaceMembersRequest(Builder b) {
        super(b);
        this.url = "/workspaces/" + Json.segment(b.id) + "/members/remove" + b.query;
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
    public BulkRemoveWorkspaceMembersResponse createResponse(String responseBody) {
        return new BulkRemoveWorkspaceMembersResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, BulkRemoveWorkspaceMembersRequest> {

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

        /** Sets {@code user_ids}. List of user IDs to remove from the workspace */
        public Builder userIds(List<String> value) {
            Json.put(json, "user_ids", value);
            return this;
        }

        /** Sets {@code user_ids}. List of user IDs to remove from the workspace */
        public Builder userIds(String... values) {
            Json.put(json, "user_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code user_ids}. List of user IDs to remove from the workspace */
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
        public BulkRemoveWorkspaceMembersRequest build() {
            if (whole == null) {

                Json.require(json, "user_ids");

            }

            return new BulkRemoveWorkspaceMembersRequest(this);
        }

        @Override
        public BulkRemoveWorkspaceMembersResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public BulkRemoveWorkspaceMembersResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public BulkRemoveWorkspaceMembersResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
