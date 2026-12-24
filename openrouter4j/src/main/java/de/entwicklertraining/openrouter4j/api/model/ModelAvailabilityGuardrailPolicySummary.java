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
public final class ModelAvailabilityGuardrailPolicySummary extends JsonValue {

    private ModelAvailabilityGuardrailPolicySummary(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelAvailabilityGuardrailPolicySummary of(Object raw) {
        return raw == null ? null : new ModelAvailabilityGuardrailPolicySummary(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "policy_type", "model_availability") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code api_key_count}, {@code null} (a list or map: empty) when absent
     */
    public Long apiKeyCount() {
        return get("api_key_count", Json::integer);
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
     * Whether the policy is kept in sync with a v1 guardrail
     *
     * @return JSON field {@code is_legacy_mapped}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isLegacyMapped() {
        return get("is_legacy_mapped", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code is_workspace_default}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isWorkspaceDefault() {
        return get("is_workspace_default", Json::bool);
    }

    /**
     * IDs of the v1 guardrails this policy was migrated from
     *
     * @return JSON field {@code legacy_guardrail_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> legacyGuardrailIds() {
        return getList("legacy_guardrail_ids", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code member_count}, {@code null} (a list or map: empty) when absent
     */
    public Long memberCount() {
        return get("member_count", Json::integer);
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

    /**
     * IDs of the v1 guardrails this policy replaced
     *
     * @return JSON field {@code replaced_legacy_guardrail_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> replacedLegacyGuardrailIds() {
        return getList("replaced_legacy_guardrail_ids", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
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

        /** Sets {@code api_key_count}.  */
        public Builder apiKeyCount(Long value) {
            Json.put(json, "api_key_count", value);
            return this;
        }

        /** Sets {@code api_key_count}.  */
        public Builder apiKeyCount(long value) {
            Json.put(json, "api_key_count", value);
            return this;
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

        /** Sets {@code is_legacy_mapped}. Whether the policy is kept in sync with a v1 guardrail */
        public Builder isLegacyMapped(Boolean value) {
            Json.put(json, "is_legacy_mapped", value);
            return this;
        }

        /** Sets {@code is_legacy_mapped}. Whether the policy is kept in sync with a v1 guardrail */
        public Builder isLegacyMapped(boolean value) {
            Json.put(json, "is_legacy_mapped", value);
            return this;
        }

        /** Sets {@code is_workspace_default}.  */
        public Builder isWorkspaceDefault(Boolean value) {
            Json.put(json, "is_workspace_default", value);
            return this;
        }

        /** Sets {@code is_workspace_default}.  */
        public Builder isWorkspaceDefault(boolean value) {
            Json.put(json, "is_workspace_default", value);
            return this;
        }

        /** Sets {@code legacy_guardrail_ids}. IDs of the v1 guardrails this policy was migrated from */
        public Builder legacyGuardrailIds(List<String> value) {
            Json.put(json, "legacy_guardrail_ids", value);
            return this;
        }

        /** Sets {@code legacy_guardrail_ids}. IDs of the v1 guardrails this policy was migrated from */
        public Builder legacyGuardrailIds(String... values) {
            Json.put(json, "legacy_guardrail_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code legacy_guardrail_ids}. IDs of the v1 guardrails this policy was migrated from */
        public Builder addLegacyGuardrailId(String value) {
            Json.add(json, "legacy_guardrail_ids", value);
            return this;
        }

        /** Sets {@code member_count}.  */
        public Builder memberCount(Long value) {
            Json.put(json, "member_count", value);
            return this;
        }

        /** Sets {@code member_count}.  */
        public Builder memberCount(long value) {
            Json.put(json, "member_count", value);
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

        /** Sets {@code replaced_legacy_guardrail_ids}. IDs of the v1 guardrails this policy replaced */
        public Builder replacedLegacyGuardrailIds(List<String> value) {
            Json.put(json, "replaced_legacy_guardrail_ids", value);
            return this;
        }

        /** Sets {@code replaced_legacy_guardrail_ids}. IDs of the v1 guardrails this policy replaced */
        public Builder replacedLegacyGuardrailIds(String... values) {
            Json.put(json, "replaced_legacy_guardrail_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code replaced_legacy_guardrail_ids}. IDs of the v1 guardrails this policy replaced */
        public Builder addReplacedLegacyGuardrailId(String value) {
            Json.add(json, "replaced_legacy_guardrail_ids", value);
            return this;
        }

        /** Sets {@code updated_at}.  */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code updated_at}. */
        public Builder updatedAtNull() {
            json.put("updated_at", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelAvailabilityGuardrailPolicySummary build() {

            Json.require(json, "api_key_count");

            Json.require(json, "config");

            Json.require(json, "id");

            Json.require(json, "member_count");

            Json.require(json, "name");

            Json.require(json, "policy_type");

            Json.require(json, "updated_at");

            return of(Json.copy(json));
        }
    }
}
