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
 * Delete a model availability policy: {@code DELETE /guardrails/policies/model-availability/{id}}
 *
 * <p>Delete a model availability policy. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteModelAvailabilityPolicyRequest extends OpenRouterRequest<DeleteModelAvailabilityPolicyResponse> {

    private final String url;

    private DeleteModelAvailabilityPolicyRequest(Builder b) {
        super(b);
        this.url = "/guardrails/policies/model-availability/" + Json.segment(b.id) + b.query;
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
    public DeleteModelAvailabilityPolicyResponse createResponse(String responseBody) {
        return new DeleteModelAvailabilityPolicyResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DeleteModelAvailabilityPolicyRequest> {

        private final OpenRouterClient client;
        private final String id;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String id) {
            super(client);
            this.client = client;
            this.id = id;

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
        public DeleteModelAvailabilityPolicyRequest build() {

            return new DeleteModelAvailabilityPolicyRequest(this);
        }

        @Override
        public DeleteModelAvailabilityPolicyResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DeleteModelAvailabilityPolicyResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DeleteModelAvailabilityPolicyResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
