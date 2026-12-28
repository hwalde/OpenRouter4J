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
 * Update a capacity policy: {@code PUT /guardrails/policies/capacity/{id}}
 *
 * <p>Replace a capacity policy's name and config, and optionally its assignments. Requires capacity policy access, which is included with the Enterprise plan: organizations without access receive 403. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateCapacityPolicyRequest extends OpenRouterRequest<UpdateCapacityPolicyResponse> {

    private final String url;
    private final String body;

    private UpdateCapacityPolicyRequest(Builder b) {
        super(b);
        this.url = "/guardrails/policies/capacity/" + Json.segment(b.id) + b.query;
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
    public UpdateCapacityPolicyResponse createResponse(String responseBody) {
        return new UpdateCapacityPolicyResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdateCapacityPolicyRequest> {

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

        /** Sets {@code api_key_hashes}. Complete new list of assigned API keys. Send together with `member_ids`, or omit both to keep the stored assignments. */
        public Builder apiKeyHashes(List<String> value) {
            Json.put(json, "api_key_hashes", value);
            return this;
        }

        /** Sets {@code api_key_hashes}. Complete new list of assigned API keys. Send together with `member_ids`, or omit both to keep the stored assignments. */
        public Builder apiKeyHashes(String... values) {
            Json.put(json, "api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code api_key_hashes}. Complete new list of assigned API keys. Send together with `member_ids`, or omit both to keep the stored assignments. */
        public Builder addApiKeyHash(String value) {
            Json.add(json, "api_key_hashes", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(GuardrailCapacityPolicyAuthoringConfig value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(UnaryOperator<GuardrailCapacityPolicyAuthoringConfig.Builder> spec) {
            Json.put(json, "config", spec.apply(GuardrailCapacityPolicyAuthoringConfig.builder()).build());
            return this;
        }

        /** Sets {@code is_workspace_default}. Omit to keep the stored default status; `false` unsets the policy as the workspace default. */
        public Builder isWorkspaceDefault(Boolean value) {
            Json.put(json, "is_workspace_default", value);
            return this;
        }

        /** Sets {@code is_workspace_default}. Omit to keep the stored default status; `false` unsets the policy as the workspace default. */
        public Builder isWorkspaceDefault(boolean value) {
            Json.put(json, "is_workspace_default", value);
            return this;
        }

        /** Sets {@code member_ids}. Complete new list of assigned members. Send together with `api_key_hashes`, or omit both to keep the stored assignments. */
        public Builder memberIds(List<String> value) {
            Json.put(json, "member_ids", value);
            return this;
        }

        /** Sets {@code member_ids}. Complete new list of assigned members. Send together with `api_key_hashes`, or omit both to keep the stored assignments. */
        public Builder memberIds(String... values) {
            Json.put(json, "member_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code member_ids}. Complete new list of assigned members. Send together with `api_key_hashes`, or omit both to keep the stored assignments. */
        public Builder addMemberId(String value) {
            Json.add(json, "member_ids", value);
            return this;
        }

        /** Sets {@code name}. Policy name */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code opted_out_api_key_hashes}. API key hashes */
        public Builder optedOutApiKeyHashes(List<String> value) {
            Json.put(json, "opted_out_api_key_hashes", value);
            return this;
        }

        /** Sets {@code opted_out_api_key_hashes}. API key hashes */
        public Builder optedOutApiKeyHashes(String... values) {
            Json.put(json, "opted_out_api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code opted_out_api_key_hashes}. API key hashes */
        public Builder addOptedOutApiKeyHash(String value) {
            Json.add(json, "opted_out_api_key_hashes", value);
            return this;
        }

        /** Sets {@code opted_out_member_ids}. Organization member user IDs */
        public Builder optedOutMemberIds(List<String> value) {
            Json.put(json, "opted_out_member_ids", value);
            return this;
        }

        /** Sets {@code opted_out_member_ids}. Organization member user IDs */
        public Builder optedOutMemberIds(String... values) {
            Json.put(json, "opted_out_member_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code opted_out_member_ids}. Organization member user IDs */
        public Builder addOptedOutMemberId(String value) {
            Json.add(json, "opted_out_member_ids", value);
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
        public UpdateCapacityPolicyRequest build() {
            if (whole == null) {

                Json.require(json, "config");

                Json.require(json, "name");

            }

            return new UpdateCapacityPolicyRequest(this);
        }

        @Override
        public UpdateCapacityPolicyResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdateCapacityPolicyResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdateCapacityPolicyResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
