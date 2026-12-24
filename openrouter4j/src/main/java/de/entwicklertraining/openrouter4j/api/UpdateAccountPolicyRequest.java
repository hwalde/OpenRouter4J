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
 * Update a workspace-wide policy: {@code PUT /guardrails/policies/account/{id}}
 *
 * <p>Replace a workspace-wide policy and its workspace coverage. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateAccountPolicyRequest extends OpenRouterRequest<UpdateAccountPolicyResponse> {

    private final String url;
    private final String body;

    private UpdateAccountPolicyRequest(Builder b) {
        super(b);
        this.url = "/guardrails/policies/account/" + Json.segment(b.id) + b.query;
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
    public UpdateAccountPolicyResponse createResponse(String responseBody) {
        return new UpdateAccountPolicyResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdateAccountPolicyRequest> {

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

        /** Sets the whole request body, for example one of the forms the specification allows. */
        public Builder body(AccountGuardrailPolicyRequest value) {
            this.whole = Json.wire(value);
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
        public UpdateAccountPolicyRequest build() {
            if (whole == null) {

            }

            return new UpdateAccountPolicyRequest(this);
        }

        @Override
        public UpdateAccountPolicyResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdateAccountPolicyResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdateAccountPolicyResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
