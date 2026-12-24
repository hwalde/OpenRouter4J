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
 * Bulk unassign members from a guardrail: {@code POST /guardrails/{id}/assignments/members/remove}
 *
 * <p>Unassign multiple organization members from a specific guardrail. Requires an organization-scoped management key; workspace-scoped management keys return 403. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BulkUnassignMembersFromGuardrailRequest extends OpenRouterRequest<BulkUnassignMembersFromGuardrailResponse> {

    private final String url;
    private final String body;

    private BulkUnassignMembersFromGuardrailRequest(Builder b) {
        super(b);
        this.url = "/guardrails/" + Json.segment(b.id) + "/assignments/members/remove" + b.query;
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
    public BulkUnassignMembersFromGuardrailResponse createResponse(String responseBody) {
        return new BulkUnassignMembersFromGuardrailResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, BulkUnassignMembersFromGuardrailRequest> {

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

        /** Sets {@code member_user_ids}. Array of member user IDs to unassign from the guardrail */
        public Builder memberUserIds(List<String> value) {
            Json.put(json, "member_user_ids", value);
            return this;
        }

        /** Sets {@code member_user_ids}. Array of member user IDs to unassign from the guardrail */
        public Builder memberUserIds(String... values) {
            Json.put(json, "member_user_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code member_user_ids}. Array of member user IDs to unassign from the guardrail */
        public Builder addMemberUserId(String value) {
            Json.add(json, "member_user_ids", value);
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
        public BulkUnassignMembersFromGuardrailRequest build() {
            if (whole == null) {

                Json.require(json, "member_user_ids");

            }

            return new BulkUnassignMembersFromGuardrailRequest(this);
        }

        @Override
        public BulkUnassignMembersFromGuardrailResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public BulkUnassignMembersFromGuardrailResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public BulkUnassignMembersFromGuardrailResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
