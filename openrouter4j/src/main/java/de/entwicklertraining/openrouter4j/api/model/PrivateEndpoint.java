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
public final class PrivateEndpoint extends JsonValue {

    private PrivateEndpoint(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpoint of(Object raw) {
        return raw == null ? null : new PrivateEndpoint(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "base_url") && Json.has(raw, "declared_parameters") && Json.has(raw, "declared_region") && Json.has(raw, "declared_zdr") && Json.has(raw, "id") && Json.has(raw, "model_name") && Json.has(raw, "model_permaslug") && Json.has(raw, "model_slug") && Json.has(raw, "pricing") && Json.has(raw, "provider_name") && Json.has(raw, "provider_slug") && Json.has(raw, "settings") && Json.has(raw, "status") && Json.has(raw, "tested_parameters") && Json.has(raw, "upstream_model_id") && raw != null;
    }

    /**
     * HTTPS base URL of your deployment, or `null` for providers whose URL is derived from the BYOK credential (Azure, Amazon Bedrock, Google Vertex).
     *
     * @return JSON field {@code base_url}, {@code null} (a list or map: empty) when absent
     */
    public String baseUrl() {
        return get("base_url", Json::string);
    }

    /**
     * Parameters you declared the upstream supports. Requests that use a parameter route to this endpoint when it is declared, tested, or was inherited from the catalog for this model and provider when the endpoint was created.
     *
     * @return JSON field {@code declared_parameters}, {@code null} (a list or map: empty) when absent
     */
    public List<String> declaredParameters() {
        return getList("declared_parameters", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code declared_region}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointDeclaredRegion declaredRegion() {
        return get("declared_region", PrivateEndpointDeclaredRegion::of);
    }

    /**
     * Whether you attest this deployment retains no prompt or completion data. `null` means undeclared.
     *
     * @return JSON field {@code declared_zdr}, {@code null} (a list or map: empty) when absent
     */
    public Boolean declaredZdr() {
        return get("declared_zdr", Json::bool);
    }

    /**
     * Stable identifier of the private endpoint.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Most completion tokens a request routed to this endpoint can produce, or `null` when the endpoint sets no cap beyond the model context length.
     *
     * @return JSON field {@code max_completion_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxCompletionTokens() {
        return get("max_completion_tokens", Json::integer);
    }

    /**
     * Display name of the model, or `null` when the model is no longer listed.
     *
     * @return JSON field {@code model_name}, {@code null} (a list or map: empty) when absent
     */
    public String modelName() {
        return get("model_name", Json::string);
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
     * Public model slug, or `null` when the model is no longer listed.
     *
     * @return JSON field {@code model_slug}, {@code null} (a list or map: empty) when absent
     */
    public String modelSlug() {
        return get("model_slug", Json::string);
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
     * Display name of the upstream provider.
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public String providerName() {
        return get("provider_name", Json::string);
    }

    /**
     * Slug of the upstream provider, or `null` when the provider is no longer listed.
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
    public PrivateEndpointSettings settings() {
        return get("settings", PrivateEndpointSettings::of);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public PrivateEndpointStatus status() {
        return get("status", PrivateEndpointStatus::of);
    }

    /**
     * Parameters a validation run proved the upstream honors (`tools`, `tool_choice`, `response_format`, `structured_outputs`, `stop`). Read-only; cleared when the upstream configuration changes.
     *
     * @return JSON field {@code tested_parameters}, {@code null} (a list or map: empty) when absent
     */
    public List<String> testedParameters() {
        return getList("tested_parameters", Json.list(Json::string));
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

        /** Sets {@code base_url}. HTTPS base URL of your deployment, or `null` for providers whose URL is derived from the BYOK credential (Azure, Amazon Bedrock, Google Vertex). */
        public Builder baseUrl(String value) {
            Json.put(json, "base_url", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code base_url}. */
        public Builder baseUrlNull() {
            json.put("base_url", JSONObject.NULL);
            return this;
        }

        /** Sets {@code declared_parameters}. Parameters you declared the upstream supports. Requests that use a parameter route to this endpoint when it is declared, tested, or was inherited from the catalog for this model and provider when the endpoint was created. */
        public Builder declaredParameters(List<String> value) {
            Json.put(json, "declared_parameters", value);
            return this;
        }

        /** Sets {@code declared_parameters}. Parameters you declared the upstream supports. Requests that use a parameter route to this endpoint when it is declared, tested, or was inherited from the catalog for this model and provider when the endpoint was created. */
        public Builder declaredParameters(String... values) {
            Json.put(json, "declared_parameters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code declared_parameters}. Parameters you declared the upstream supports. Requests that use a parameter route to this endpoint when it is declared, tested, or was inherited from the catalog for this model and provider when the endpoint was created. */
        public Builder addDeclaredParameter(String value) {
            Json.add(json, "declared_parameters", value);
            return this;
        }

        /** Sets {@code declared_region}.  */
        public Builder declaredRegion(PrivateEndpointDeclaredRegion value) {
            Json.put(json, "declared_region", value);
            return this;
        }

        /** Sets {@code declared_region}.  */
        public Builder declaredRegion(String value) {
            Json.put(json, "declared_region", PrivateEndpointDeclaredRegion.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code declared_region}. */
        public Builder declaredRegionNull() {
            json.put("declared_region", JSONObject.NULL);
            return this;
        }

        /** Sets {@code declared_zdr}. Whether you attest this deployment retains no prompt or completion data. `null` means undeclared. */
        public Builder declaredZdr(Boolean value) {
            Json.put(json, "declared_zdr", value);
            return this;
        }

        /** Sets {@code declared_zdr}. Whether you attest this deployment retains no prompt or completion data. `null` means undeclared. */
        public Builder declaredZdr(boolean value) {
            Json.put(json, "declared_zdr", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code declared_zdr}. */
        public Builder declaredZdrNull() {
            json.put("declared_zdr", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. Stable identifier of the private endpoint. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Most completion tokens a request routed to this endpoint can produce, or `null` when the endpoint sets no cap beyond the model context length. */
        public Builder maxCompletionTokens(Long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Most completion tokens a request routed to this endpoint can produce, or `null` when the endpoint sets no cap beyond the model context length. */
        public Builder maxCompletionTokens(long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_completion_tokens}. */
        public Builder maxCompletionTokensNull() {
            json.put("max_completion_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets {@code model_name}. Display name of the model, or `null` when the model is no longer listed. */
        public Builder modelName(String value) {
            Json.put(json, "model_name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code model_name}. */
        public Builder modelNameNull() {
            json.put("model_name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code model_permaslug}. Permanent slug of the model this endpoint serves. */
        public Builder modelPermaslug(String value) {
            Json.put(json, "model_permaslug", value);
            return this;
        }

        /** Sets {@code model_slug}. Public model slug, or `null` when the model is no longer listed. */
        public Builder modelSlug(String value) {
            Json.put(json, "model_slug", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code model_slug}. */
        public Builder modelSlugNull() {
            json.put("model_slug", JSONObject.NULL);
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

        /** Sets {@code provider_name}. Display name of the upstream provider. */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sets {@code provider_slug}. Slug of the upstream provider, or `null` when the provider is no longer listed. */
        public Builder providerSlug(String value) {
            Json.put(json, "provider_slug", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider_slug}. */
        public Builder providerSlugNull() {
            json.put("provider_slug", JSONObject.NULL);
            return this;
        }

        /** Sets {@code settings}.  */
        public Builder settings(PrivateEndpointSettings value) {
            Json.put(json, "settings", value);
            return this;
        }

        /** Sets {@code settings}.  */
        public Builder settings(UnaryOperator<PrivateEndpointSettings.Builder> spec) {
            Json.put(json, "settings", spec.apply(PrivateEndpointSettings.builder()).build());
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(PrivateEndpointStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", PrivateEndpointStatus.of(value));
            return this;
        }

        /** Sets {@code tested_parameters}. Parameters a validation run proved the upstream honors (`tools`, `tool_choice`, `response_format`, `structured_outputs`, `stop`). Read-only; cleared when the upstream configuration changes. */
        public Builder testedParameters(List<String> value) {
            Json.put(json, "tested_parameters", value);
            return this;
        }

        /** Sets {@code tested_parameters}. Parameters a validation run proved the upstream honors (`tools`, `tool_choice`, `response_format`, `structured_outputs`, `stop`). Read-only; cleared when the upstream configuration changes. */
        public Builder testedParameters(String... values) {
            Json.put(json, "tested_parameters", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tested_parameters}. Parameters a validation run proved the upstream honors (`tools`, `tool_choice`, `response_format`, `structured_outputs`, `stop`). Read-only; cleared when the upstream configuration changes. */
        public Builder addTestedParameter(String value) {
            Json.add(json, "tested_parameters", value);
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

        public PrivateEndpoint build() {

            Json.require(json, "base_url");

            Json.require(json, "declared_parameters");

            Json.require(json, "declared_region");

            Json.require(json, "declared_zdr");

            Json.require(json, "id");

            Json.require(json, "model_name");

            Json.require(json, "model_permaslug");

            Json.require(json, "model_slug");

            Json.require(json, "pricing");

            Json.require(json, "provider_name");

            Json.require(json, "provider_slug");

            Json.require(json, "settings");

            Json.require(json, "status");

            Json.require(json, "tested_parameters");

            Json.require(json, "upstream_model_id");

            return of(Json.copy(json));
        }
    }
}
