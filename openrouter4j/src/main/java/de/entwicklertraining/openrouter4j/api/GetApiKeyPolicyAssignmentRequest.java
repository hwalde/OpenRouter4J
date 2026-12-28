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
 * Get an API key policy assignment: {@code GET /guardrails/policies/assignments/api-keys/{hash}}
 *
 * <p>Get the policies of one type that apply to an API key in a workspace. Requires a management key with write access. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetApiKeyPolicyAssignmentRequest extends OpenRouterRequest<GetApiKeyPolicyAssignmentResponse> {

    private final String url;

    private GetApiKeyPolicyAssignmentRequest(Builder b) {
        super(b);
        this.url = "/guardrails/policies/assignments/api-keys/" + Json.segment(b.hash) + b.query;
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
    public GetApiKeyPolicyAssignmentResponse createResponse(String responseBody) {
        return new GetApiKeyPolicyAssignmentResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String hash) {
        return new Builder(client, hash);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetApiKeyPolicyAssignmentRequest> {

        private final OpenRouterClient client;
        private final String hash;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String hash) {
            super(client);
            this.client = client;
            this.hash = hash;

        }

        /** Query parameter {@code workspace_id}. Workspace the policy belongs to. Required for an organization management key; a workspace-scoped key defaults to its own workspace and gets 403 for any other. */
        public Builder workspaceId(String value) {
            query.put("workspace_id", value);
            return this;
        }

        /** Query parameter {@code policy_type}. Policy type the assignment is read or changed for. `rate_limit` requires capacity policy access, which is included with the Enterprise plan. */
        public Builder policyType(String value) {
            query.put("policy_type", value);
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
        public GetApiKeyPolicyAssignmentRequest build() {

            query.require("policy_type");

            return new GetApiKeyPolicyAssignmentRequest(this);
        }

        @Override
        public GetApiKeyPolicyAssignmentResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetApiKeyPolicyAssignmentResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetApiKeyPolicyAssignmentResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
