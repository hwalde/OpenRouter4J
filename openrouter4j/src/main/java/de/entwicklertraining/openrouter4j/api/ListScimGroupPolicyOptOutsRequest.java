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
 * List opt-outs from a SCIM group policy assignment: {@code GET /guardrails/policies/assignments/scim-groups/{mapping_id}/opt-outs}
 *
 * <p>List the group's members who opted out of a guardrail policy this mapping sets, per policy type. Opted-out members keep their own assignment (or none) instead of the group policy. For Custom keys, requires `scim:read` and `guardrails:read`. Enterprise private beta feature. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListScimGroupPolicyOptOutsRequest extends OpenRouterRequest<ListScimGroupPolicyOptOutsResponse> {

    private final String url;

    private ListScimGroupPolicyOptOutsRequest(Builder b) {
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
        return "GET";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public ListScimGroupPolicyOptOutsResponse createResponse(String responseBody) {
        return new ListScimGroupPolicyOptOutsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String mappingId) {
        return new Builder(client, mappingId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListScimGroupPolicyOptOutsRequest> {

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
        public ListScimGroupPolicyOptOutsRequest build() {

            return new ListScimGroupPolicyOptOutsRequest(this);
        }

        @Override
        public ListScimGroupPolicyOptOutsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListScimGroupPolicyOptOutsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListScimGroupPolicyOptOutsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
