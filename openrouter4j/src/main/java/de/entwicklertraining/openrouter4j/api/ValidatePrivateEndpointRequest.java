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
 * Validate a draft private endpoint: {@code POST /private-endpoints/{id}/validate}
 *
 * <p>Send a live test request to the draft endpoint using the given workspace's BYOK credential for its provider. A passing validation is required before activation. Failed checks return 200 with `passed: false`. Custom management keys require both `private_endpoints:write` and `byok:write`. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ValidatePrivateEndpointRequest extends OpenRouterRequest<ValidatePrivateEndpointResponse> {

    private final String url;
    private final String body;

    private ValidatePrivateEndpointRequest(Builder b) {
        super(b);
        this.url = "/private-endpoints/" + Json.segment(b.id) + "/validate" + b.query;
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
    public ValidatePrivateEndpointResponse createResponse(String responseBody) {
        return new ValidatePrivateEndpointResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ValidatePrivateEndpointRequest> {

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

        /** Sets {@code workspace_id}. Workspace whose BYOK credential is used for the live validation call. The workspace must belong to your account. */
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
        public ValidatePrivateEndpointRequest build() {
            if (whole == null) {

                Json.require(json, "workspace_id");

            }

            return new ValidatePrivateEndpointRequest(this);
        }

        @Override
        public ValidatePrivateEndpointResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ValidatePrivateEndpointResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ValidatePrivateEndpointResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
