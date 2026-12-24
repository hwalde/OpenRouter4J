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
 * Restore a member to a SCIM group policy: {@code DELETE /guardrails/policies/assignments/scim-groups/{mapping_id}/opt-outs}
 *
 * <p>Remove a member's opt-out for one policy type, so the member receives their groups' policy again right away. The member must be in the mapping's group and the mapping must set a policy of that type. For Custom keys, requires `scim:read` and `guardrails:write`. Enterprise private beta feature. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteScimGroupPolicyOptOutRequest extends OpenRouterRequest<DeleteScimGroupPolicyOptOutResponse> {

    private final String url;

    private DeleteScimGroupPolicyOptOutRequest(Builder b) {
        super(b);
        this.url = "/guardrails/policies/assignments/scim-groups/" + Json.segment(b.mappingId) + "/opt-outs" + b.query;
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "DELETE";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public DeleteScimGroupPolicyOptOutResponse createResponse(String responseBody) {
        return new DeleteScimGroupPolicyOptOutResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String mappingId) {
        return new Builder(client, mappingId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DeleteScimGroupPolicyOptOutRequest> {

        private final OpenRouterClient client;
        private final String mappingId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String mappingId) {
            super(client);
            this.client = client;
            this.mappingId = mappingId;

        }

        /** Query parameter {@code user_id}.  */
        public Builder userId(String value) {
            query.put("user_id", value);
            return this;
        }

        /** Query parameter {@code policy_type}.  */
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
        public DeleteScimGroupPolicyOptOutRequest build() {

            query.require("user_id");

            query.require("policy_type");

            return new DeleteScimGroupPolicyOptOutRequest(this);
        }

        @Override
        public DeleteScimGroupPolicyOptOutResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DeleteScimGroupPolicyOptOutResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DeleteScimGroupPolicyOptOutResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
