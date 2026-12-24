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
 * List shadow rules: {@code GET /routing/shadow-rules}
 *
 * <p>List a workspace's shadow rules, oldest first. A workspace holds at most 20 rules. Enterprise private beta. Accounts without access receive 403. Requires an organization [management key](/docs/guides/overview/auth/management-api-keys) with `shadow_rules:read`, `private_endpoints:read` and `byok:read`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListShadowRulesRequest extends OpenRouterRequest<ListShadowRulesResponse> {

    private final String url;

    private ListShadowRulesRequest(Builder b) {
        super(b);
        this.url = "/routing/shadow-rules" + b.query;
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
    public ListShadowRulesResponse createResponse(String responseBody) {
        return new ListShadowRulesResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListShadowRulesRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code workspace_id}. The workspace whose rules are listed. */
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
        public ListShadowRulesRequest build() {

            query.require("workspace_id");

            return new ListShadowRulesRequest(this);
        }

        @Override
        public ListShadowRulesResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListShadowRulesResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListShadowRulesResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
