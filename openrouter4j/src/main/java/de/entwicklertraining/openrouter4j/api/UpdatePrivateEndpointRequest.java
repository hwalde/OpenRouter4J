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
 * Update a private endpoint: {@code PATCH /private-endpoints/{id}}
 *
 * <p>Change any of the endpoint fields you own in one call; only the fields present change, and the response is the whole endpoint. `pricing` and `declared_parameters` replace their stored value, `settings` changes only the fields it names (`null` clears a limit or restores the provider default); routing picks these up for subsequent requests on drafts and active endpoints alike. `declared_zdr` and `declared_region` change on drafts and active endpoints alike; on an active endpoint the change keeps its validation and tested parameters, and routing applies it to subsequent requests. `upstream_model_id` and `base_url` re-point a draft: an omitted `upstream_model_id` or `base_url` keeps the stored one, omitted data-policy declarations are kept while the upstream is unchanged and cleared when it changes, and any change to the upstream or declarations of a draft clears earlier validation. Naming `upstream_model_id` or `base_url` on an active endpoint returns 409 `already_active` and writes nothing, even alongside other fields; delete and re-create instead. Every group is checked before anything is written: 400 `parameters_invalid` when `tool_choice` is declared without `tools` declared, or already on the endpoint and tested, listed by the catalog, or not declared by you, 400 `settings_invalid` when `max_prompt_tokens` exceeds the context length, both completion APIs are off, or `excluded_parameters` names a tested parameter, 422 `pricing_invalid` for rates the provider strategy cannot represent, or `pricing_cache_read_unsupported` or `pricing_cache_write_unsupported` when that rate is a cache rate the strategy has no SKU for. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdatePrivateEndpointRequest extends OpenRouterRequest<UpdatePrivateEndpointResponse> {

    private final String url;
    private final String body;

    private UpdatePrivateEndpointRequest(Builder b) {
        super(b);
        this.url = "/private-endpoints/" + Json.segment(b.id) + b.query;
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
    public UpdatePrivateEndpointResponse createResponse(String responseBody) {
        return new UpdatePrivateEndpointResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String id) {
        return new Builder(client, id);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UpdatePrivateEndpointRequest> {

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

        /** Sets {@code base_url}. HTTPS base URL of your deployment. Required unless the provider derives its URL from the BYOK credential (Azure, Amazon Bedrock, Google Vertex). */
        public Builder baseUrl(String value) {
            Json.put(json, "base_url", value);
            return this;
        }

        /** Sets {@code declared_parameters}. Parameters the upstream supports beyond the tested ones. Replaces the earlier declaration; tested and catalog-inherited parameters stay. Order and repeated names are ignored, but the list holds at most as many entries as there are declarable parameters, repeats included. `tool_choice` requires `tools` to be in this list or already on the endpoint and tested, listed by the catalog, or not declared by you. A catalog listing does not add `tools` to an endpoint that lacks it. */
        public Builder declaredParameters(List<PrivateEndpointDeclaredParameter> value) {
            Json.put(json, "declared_parameters", value);
            return this;
        }

        /** Sets {@code declared_parameters}. Parameters the upstream supports beyond the tested ones. Replaces the earlier declaration; tested and catalog-inherited parameters stay. Order and repeated names are ignored, but the list holds at most as many entries as there are declarable parameters, repeats included. `tool_choice` requires `tools` to be in this list or already on the endpoint and tested, listed by the catalog, or not declared by you. A catalog listing does not add `tools` to an endpoint that lacks it. */
        public Builder declaredParameters(PrivateEndpointDeclaredParameter... values) {
            Json.put(json, "declared_parameters", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code declared_parameters}. Parameters the upstream supports beyond the tested ones. Replaces the earlier declaration; tested and catalog-inherited parameters stay. Order and repeated names are ignored, but the list holds at most as many entries as there are declarable parameters, repeats included. `tool_choice` requires `tools` to be in this list or already on the endpoint and tested, listed by the catalog, or not declared by you. A catalog listing does not add `tools` to an endpoint that lacks it. */
        public Builder declaredParameters(String... values) {
            Json.put(json, "declared_parameters", java.util.Arrays.stream(values).map(PrivateEndpointDeclaredParameter::of).toList());
            return this;
        }

        /** Adds one entry to {@code declared_parameters}. Parameters the upstream supports beyond the tested ones. Replaces the earlier declaration; tested and catalog-inherited parameters stay. Order and repeated names are ignored, but the list holds at most as many entries as there are declarable parameters, repeats included. `tool_choice` requires `tools` to be in this list or already on the endpoint and tested, listed by the catalog, or not declared by you. A catalog listing does not add `tools` to an endpoint that lacks it. */
        public Builder addDeclaredParameter(PrivateEndpointDeclaredParameter value) {
            Json.add(json, "declared_parameters", value);
            return this;
        }

        /** Adds one entry to {@code declared_parameters}. Parameters the upstream supports beyond the tested ones. Replaces the earlier declaration; tested and catalog-inherited parameters stay. Order and repeated names are ignored, but the list holds at most as many entries as there are declarable parameters, repeats included. `tool_choice` requires `tools` to be in this list or already on the endpoint and tested, listed by the catalog, or not declared by you. A catalog listing does not add `tools` to an endpoint that lacks it. */
        public Builder addDeclaredParameter(String value) {
            Json.add(json, "declared_parameters", PrivateEndpointDeclaredParameter.of(value));
            return this;
        }

        /** Sets {@code declared_region}. Attest where this deployment processes data. */
        public Builder declaredRegion(String value) {
            Json.put(json, "declared_region", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code declared_region}. */
        public Builder declaredRegionNull() {
            json.put("declared_region", JSONObject.NULL);
            return this;
        }

        /** Sets {@code declared_zdr}. Attest that this deployment retains no prompt or completion data. */
        public Builder declaredZdr(Boolean value) {
            Json.put(json, "declared_zdr", value);
            return this;
        }

        /** Sets {@code declared_zdr}. Attest that this deployment retains no prompt or completion data. */
        public Builder declaredZdr(boolean value) {
            Json.put(json, "declared_zdr", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code declared_zdr}. */
        public Builder declaredZdrNull() {
            json.put("declared_zdr", JSONObject.NULL);
            return this;
        }

        /** Sets {@code pricing}. Replaces the whole pricing object: omitting `cache_read` or `cache_write` reverts that rate to the pricing strategy default. */
        public Builder pricing(PrivateEndpointPricing value) {
            Json.put(json, "pricing", value);
            return this;
        }

        /** Sets {@code pricing}. Replaces the whole pricing object: omitting `cache_read` or `cache_write` reverts that rate to the pricing strategy default. */
        public Builder pricing(UnaryOperator<PrivateEndpointPricing.Builder> spec) {
            Json.put(json, "pricing", spec.apply(PrivateEndpointPricing.builder()).build());
            return this;
        }

        /** Sets {@code settings}. Only the fields present change; an omitted field keeps its stored value and `null` clears a limit or reverts a flag to the provider default. */
        public Builder settings(UpdatePrivateEndpointSettingsRequest value) {
            Json.put(json, "settings", value);
            return this;
        }

        /** Sets {@code settings}. Only the fields present change; an omitted field keeps its stored value and `null` clears a limit or reverts a flag to the provider default. */
        public Builder settings(UnaryOperator<UpdatePrivateEndpointSettingsRequest.Builder> spec) {
            Json.put(json, "settings", spec.apply(UpdatePrivateEndpointSettingsRequest.builder()).build());
            return this;
        }

        /** Sets {@code upstream_model_id}. Model or deployment identifier sent to the upstream provider. */
        public Builder upstreamModelId(String value) {
            Json.put(json, "upstream_model_id", value);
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
        public UpdatePrivateEndpointRequest build() {
            if (whole == null) {

            }

            return new UpdatePrivateEndpointRequest(this);
        }

        @Override
        public UpdatePrivateEndpointResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UpdatePrivateEndpointResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UpdatePrivateEndpointResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
