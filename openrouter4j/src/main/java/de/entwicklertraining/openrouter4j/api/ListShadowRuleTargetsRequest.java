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
 * List shadow rule targets: {@code GET /routing/shadow-rules/targets}
 *
 * <p>List the endpoints and BYOK credentials a workspace's shadow rules may pin copies to, by the same eligibility rule writes enforce. Each endpoint lists the reasons the workspace's data policy refuses its copies there, empty when a rule can pin it. Pass `model` to include the public endpoints serving it. Enterprise private beta. Accounts without access receive 403. Requires an organization [management key](/docs/guides/overview/auth/management-api-keys) with `shadow_rules:read`, `private_endpoints:read` and `byok:read`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListShadowRuleTargetsRequest extends OpenRouterRequest<ListShadowRuleTargetsResponse> {

    private final String url;

    private ListShadowRuleTargetsRequest(Builder b) {
        super(b);
        this.url = "/routing/shadow-rules/targets" + b.query;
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
    public ListShadowRuleTargetsResponse createResponse(String responseBody) {
        return new ListShadowRuleTargetsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListShadowRuleTargetsRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code workspace_id}. The workspace whose rules would pin the targets. */
        public Builder workspaceId(String value) {
            query.put("workspace_id", value);
            return this;
        }

        /** Query parameter {@code model}. Also list the public endpoints serving this model. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. */
        public Builder model(String value) {
            query.put("model", value);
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
        public ListShadowRuleTargetsRequest build() {

            query.require("workspace_id");

            return new ListShadowRuleTargetsRequest(this);
        }

        @Override
        public ListShadowRuleTargetsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListShadowRuleTargetsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListShadowRuleTargetsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
