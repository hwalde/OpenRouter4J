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
 * Change an API key policy assignment: {@code PUT /guardrails/policies/assignments/api-keys/{hash}}
 *
 * <p>Assign or unassign one policy for an API key. Fails with 409 when `expected_assignment` no longer matches the stored state. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChangeApiKeyPolicyAssignmentRequest extends OpenRouterRequest<ChangeApiKeyPolicyAssignmentResponse> {

    private final String url;
    private final String body;

    private ChangeApiKeyPolicyAssignmentRequest(Builder b) {
        super(b);
        this.url = "/guardrails/policies/assignments/api-keys/" + Json.segment(b.hash) + b.query;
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
    public ChangeApiKeyPolicyAssignmentResponse createResponse(String responseBody) {
        return new ChangeApiKeyPolicyAssignmentResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String hash) {
        return new Builder(client, hash);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ChangeApiKeyPolicyAssignmentRequest> {

        private final OpenRouterClient client;
        private final String hash;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String hash) {
            super(client);
            this.client = client;
            this.hash = hash;

        }

        /** Sets {@code assigned}. `true` assigns the policy to the subject, `false` removes it */
        public Builder assigned(Boolean value) {
            Json.put(json, "assigned", value);
            return this;
        }

        /** Sets {@code assigned}. `true` assigns the policy to the subject, `false` removes it */
        public Builder assigned(boolean value) {
            Json.put(json, "assigned", value);
            return this;
        }

        /** Sets {@code expected_assignment}. The assignment state last read for the subject. The request fails with 409 if it changed since. */
        public Builder expectedAssignment(GuardrailPolicyAssignmentState value) {
            Json.put(json, "expected_assignment", value);
            return this;
        }

        /** Sets {@code expected_assignment}. The assignment state last read for the subject. The request fails with 409 if it changed since. */
        public Builder expectedAssignment(UnaryOperator<GuardrailPolicyAssignmentState.Builder> spec) {
            Json.put(json, "expected_assignment", spec.apply(GuardrailPolicyAssignmentState.builder()).build());
            return this;
        }

        /** Sets {@code policy_id}. Policy ID */
        public Builder policyId(String value) {
            Json.put(json, "policy_id", value);
            return this;
        }

        /** Sets {@code policy_type}. Policy type the assignment is read or changed for. `rate_limit` requires capacity policy access, which is included with the Enterprise plan. */
        public Builder policyType(String value) {
            Json.put(json, "policy_type", value);
            return this;
        }

        /** Sets {@code workspace_id}. Workspace the policy belongs to. Required for an organization management key; a workspace-scoped key defaults to its own workspace and gets 403 for any other. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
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
        public ChangeApiKeyPolicyAssignmentRequest build() {
            if (whole == null) {

                Json.require(json, "assigned");

                Json.require(json, "expected_assignment");

                Json.require(json, "policy_id");

                Json.require(json, "policy_type");

            }

            return new ChangeApiKeyPolicyAssignmentRequest(this);
        }

        @Override
        public ChangeApiKeyPolicyAssignmentResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ChangeApiKeyPolicyAssignmentResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ChangeApiKeyPolicyAssignmentResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
