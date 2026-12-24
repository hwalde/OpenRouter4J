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
public final class CapacityGuardrailPolicySummary extends JsonValue {

    private CapacityGuardrailPolicySummary(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CapacityGuardrailPolicySummary of(Object raw) {
        return raw == null ? null : new CapacityGuardrailPolicySummary(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "policy_type", "rate_limit") && raw != null;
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
    public GuardrailCapacityPolicyConfig config() {
        return get("config", GuardrailCapacityPolicyConfig::of);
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
     *
     *
     * @return JSON field {@code is_workspace_default}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isWorkspaceDefault() {
        return get("is_workspace_default", Json::bool);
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
            json.put("policy_type", "rate_limit");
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
        public Builder config(GuardrailCapacityPolicyConfig value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(UnaryOperator<GuardrailCapacityPolicyConfig.Builder> spec) {
            Json.put(json, "config", spec.apply(GuardrailCapacityPolicyConfig.builder()).build());
            return this;
        }

        /** Sets {@code id}. Policy ID */
        public Builder id(String value) {
            Json.put(json, "id", value);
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

        public CapacityGuardrailPolicySummary build() {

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
