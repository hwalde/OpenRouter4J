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
 * List API keys: {@code GET /keys}
 *
 * <p>List all API keys for the authenticated user. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListKeysRequest extends OpenRouterRequest<ListKeysResponse> {

    private final String url;

    private ListKeysRequest(Builder b) {
        super(b);
        this.url = "/keys" + b.query;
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
    public ListKeysResponse createResponse(String responseBody) {
        return new ListKeysResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListKeysRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code include_disabled}. Whether to include disabled API keys in the response */
        public Builder includeDisabled(Boolean value) {
            query.put("include_disabled", value);
            return this;
        }

        /** Query parameter {@code include_disabled}. Whether to include disabled API keys in the response */
        public Builder includeDisabled(boolean value) {
            query.put("include_disabled", value);
            return this;
        }

        /** Query parameter {@code include_expired}. Whether to include expired API keys in the response. Expired keys are excluded by default and returned only when this is true. */
        public Builder includeExpired(Boolean value) {
            query.put("include_expired", value);
            return this;
        }

        /** Query parameter {@code include_expired}. Whether to include expired API keys in the response. Expired keys are excluded by default and returned only when this is true. */
        public Builder includeExpired(boolean value) {
            query.put("include_expired", value);
            return this;
        }

        /** Query parameter {@code offset}. Number of API keys to skip for pagination */
        public Builder offset(Long value) {
            query.put("offset", value);
            return this;
        }

        /** Query parameter {@code offset}. Number of API keys to skip for pagination */
        public Builder offset(long value) {
            query.put("offset", value);
            return this;
        }

        /** Query parameter {@code workspace_id}. Filter API keys by workspace ID. By default an organization-scoped management key gets the default workspace; a workspace-scoped management key always gets its own workspace and cannot list another. */
        public Builder workspaceId(String value) {
            query.put("workspace_id", value);
            return this;
        }

        /** Query parameter {@code tag}. Only return API keys with this tag: `team` matches the tag key with any value, `team:billing` that exact value (case-insensitive). */
        public Builder tag(String value) {
            query.put("tag", value);
            return this;
        }

        /** Query parameter {@code creator_user_id}. Only return API keys created by this user ID (the `creator_user_id` on each key). Requires a management key that can view key creators. */
        public Builder creatorUserId(String value) {
            query.put("creator_user_id", value);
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
        public ListKeysRequest build() {

            return new ListKeysRequest(this);
        }

        @Override
        public ListKeysResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListKeysResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListKeysResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
