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
public final class ShadowRuleEndpointTarget extends JsonValue {

    private ShadowRuleEndpointTarget(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ShadowRuleEndpointTarget of(Object raw) {
        return raw == null ? null : new ShadowRuleEndpointTarget(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && Json.has(raw, "ineligibility_reasons") && Json.has(raw, "is_draft") && Json.has(raw, "is_private") && Json.has(raw, "model") && Json.has(raw, "provider_name") && Json.has(raw, "provider_region") && Json.has(raw, "quantization") && Json.has(raw, "service_tier") && raw != null;
    }

    /**
     * The endpoint ID, for `target_endpoint_id`.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Why the workspace's data policy (account privacy settings and the guardrails its shadow key runs under) refuses copies on this endpoint. Empty when it accepts them; a rule can pin the endpoint only then. `null` when the workspace has no live shadow key to check against.
     *
     * @return JSON field {@code ineligibility_reasons}, {@code null} (a list or map: empty) when absent
     */
    public List<String> ineligibilityReasons() {
        return getList("ineligibility_reasons", Json.list(Json::string));
    }

    /**
     * Whether the endpoint is not yet active, so it receives shadow copies only.
     *
     * @return JSON field {@code is_draft}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isDraft() {
        return get("is_draft", Json::bool);
    }

    /**
     * Whether this is a private endpoint granted to your organization.
     *
     * @return JSON field {@code is_private}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isPrivate() {
        return get("is_private", Json::bool);
    }

    /**
     * The model variant the endpoint serves. A rule pinning the endpoint must copy this model: its `target_model`, or its `source_model` when `target_model` is `null`.
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * The provider as the catalog names it.
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public String providerName() {
        return get("provider_name", Json::string);
    }

    /**
     * The region the endpoint is pinned to, `null` when it pins none.
     *
     * @return JSON field {@code provider_region}, {@code null} (a list or map: empty) when absent
     */
    public String providerRegion() {
        return get("provider_region", Json::string);
    }

    /**
     * The endpoint quantization, `null` when unknown.
     *
     * @return JSON field {@code quantization}, {@code null} (a list or map: empty) when absent
     */
    public String quantization() {
        return get("quantization", Json::string);
    }

    /**
     * The service tier the endpoint sells under, `null` for the default tier.
     *
     * @return JSON field {@code service_tier}, {@code null} (a list or map: empty) when absent
     */
    public String serviceTier() {
        return get("service_tier", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code id}. The endpoint ID, for `target_endpoint_id`. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code ineligibility_reasons}. Why the workspace's data policy (account privacy settings and the guardrails its shadow key runs under) refuses copies on this endpoint. Empty when it accepts them; a rule can pin the endpoint only then. `null` when the workspace has no live shadow key to check against. */
        public Builder ineligibilityReasons(List<String> value) {
            Json.put(json, "ineligibility_reasons", value);
            return this;
        }

        /** Sets {@code ineligibility_reasons}. Why the workspace's data policy (account privacy settings and the guardrails its shadow key runs under) refuses copies on this endpoint. Empty when it accepts them; a rule can pin the endpoint only then. `null` when the workspace has no live shadow key to check against. */
        public Builder ineligibilityReasons(String... values) {
            Json.put(json, "ineligibility_reasons", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code ineligibility_reasons}. Why the workspace's data policy (account privacy settings and the guardrails its shadow key runs under) refuses copies on this endpoint. Empty when it accepts them; a rule can pin the endpoint only then. `null` when the workspace has no live shadow key to check against. */
        public Builder addIneligibilityReason(String value) {
            Json.add(json, "ineligibility_reasons", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ineligibility_reasons}. */
        public Builder ineligibilityReasonsNull() {
            json.put("ineligibility_reasons", JSONObject.NULL);
            return this;
        }

        /** Sets {@code is_draft}. Whether the endpoint is not yet active, so it receives shadow copies only. */
        public Builder isDraft(Boolean value) {
            Json.put(json, "is_draft", value);
            return this;
        }

        /** Sets {@code is_draft}. Whether the endpoint is not yet active, so it receives shadow copies only. */
        public Builder isDraft(boolean value) {
            Json.put(json, "is_draft", value);
            return this;
        }

        /** Sets {@code is_private}. Whether this is a private endpoint granted to your organization. */
        public Builder isPrivate(Boolean value) {
            Json.put(json, "is_private", value);
            return this;
        }

        /** Sets {@code is_private}. Whether this is a private endpoint granted to your organization. */
        public Builder isPrivate(boolean value) {
            Json.put(json, "is_private", value);
            return this;
        }

        /** Sets {@code model}. The model variant the endpoint serves. A rule pinning the endpoint must copy this model: its `target_model`, or its `source_model` when `target_model` is `null`. */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code provider_name}. The provider as the catalog names it. */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sets {@code provider_region}. The region the endpoint is pinned to, `null` when it pins none. */
        public Builder providerRegion(String value) {
            Json.put(json, "provider_region", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider_region}. */
        public Builder providerRegionNull() {
            json.put("provider_region", JSONObject.NULL);
            return this;
        }

        /** Sets {@code quantization}. The endpoint quantization, `null` when unknown. */
        public Builder quantization(String value) {
            Json.put(json, "quantization", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code quantization}. */
        public Builder quantizationNull() {
            json.put("quantization", JSONObject.NULL);
            return this;
        }

        /** Sets {@code service_tier}. The service tier the endpoint sells under, `null` for the default tier. */
        public Builder serviceTier(String value) {
            Json.put(json, "service_tier", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code service_tier}. */
        public Builder serviceTierNull() {
            json.put("service_tier", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ShadowRuleEndpointTarget build() {

            Json.require(json, "id");

            Json.require(json, "ineligibility_reasons");

            Json.require(json, "is_draft");

            Json.require(json, "is_private");

            Json.require(json, "model");

            Json.require(json, "provider_name");

            Json.require(json, "provider_region");

            Json.require(json, "quantization");

            Json.require(json, "service_tier");

            return of(Json.copy(json));
        }
    }
}
