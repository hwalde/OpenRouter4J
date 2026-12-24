package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Only the fields present change. `base_url` and `upstream_model_id` are accepted on a draft only; `declared_zdr` and `declared_region` on drafts and active endpoints; `pricing` and `declared_parameters` replace their value; `settings` is itself a partial update where `null` clears a limit or restores the provider default.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdatePrivateEndpointRequest extends JsonValue {

    private UpdatePrivateEndpointRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdatePrivateEndpointRequest of(Object raw) {
        return raw == null ? null : new UpdatePrivateEndpointRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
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
     * Replaces the whole pricing object: omitting `cache_read` or `cache_write` reverts that rate to the pricing strategy default.
     *
     * @return JSON field {@code pricing}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointPricing pricing() {
        return get("pricing", PrivateEndpointPricing::of);
    }

    /**
     * Only the fields present change; an omitted field keeps its stored value and `null` clears a limit or reverts a flag to the provider default.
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdatePrivateEndpointRequest build() {

            return of(Json.copy(json));
        }
    }
}
