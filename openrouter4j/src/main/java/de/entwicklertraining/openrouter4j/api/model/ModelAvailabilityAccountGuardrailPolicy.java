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
public final class ModelAvailabilityAccountGuardrailPolicy extends JsonValue {

    private ModelAvailabilityAccountGuardrailPolicy(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelAvailabilityAccountGuardrailPolicy of(Object raw) {
        return raw == null ? null : new ModelAvailabilityAccountGuardrailPolicy(Json.wire(raw));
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
     *
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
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
     * @return JSON field {@code is_default}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isDefault() {
        return get("is_default", Json::bool);
    }

    /**
     * Kept in sync with a v1 guardrail; saving changes creates an account copy
     *
     * @return JSON field {@code is_synced}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isSynced() {
        return get("is_synced", Json::bool);
    }

    /**
     * Synced from a v1 workspace default guardrail
     *
     * @return JSON field {@code is_workspace_default_synced}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isWorkspaceDefaultSynced() {
        return get("is_workspace_default_synced", Json::bool);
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
     * @return JSON field {@code opted_out_workspace_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> optedOutWorkspaceIds() {
        return getList("opted_out_workspace_ids", Json.list(Json::string));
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

    /**
     *
     *
     * @return JSON field {@code workspace_count}, {@code null} (a list or map: empty) when absent
     */
    public Long workspaceCount() {
        return get("workspace_count", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code workspace_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> workspaceIds() {
        return getList("workspace_ids", Json.list(Json::string));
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

        /** Sets {@code created_at}.  */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code id}. Policy ID */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code is_default}.  */
        public Builder isDefault(Boolean value) {
            Json.put(json, "is_default", value);
            return this;
        }

        /** Sets {@code is_default}.  */
        public Builder isDefault(boolean value) {
            Json.put(json, "is_default", value);
            return this;
        }

        /** Sets {@code is_synced}. Kept in sync with a v1 guardrail; saving changes creates an account copy */
        public Builder isSynced(Boolean value) {
            Json.put(json, "is_synced", value);
            return this;
        }

        /** Sets {@code is_synced}. Kept in sync with a v1 guardrail; saving changes creates an account copy */
        public Builder isSynced(boolean value) {
            Json.put(json, "is_synced", value);
            return this;
        }

        /** Sets {@code is_workspace_default_synced}. Synced from a v1 workspace default guardrail */
        public Builder isWorkspaceDefaultSynced(Boolean value) {
            Json.put(json, "is_workspace_default_synced", value);
            return this;
        }

        /** Sets {@code is_workspace_default_synced}. Synced from a v1 workspace default guardrail */
        public Builder isWorkspaceDefaultSynced(boolean value) {
            Json.put(json, "is_workspace_default_synced", value);
            return this;
        }

        /** Sets {@code name}. Policy name */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code opted_out_workspace_ids}.  */
        public Builder optedOutWorkspaceIds(List<String> value) {
            Json.put(json, "opted_out_workspace_ids", value);
            return this;
        }

        /** Sets {@code opted_out_workspace_ids}.  */
        public Builder optedOutWorkspaceIds(String... values) {
            Json.put(json, "opted_out_workspace_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code opted_out_workspace_ids}.  */
        public Builder addOptedOutWorkspaceId(String value) {
            Json.add(json, "opted_out_workspace_ids", value);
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

        /** Sets {@code workspace_count}.  */
        public Builder workspaceCount(Long value) {
            Json.put(json, "workspace_count", value);
            return this;
        }

        /** Sets {@code workspace_count}.  */
        public Builder workspaceCount(long value) {
            Json.put(json, "workspace_count", value);
            return this;
        }

        /** Sets {@code workspace_ids}.  */
        public Builder workspaceIds(List<String> value) {
            Json.put(json, "workspace_ids", value);
            return this;
        }

        /** Sets {@code workspace_ids}.  */
        public Builder workspaceIds(String... values) {
            Json.put(json, "workspace_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code workspace_ids}.  */
        public Builder addWorkspaceId(String value) {
            Json.add(json, "workspace_ids", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelAvailabilityAccountGuardrailPolicy build() {

            Json.require(json, "config");

            Json.require(json, "created_at");

            Json.require(json, "id");

            Json.require(json, "is_default");

            Json.require(json, "is_synced");

            Json.require(json, "is_workspace_default_synced");

            Json.require(json, "name");

            Json.require(json, "opted_out_workspace_ids");

            Json.require(json, "policy_type");

            Json.require(json, "updated_at");

            Json.require(json, "workspace_count");

            Json.require(json, "workspace_ids");

            return of(Json.copy(json));
        }
    }
}
