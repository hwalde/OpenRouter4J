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
 * Get a SCIM group policy assignment: {@code GET /guardrails/policies/assignments/scim-groups/{mapping_id}}
 *
 * <p>Get the guardrail policies attached to one SCIM group mapping. For Custom keys, requires `scim:read` and `guardrails:read`. Enterprise private beta feature. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetScimGroupPolicyAssignmentRequest extends OpenRouterRequest<GetScimGroupPolicyAssignmentResponse> {

    private final String url;

    private GetScimGroupPolicyAssignmentRequest(Builder b) {
        super(b);
        this.url = "/guardrails/policies/assignments/scim-groups/" + Json.segment(b.mappingId) + b.query;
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
    public GetScimGroupPolicyAssignmentResponse createResponse(String responseBody) {
        return new GetScimGroupPolicyAssignmentResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String mappingId) {
        return new Builder(client, mappingId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetScimGroupPolicyAssignmentRequest> {

        private final OpenRouterClient client;
        private final String mappingId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String mappingId) {
            super(client);
            this.client = client;
            this.mappingId = mappingId;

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
        public GetScimGroupPolicyAssignmentRequest build() {

            return new GetScimGroupPolicyAssignmentRequest(this);
        }

        @Override
        public GetScimGroupPolicyAssignmentResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetScimGroupPolicyAssignmentResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetScimGroupPolicyAssignmentResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
