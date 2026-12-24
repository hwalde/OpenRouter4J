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
 * Create a model availability policy: {@code POST /guardrails/policies/model-availability}
 *
 * <p>Create a model availability policy in a workspace. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateModelAvailabilityPolicyRequest extends OpenRouterRequest<CreateModelAvailabilityPolicyResponse> {

    private final String url;
    private final String body;

    private CreateModelAvailabilityPolicyRequest(Builder b) {
        super(b);
        this.url = "/guardrails/policies/model-availability" + b.query;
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
    public CreateModelAvailabilityPolicyResponse createResponse(String responseBody) {
        return new CreateModelAvailabilityPolicyResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateModelAvailabilityPolicyRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

            json.put("policy_type", "model_availability");

        }

        /** Sets {@code api_key_hashes}. API key hashes */
        public Builder apiKeyHashes(List<String> value) {
            Json.put(json, "api_key_hashes", value);
            return this;
        }

        /** Sets {@code api_key_hashes}. API key hashes */
        public Builder apiKeyHashes(String... values) {
            Json.put(json, "api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code api_key_hashes}. API key hashes */
        public Builder addApiKeyHash(String value) {
            Json.add(json, "api_key_hashes", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(GuardrailModelAvailabilityPolicyAuthoringConfig value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(UnaryOperator<GuardrailModelAvailabilityPolicyAuthoringConfig.Builder> spec) {
            Json.put(json, "config", spec.apply(GuardrailModelAvailabilityPolicyAuthoringConfig.builder()).build());
            return this;
        }

        /** Sets {@code is_workspace_default}. Make this the workspace default for its policy type. Defaults to `false`. */
        public Builder isWorkspaceDefault(Boolean value) {
            Json.put(json, "is_workspace_default", value);
            return this;
        }

        /** Sets {@code is_workspace_default}. Make this the workspace default for its policy type. Defaults to `false`. */
        public Builder isWorkspaceDefault(boolean value) {
            Json.put(json, "is_workspace_default", value);
            return this;
        }

        /** Sets {@code member_ids}. Organization member user IDs */
        public Builder memberIds(List<String> value) {
            Json.put(json, "member_ids", value);
            return this;
        }

        /** Sets {@code member_ids}. Organization member user IDs */
        public Builder memberIds(String... values) {
            Json.put(json, "member_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code member_ids}. Organization member user IDs */
        public Builder addMemberId(String value) {
            Json.add(json, "member_ids", value);
            return this;
        }

        /** Sets {@code move_existing_assignments}. When creating a new workspace default, also move the replaced default policy's explicit member and API key assignments onto this policy. Defaults to `false`. */
        public Builder moveExistingAssignments(Boolean value) {
            Json.put(json, "move_existing_assignments", value);
            return this;
        }

        /** Sets {@code move_existing_assignments}. When creating a new workspace default, also move the replaced default policy's explicit member and API key assignments onto this policy. Defaults to `false`. */
        public Builder moveExistingAssignments(boolean value) {
            Json.put(json, "move_existing_assignments", value);
            return this;
        }

        /** Sets {@code name}. Policy name */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code opted_out_api_key_hashes}. API keys that should not inherit the policy when it is the workspace default */
        public Builder optedOutApiKeyHashes(List<String> value) {
            Json.put(json, "opted_out_api_key_hashes", value);
            return this;
        }

        /** Sets {@code opted_out_api_key_hashes}. API keys that should not inherit the policy when it is the workspace default */
        public Builder optedOutApiKeyHashes(String... values) {
            Json.put(json, "opted_out_api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code opted_out_api_key_hashes}. API keys that should not inherit the policy when it is the workspace default */
        public Builder addOptedOutApiKeyHash(String value) {
            Json.add(json, "opted_out_api_key_hashes", value);
            return this;
        }

        /** Sets {@code opted_out_member_ids}. Members that should not inherit the policy when it is the workspace default */
        public Builder optedOutMemberIds(List<String> value) {
            Json.put(json, "opted_out_member_ids", value);
            return this;
        }

        /** Sets {@code opted_out_member_ids}. Members that should not inherit the policy when it is the workspace default */
        public Builder optedOutMemberIds(String... values) {
            Json.put(json, "opted_out_member_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code opted_out_member_ids}. Members that should not inherit the policy when it is the workspace default */
        public Builder addOptedOutMemberId(String value) {
            Json.add(json, "opted_out_member_ids", value);
            return this;
        }

        /** Sets {@code policy_type}.  */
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
        public CreateModelAvailabilityPolicyRequest build() {
            if (whole == null) {

                Json.require(json, "config");

                Json.require(json, "name");

                Json.require(json, "policy_type");

            }

            return new CreateModelAvailabilityPolicyRequest(this);
        }

        @Override
        public CreateModelAvailabilityPolicyResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateModelAvailabilityPolicyResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateModelAvailabilityPolicyResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
