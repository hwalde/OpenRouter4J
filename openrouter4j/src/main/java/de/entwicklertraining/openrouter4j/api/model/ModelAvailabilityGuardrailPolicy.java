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
public final class ModelAvailabilityGuardrailPolicy extends JsonValue {

    private ModelAvailabilityGuardrailPolicy(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelAvailabilityGuardrailPolicy of(Object raw) {
        return raw == null ? null : new ModelAvailabilityGuardrailPolicy(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "policy_type", "model_availability") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code config}, {@code null} (a list or map: empty) when absent
     */
    public GuardrailModelAvailabilityPolicyConfig config() {
        return get("config", GuardrailModelAvailabilityPolicyConfig::of);
    }

    /**
     * Policy ID
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Policy name
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code policy_type}, {@code null} (a list or map: empty) when absent
     */
    public String policyType() {
        return get("policy_type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("policy_type", "model_availability");
        }

        /** Sets {@code config}.  */
        public Builder config(GuardrailModelAvailabilityPolicyConfig value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(UnaryOperator<GuardrailModelAvailabilityPolicyConfig.Builder> spec) {
            Json.put(json, "config", spec.apply(GuardrailModelAvailabilityPolicyConfig.builder()).build());
            return this;
        }

        /** Sets {@code id}. Policy ID */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code name}. Policy name */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code policy_type}.  */
        public Builder policyType(String value) {
            Json.put(json, "policy_type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelAvailabilityGuardrailPolicy build() {

            Json.require(json, "config");

            Json.require(json, "id");

            Json.require(json, "name");

            Json.require(json, "policy_type");

            return of(Json.copy(json));
        }
    }
}
