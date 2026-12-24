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
public final class CreateModelAvailabilityGuardrailPolicyRequest extends JsonValue {

    private CreateModelAvailabilityGuardrailPolicyRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateModelAvailabilityGuardrailPolicyRequest of(Object raw) {
        return raw == null ? null : new CreateModelAvailabilityGuardrailPolicyRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "policy_type", "model_availability") && raw != null;
    }

    /**
     * API key hashes
     *
     * @return JSON field {@code api_key_hashes}, {@code null} (a list or map: empty) when absent
     */
    public List<String> apiKeyHashes() {
        return getList("api_key_hashes", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code config}, {@code null} (a list or map: empty) when absent
     */
    public GuardrailModelAvailabilityPolicyAuthoringConfig config() {
        return get("config", GuardrailModelAvailabilityPolicyAuthoringConfig::of);
    }

    /**
     * Make this the workspace default for its policy type. Defaults to `false`.
     *
     * @return JSON field {@code is_workspace_default}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isWorkspaceDefault() {
        return get("is_workspace_default", Json::bool);
    }

    /**
     * Organization member user IDs
     *
     * @return JSON field {@code member_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> memberIds() {
        return getList("member_ids", Json.list(Json::string));
    }

    /**
     * When creating a new workspace default, also move the replaced default policy's explicit member and API key assignments onto this policy. Defaults to `false`.
     *
     * @return JSON field {@code move_existing_assignments}, {@code null} (a list or map: empty) when absent
     */
    public Boolean moveExistingAssignments() {
        return get("move_existing_assignments", Json::bool);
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
     * API keys that should not inherit the policy when it is the workspace default
     *
     * @return JSON field {@code opted_out_api_key_hashes}, {@code null} (a list or map: empty) when absent
     */
    public List<String> optedOutApiKeyHashes() {
        return getList("opted_out_api_key_hashes", Json.list(Json::string));
    }

    /**
     * Members that should not inherit the policy when it is the workspace default
     *
     * @return JSON field {@code opted_out_member_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> optedOutMemberIds() {
        return getList("opted_out_member_ids", Json.list(Json::string));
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
     * Workspace the policy belongs to. Required for an organization management key; a workspace-scoped key defaults to its own workspace and gets 403 for any other.
     *
     * @return JSON field {@code workspace_id}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspace_id", Json::string);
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

        /** Sets {@code api_key_hashes}. API key hashes */
        public Builder apiKeyHashes(List<String> value) {
            Json.put(json, "api_key_hashes", value);
            return this;
        }

        /** Sets {@code api_key_hashes}. API key hashes */
        public Builder apiKeyHashes(String... values) {
            Json.put(json, "api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code api_key_hashes}. API key hashes */
        public Builder addApiKeyHash(String value) {
            Json.add(json, "api_key_hashes", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(GuardrailModelAvailabilityPolicyAuthoringConfig value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(UnaryOperator<GuardrailModelAvailabilityPolicyAuthoringConfig.Builder> spec) {
            Json.put(json, "config", spec.apply(GuardrailModelAvailabilityPolicyAuthoringConfig.builder()).build());
            return this;
        }

        /** Sets {@code is_workspace_default}. Make this the workspace default for its policy type. Defaults to `false`. */
        public Builder isWorkspaceDefault(Boolean value) {
            Json.put(json, "is_workspace_default", value);
            return this;
        }

        /** Sets {@code is_workspace_default}. Make this the workspace default for its policy type. Defaults to `false`. */
        public Builder isWorkspaceDefault(boolean value) {
            Json.put(json, "is_workspace_default", value);
            return this;
        }

        /** Sets {@code member_ids}. Organization member user IDs */
        public Builder memberIds(List<String> value) {
            Json.put(json, "member_ids", value);
            return this;
        }

        /** Sets {@code member_ids}. Organization member user IDs */
        public Builder memberIds(String... values) {
            Json.put(json, "member_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code member_ids}. Organization member user IDs */
        public Builder addMemberId(String value) {
            Json.add(json, "member_ids", value);
            return this;
        }

        /** Sets {@code move_existing_assignments}. When creating a new workspace default, also move the replaced default policy's explicit member and API key assignments onto this policy. Defaults to `false`. */
        public Builder moveExistingAssignments(Boolean value) {
            Json.put(json, "move_existing_assignments", value);
            return this;
        }

        /** Sets {@code move_existing_assignments}. When creating a new workspace default, also move the replaced default policy's explicit member and API key assignments onto this policy. Defaults to `false`. */
        public Builder moveExistingAssignments(boolean value) {
            Json.put(json, "move_existing_assignments", value);
            return this;
        }

        /** Sets {@code name}. Policy name */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code opted_out_api_key_hashes}. API keys that should not inherit the policy when it is the workspace default */
        public Builder optedOutApiKeyHashes(List<String> value) {
            Json.put(json, "opted_out_api_key_hashes", value);
            return this;
        }

        /** Sets {@code opted_out_api_key_hashes}. API keys that should not inherit the policy when it is the workspace default */
        public Builder optedOutApiKeyHashes(String... values) {
            Json.put(json, "opted_out_api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code opted_out_api_key_hashes}. API keys that should not inherit the policy when it is the workspace default */
        public Builder addOptedOutApiKeyHash(String value) {
            Json.add(json, "opted_out_api_key_hashes", value);
            return this;
        }

        /** Sets {@code opted_out_member_ids}. Members that should not inherit the policy when it is the workspace default */
        public Builder optedOutMemberIds(List<String> value) {
            Json.put(json, "opted_out_member_ids", value);
            return this;
        }

        /** Sets {@code opted_out_member_ids}. Members that should not inherit the policy when it is the workspace default */
        public Builder optedOutMemberIds(String... values) {
            Json.put(json, "opted_out_member_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code opted_out_member_ids}. Members that should not inherit the policy when it is the workspace default */
        public Builder addOptedOutMemberId(String value) {
            Json.add(json, "opted_out_member_ids", value);
            return this;
        }

        /** Sets {@code policy_type}.  */
        public Builder policyType(String value) {
            Json.put(json, "policy_type", value);
            return this;
        }

        /** Sets {@code workspace_id}. Workspace the policy belongs to. Required for an organization management key; a workspace-scoped key defaults to its own workspace and gets 403 for any other. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateModelAvailabilityGuardrailPolicyRequest build() {

            Json.require(json, "config");

            Json.require(json, "name");

            Json.require(json, "policy_type");

            return of(Json.copy(json));
        }
    }
}
