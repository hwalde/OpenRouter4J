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
 * Update a SCIM group policy assignment: {@code PATCH /guardrails/policies/assignments/scim-groups/{mapping_id}}
 *
 * <p>Attach or remove guardrail policies on one SCIM group mapping, then update its members' policies. Every type in the request is applied, or none is. For Custom keys, requires `scim:read` and `guardrails:write`. Enterprise private beta feature. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateScimGroupPolicyAssignmentRequest extends OpenRouterRequest<UpdateScimGroupPolicyAssignmentResponse> {

    private final String url;
    private final String body;

    private UpdateScimGroupPolicyAssignmentRequest(Builder b) {
        super(b);
        this.url = "/guardrails/policies/assignments/scim-groups/" + Json.segment(b.mappingId) + b.query;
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
        return "PATCH";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public UpdateScimGroupPolicyAssignmentResponse createResponse(String responseBody) {
        return new UpdateScimGroupPolicyAssignmentResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String mappingId) {
        return new Builder(client, mappingId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdateScimGroupPolicyAssignmentRequest> {

        private final OpenRouterClient client;
        private final String mappingId;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String mappingId) {
            super(client);
            this.client = client;
            this.mappingId = mappingId;

        }

        /** Sets {@code budget}.  */
        public Builder budget(String value) {
            Json.put(json, "budget", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code budget}. */
        public Builder budgetNull() {
            json.put("budget", JSONObject.NULL);
            return this;
        }

        /** Sets {@code model_availability}.  */
        public Builder modelAvailability(String value) {
            Json.put(json, "model_availability", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code model_availability}. */
        public Builder modelAvailabilityNull() {
            json.put("model_availability", JSONObject.NULL);
            return this;
        }

        /** Sets {@code moderation}.  */
        public Builder moderation(String value) {
            Json.put(json, "moderation", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code moderation}. */
        public Builder moderationNull() {
            json.put("moderation", JSONObject.NULL);
            return this;
        }

        /** Sets {@code rate_limit}.  */
        public Builder rateLimit(String value) {
            Json.put(json, "rate_limit", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code rate_limit}. */
        public Builder rateLimitNull() {
            json.put("rate_limit", JSONObject.NULL);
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
        public UpdateScimGroupPolicyAssignmentRequest build() {
            if (whole == null) {

            }

            return new UpdateScimGroupPolicyAssignmentRequest(this);
        }

        @Override
        public UpdateScimGroupPolicyAssignmentResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdateScimGroupPolicyAssignmentResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdateScimGroupPolicyAssignmentResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
