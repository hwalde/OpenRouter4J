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
 * Create a shadow rule: {@code POST /routing/shadow-rules}
 *
 * <p>Create a shadow rule that copies the traffic `source_model` serves in a workspace to one pinned target. The workspace must have a shadow key, and its mode must allow shadow traffic (HIPAA workspaces refuse it). A workspace holds at most 20 rules; a 21st returns 409. A target the workspace cannot use, including an endpoint its data policy refuses (see `ineligibility_reasons` on the targets list), returns 400. Copies start only once shadow routing is enabled for your account. Enterprise private beta. Accounts without access receive 403. Requires an organization [management key](/docs/guides/overview/auth/management-api-keys) with `shadow_rules:write`, `private_endpoints:read` and `byok:read`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateShadowRuleRequest extends OpenRouterRequest<CreateShadowRuleResponse> {

    private final String url;
    private final String body;

    private CreateShadowRuleRequest(Builder b) {
        super(b);
        this.url = "/routing/shadow-rules" + b.query;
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
    public CreateShadowRuleResponse createResponse(String responseBody) {
        return new CreateShadowRuleResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateShadowRuleRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code enabled}. Whether the rule copies traffic. A paused rule keeps its settings. Defaults to `true`. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Whether the rule copies traffic. A paused rule keeps its settings. Defaults to `true`. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code sample_percent}. The sampling percentage for matching traffic. Requests are bucketed by resolved session ID, then by conversation ID when available, otherwise sampled individually. `null` and `100` copy every matching request. Defaults to `null`. */
        public Builder samplePercent(Long value) {
            Json.put(json, "sample_percent", value);
            return this;
        }

        /** Sets {@code sample_percent}. The sampling percentage for matching traffic. Requests are bucketed by resolved session ID, then by conversation ID when available, otherwise sampled individually. `null` and `100` copy every matching request. Defaults to `null`. */
        public Builder samplePercent(long value) {
            Json.put(json, "sample_percent", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code sample_percent}. */
        public Builder samplePercentNull() {
            json.put("sample_percent", JSONObject.NULL);
            return this;
        }

        /** Sets {@code source_model}. The model whose requests are copied: a request matches when the first model the router resolves for it is this one. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. Fixed at creation. */
        public Builder sourceModel(String value) {
            Json.put(json, "source_model", value);
            return this;
        }

        /** Sets {@code target_byok_key_id}. The BYOK credential (`id` from `/api/v1/byok`) every copy is pinned to, with no fallback. Exactly one of this and `target_endpoint_id` is set. */
        public Builder targetByokKeyId(String value) {
            Json.put(json, "target_byok_key_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_byok_key_id}. */
        public Builder targetByokKeyIdNull() {
            json.put("target_byok_key_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code target_endpoint_id}. The endpoint every copy is pinned to, with no fallback: a private endpoint granted to your organization or a public endpoint, as listed by `GET /api/v1/routing/shadow-rules/targets`. Exactly one of this and `target_byok_key_id` is set. */
        public Builder targetEndpointId(String value) {
            Json.put(json, "target_endpoint_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_endpoint_id}. */
        public Builder targetEndpointIdNull() {
            json.put("target_endpoint_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code target_model}. The model each copy runs. `null` runs the copy on `source_model`. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. Defaults to `null`. */
        public Builder targetModel(String value) {
            Json.put(json, "target_model", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_model}. */
        public Builder targetModelNull() {
            json.put("target_model", JSONObject.NULL);
            return this;
        }

        /** Sets {@code workspace_id}. The workspace whose traffic the rule copies. Fixed at creation: a rule cannot move between workspaces. */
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
        public CreateShadowRuleRequest build() {
            if (whole == null) {

                Json.require(json, "source_model");

                Json.require(json, "workspace_id");

            }

            return new CreateShadowRuleRequest(this);
        }

        @Override
        public CreateShadowRuleResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateShadowRuleResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateShadowRuleResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
