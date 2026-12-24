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
 * List model availability policies: {@code GET /guardrails/policies/model-availability}
 *
 * <p>List the model availability policies in a workspace. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListModelAvailabilityPoliciesRequest extends OpenRouterRequest<ListModelAvailabilityPoliciesResponse> {

    private final String url;

    private ListModelAvailabilityPoliciesRequest(Builder b) {
        super(b);
        this.url = "/guardrails/policies/model-availability" + b.query;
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
    public ListModelAvailabilityPoliciesResponse createResponse(String responseBody) {
        return new ListModelAvailabilityPoliciesResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListModelAvailabilityPoliciesRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code offset}. Number of records to skip for pagination. When both offset and limit are omitted, the full list is returned */
        public Builder offset(Long value) {
            query.put("offset", value);
            return this;
        }

        /** Query parameter {@code offset}. Number of records to skip for pagination. When both offset and limit are omitted, the full list is returned */
        public Builder offset(long value) {
            query.put("offset", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of records to return (max 100). When both offset and limit are omitted, the full list is returned */
        public Builder limit(Long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of records to return (max 100). When both offset and limit are omitted, the full list is returned */
        public Builder limit(long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code workspace_id}. Workspace the policy belongs to. Required for an organization management key; a workspace-scoped key defaults to its own workspace and gets 403 for any other. */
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
        public ListModelAvailabilityPoliciesRequest build() {

            return new ListModelAvailabilityPoliciesRequest(this);
        }

        @Override
        public ListModelAvailabilityPoliciesResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListModelAvailabilityPoliciesResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListModelAvailabilityPoliciesResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
