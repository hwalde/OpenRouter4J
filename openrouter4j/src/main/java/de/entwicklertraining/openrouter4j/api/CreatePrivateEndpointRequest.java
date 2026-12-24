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
 * Create a private endpoint: {@code POST /private-endpoints}
 *
 * <p>Create a private endpoint as a draft. Drafts are not routable: validate one with `POST /private-endpoints/{id}/validate`, then activate it with `POST /private-endpoints/{id}/activate`. Pass `activate` to do all three in one call; if validation fails the draft is kept and returned with the failed checks. Custom management keys with `private_endpoints:write` can create drafts; passing `activate` also requires `byok:write` (or a full organization Read/write management key) and otherwise returns 403. Send an `Idempotency-Key` header to make retries safe: a repeated key with the same request returns the endpoint the first request created; reusing it with different fields returns 422 `idempotency_key_reused`. Returns 400 `parameters_invalid` when `tool_choice` is declared without `tools`. The response does not echo `declared_parameters` or `tested_parameters`; read them with `GET /private-endpoints/{id}`. [Management key](/docs/guides/overview/auth/management-api-keys) required.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreatePrivateEndpointRequest extends OpenRouterRequest<CreatePrivateEndpointResponse> {

    private final String url;
    private final String body;

    private CreatePrivateEndpointRequest(Builder b) {
        super(b);
        this.url = "/private-endpoints" + b.query;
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
    public CreatePrivateEndpointResponse createResponse(String responseBody) {
        return new CreatePrivateEndpointResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreatePrivateEndpointRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code activate}.  */
        public Builder activate(PrivateEndpointActivation value) {
            Json.put(json, "activate", value);
            return this;
        }

        /** Sets {@code activate}.  */
        public Builder activate(UnaryOperator<PrivateEndpointActivation.Builder> spec) {
            Json.put(json, "activate", spec.apply(PrivateEndpointActivation.builder()).build());
            return this;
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

        /** Sets {@code model_permaslug}. Permanent slug of the model this endpoint serves. */
        public Builder modelPermaslug(String value) {
            Json.put(json, "model_permaslug", value);
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(PrivateEndpointPricing value) {
            Json.put(json, "pricing", value);
            return this;
        }

        /** Sets {@code pricing}.  */
        public Builder pricing(UnaryOperator<PrivateEndpointPricing.Builder> spec) {
            Json.put(json, "pricing", spec.apply(PrivateEndpointPricing.builder()).build());
            return this;
        }

        /** Sets {@code provider_slug}. Slug of the upstream provider. */
        public Builder providerSlug(String value) {
            Json.put(json, "provider_slug", value);
            return this;
        }

        /** Sets {@code settings}.  */
        public Builder settings(UpdatePrivateEndpointSettingsRequest value) {
            Json.put(json, "settings", value);
            return this;
        }

        /** Sets {@code settings}.  */
        public Builder settings(UnaryOperator<UpdatePrivateEndpointSettingsRequest.Builder> spec) {
            Json.put(json, "settings", spec.apply(UpdatePrivateEndpointSettingsRequest.builder()).build());
            return this;
        }

        /** Sets {@code upstream_model_id}. Model or deployment identifier sent to the upstream provider. */
        public Builder upstreamModelId(String value) {
            Json.put(json, "upstream_model_id", value);
            return this;
        }

        /** Header {@code idempotency-key}. Retry-safe create: a repeated create with the same key from the same organization returns the endpoint the first request created instead of creating another. The endpoint is returned as it is now. Reusing a key with a different request body (model, provider, base URL, upstream model ID, declared ZDR or region, pricing, or declared parameters) is rejected with 422 `idempotency_key_reused`. Declared parameters are compared as a set, so a retry that reorders or repeats a name replays the endpoint. `activate` and `settings` are not compared, and later edits to the endpoint do not affect the comparison. `settings` is still validated before the replay, so a retry with invalid settings returns 400 `settings_invalid` instead of the endpoint. */
        public Builder idempotencyKey(String value) {
            return header("idempotency-key", value == null ? null : String.valueOf(value));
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
        public CreatePrivateEndpointRequest build() {
            if (whole == null) {

                Json.require(json, "model_permaslug");

                Json.require(json, "provider_slug");

                Json.require(json, "upstream_model_id");

            }

            return new CreatePrivateEndpointRequest(this);
        }

        @Override
        public CreatePrivateEndpointResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreatePrivateEndpointResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreatePrivateEndpointResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
