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
 * Update a shadow rule: {@code PATCH /routing/shadow-rules/{id}}
 *
 * <p>Update a shadow rule by its `id`. Omitted fields keep their value and `null` clears a nullable field; a field equal to its stored value is not a change. `workspace_id` and `source_model` are fixed at creation and return 400 when they differ. Editing the target, `target_model` or `sample_percent`, and resuming a paused rule, need the same workspace shadow key and mode as creating one. Pausing (`enabled: false`) is always allowed. Enterprise private beta. Accounts without access receive 403. Requires an organization [management key](/docs/guides/overview/auth/management-api-keys) with `shadow_rules:write`, `private_endpoints:read` and `byok:read`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateShadowRuleRequest extends OpenRouterRequest<UpdateShadowRuleResponse> {

    private final String url;
    private final String body;

    private UpdateShadowRuleRequest(Builder b) {
        super(b);
        this.url = "/routing/shadow-rules/" + Json.segment(b.id) + b.query;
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
    public UpdateShadowRuleResponse createResponse(String responseBody) {
        return new UpdateShadowRuleResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdateShadowRuleRequest> {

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

        /** Sets {@code enabled}. Whether the rule copies traffic. A paused rule keeps its settings. Omit to keep the stored value. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Whether the rule copies traffic. A paused rule keeps its settings. Omit to keep the stored value. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code sample_percent}. The sampling percentage for matching traffic. Requests are bucketed by resolved session ID, then by conversation ID when available, otherwise sampled individually. `null` and `100` copy every matching request. Omit to keep the stored value; `null` copies every matching request. */
        public Builder samplePercent(Long value) {
            Json.put(json, "sample_percent", value);
            return this;
        }

        /** Sets {@code sample_percent}. The sampling percentage for matching traffic. Requests are bucketed by resolved session ID, then by conversation ID when available, otherwise sampled individually. `null` and `100` copy every matching request. Omit to keep the stored value; `null` copies every matching request. */
        public Builder samplePercent(long value) {
            Json.put(json, "sample_percent", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code sample_percent}. */
        public Builder samplePercentNull() {
            json.put("sample_percent", JSONObject.NULL);
            return this;
        }

        /** Sets {@code source_model}. The model whose requests are copied: a request matches when the first model the router resolves for it is this one. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. Fixed at creation. Accepted only when equal to the stored value. */
        public Builder sourceModel(String value) {
            Json.put(json, "source_model", value);
            return this;
        }

        /** Sets {@code target_byok_key_id}. The BYOK credential (`id` from `/api/v1/byok`) every copy is pinned to, with no fallback. Exactly one of this and `target_endpoint_id` is set. Omit to keep the stored value. Switching to an endpoint sends this as `null` with `target_endpoint_id`. */
        public Builder targetByokKeyId(String value) {
            Json.put(json, "target_byok_key_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_byok_key_id}. */
        public Builder targetByokKeyIdNull() {
            json.put("target_byok_key_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code target_endpoint_id}. The endpoint every copy is pinned to, with no fallback: a private endpoint granted to your organization or a public endpoint, as listed by `GET /api/v1/routing/shadow-rules/targets`. Exactly one of this and `target_byok_key_id` is set. Omit to keep the stored value. Switching to a BYOK credential sends this as `null` with `target_byok_key_id`. */
        public Builder targetEndpointId(String value) {
            Json.put(json, "target_endpoint_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_endpoint_id}. */
        public Builder targetEndpointIdNull() {
            json.put("target_endpoint_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code target_model}. The model each copy runs. `null` runs the copy on `source_model`. A model variant permaslug: the `canonical_slug` of a model in `GET /api/v1/models`, followed by the variant suffix of its `id` for a variant such as `:free`. Stored and returned exactly as sent; slugs and aliases are rejected, not resolved. Omit to keep the stored value; `null` clears it. */
        public Builder targetModel(String value) {
            Json.put(json, "target_model", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code target_model}. */
        public Builder targetModelNull() {
            json.put("target_model", JSONObject.NULL);
            return this;
        }

        /** Sets {@code workspace_id}. The workspace whose traffic the rule copies. Fixed at creation: a rule cannot move between workspaces. Accepted only when equal to the stored value. */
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
        public UpdateShadowRuleRequest build() {
            if (whole == null) {

            }

            return new UpdateShadowRuleRequest(this);
        }

        @Override
        public UpdateShadowRuleResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdateShadowRuleResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdateShadowRuleResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
