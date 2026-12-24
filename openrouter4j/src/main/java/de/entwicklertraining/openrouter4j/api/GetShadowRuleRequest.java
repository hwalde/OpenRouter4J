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
 * Get a shadow rule: {@code GET /routing/shadow-rules/{id}}
 *
 * <p>Get a shadow rule by its `id`. Enterprise private beta. Accounts without access receive 403. Requires an organization [management key](/docs/guides/overview/auth/management-api-keys) with `shadow_rules:read`, `private_endpoints:read` and `byok:read`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetShadowRuleRequest extends OpenRouterRequest<GetShadowRuleResponse> {

    private final String url;

    private GetShadowRuleRequest(Builder b) {
        super(b);
        this.url = "/routing/shadow-rules/" + Json.segment(b.id) + b.query;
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
    public GetShadowRuleResponse createResponse(String responseBody) {
        return new GetShadowRuleResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetShadowRuleRequest> {

        private final OpenRouterClient client;
        private final String id;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String id) {
            super(client);
            this.client = client;
            this.id = id;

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
        public GetShadowRuleRequest build() {

            return new GetShadowRuleRequest(this);
        }

        @Override
        public GetShadowRuleResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetShadowRuleResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetShadowRuleResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
