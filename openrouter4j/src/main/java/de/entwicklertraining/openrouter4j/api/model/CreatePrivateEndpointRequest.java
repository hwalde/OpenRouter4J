package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreatePrivateEndpointRequest extends JsonValue {

    private CreatePrivateEndpointRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreatePrivateEndpointRequest of(Object raw) {
        return raw == null ? null : new CreatePrivateEndpointRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "model_permaslug") && Json.has(raw, "provider_slug") && Json.has(raw, "upstream_model_id") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code activate}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointActivation activate() {
        return get("activate", PrivateEndpointActivation::of);
    }

    /**
     * HTTPS base URL of your deployment. Required unless the provider derives its URL from the BYOK credential (Azure, Amazon Bedrock, Google Vertex).
     *
     * @return JSON field {@code base_url}, {@code null} (a list or map: empty) when absent
     */
    public String baseUrl() {
        return get("base_url", Json::string);
    }

    /**
     * Parameters the upstream supports beyond the tested ones. Replaces the earlier declaration; tested and catalog-inherited parameters stay. Order and repeated names are ignored, but the list holds at most as many entries as there are declarable parameters, repeats included. `tool_choice` requires `tools` to be in this list or already on the endpoint and tested, listed by the catalog, or not declared by you. A catalog listing does not add `tools` to an endpoint that lacks it.
     *
     * @return JSON field {@code declared_parameters}, {@code null} (a list or map: empty) when absent
     */
    public List<PrivateEndpointDeclaredParameter> declaredParameters() {
        return getList("declared_parameters", Json.list(PrivateEndpointDeclaredParameter::of));
    }

    /**
     * Attest where this deployment processes data.
     *
     * @return JSON field {@code declared_region}, {@code null} (a list or map: empty) when absent
     */
    public String declaredRegion() {
        return get("declared_region", Json::string);
    }

    /**
     * Attest that this deployment retains no prompt or completion data.
     *
     * @return JSON field {@code declared_zdr}, {@code null} (a list or map: empty) when absent
     */
    public Boolean declaredZdr() {
        return get("declared_zdr", Json::bool);
    }

    /**
     * Permanent slug of the model this endpoint serves.
     *
     * @return JSON field {@code model_permaslug}, {@code null} (a list or map: empty) when absent
     */
    public String modelPermaslug() {
        return get("model_permaslug", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code pricing}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointPricing pricing() {
        return get("pricing", PrivateEndpointPricing::of);
    }

    /**
     * Slug of the upstream provider.
     *
     * @return JSON field {@code provider_slug}, {@code null} (a list or map: empty) when absent
     */
    public String providerSlug() {
        return get("provider_slug", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code settings}, {@code null} (a list or map: empty) when absent
     */
    public UpdatePrivateEndpointSettingsRequest settings() {
        return get("settings", UpdatePrivateEndpointSettingsRequest::of);
    }

    /**
     * Model or deployment identifier sent to the upstream provider.
     *
     * @return JSON field {@code upstream_model_id}, {@code null} (a list or map: empty) when absent
     */
    public String upstreamModelId() {
        return get("upstream_model_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreatePrivateEndpointRequest build() {

            Json.require(json, "model_permaslug");

            Json.require(json, "provider_slug");

            Json.require(json, "upstream_model_id");

            return of(Json.copy(json));
        }
    }
}
