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
public final class UpdateModelAvailabilityGuardrailPolicyRequest extends JsonValue {

    private UpdateModelAvailabilityGuardrailPolicyRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateModelAvailabilityGuardrailPolicyRequest of(Object raw) {
        return raw == null ? null : new UpdateModelAvailabilityGuardrailPolicyRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Complete new list of assigned API keys. Send together with `member_ids`, or omit both to keep the stored assignments.
     *
     * @return JSON field {@code api_key_hashes}, or {@code null} when absent
     */
    public List<String> apiKeyHashes() {
        return get("api_key_hashes", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code config}, or {@code null} when absent
     */
    public GuardrailModelAvailabilityPolicyAuthoringConfig config() {
        return get("config", GuardrailModelAvailabilityPolicyAuthoringConfig::of);
    }

    /**
     * Omit to keep the stored default status; `false` unsets the policy as the workspace default.
     *
     * @return JSON field {@code is_workspace_default}, or {@code null} when absent
     */
    public Boolean isWorkspaceDefault() {
        return get("is_workspace_default", Json::bool);
    }

    /**
     * Complete new list of assigned members. Send together with `api_key_hashes`, or omit both to keep the stored assignments.
     *
     * @return JSON field {@code member_ids}, or {@code null} when absent
     */
    public List<String> memberIds() {
        return get("member_ids", Json.list(Json::string));
    }

    /**
     * Policy name
     *
     * @return JSON field {@code name}, or {@code null} when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * API key hashes
     *
     * @return JSON field {@code opted_out_api_key_hashes}, or {@code null} when absent
     */
    public List<String> optedOutApiKeyHashes() {
        return get("opted_out_api_key_hashes", Json.list(Json::string));
    }

    /**
     * Organization member user IDs
     *
     * @return JSON field {@code opted_out_member_ids}, or {@code null} when absent
     */
    public List<String> optedOutMemberIds() {
        return get("opted_out_member_ids", Json.list(Json::string));
    }

    /**
     * Workspace the policy belongs to. Required for an organization management key; a workspace-scoped key defaults to its own workspace and gets 403 for any other.
     *
     * @return JSON field {@code workspace_id}, or {@code null} when absent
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
        }

        /** Sets {@code api_key_hashes}. Complete new list of assigned API keys. Send together with `member_ids`, or omit both to keep the stored assignments. */
        public Builder apiKeyHashes(List<String> value) {
            Json.put(json, "api_key_hashes", value);
            return this;
        }

        /** Sets {@code api_key_hashes}. Complete new list of assigned API keys. Send together with `member_ids`, or omit both to keep the stored assignments. */
        public Builder apiKeyHashes(String... values) {
            Json.put(json, "api_key_hashes", java.util.Arrays.asList(values));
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

        /** Sets {@code is_workspace_default}. Omit to keep the stored default status; `false` unsets the policy as the workspace default. */
        public Builder isWorkspaceDefault(Boolean value) {
            Json.put(json, "is_workspace_default", value);
            return this;
        }

        /** Sets {@code is_workspace_default}. Omit to keep the stored default status; `false` unsets the policy as the workspace default. */
        public Builder isWorkspaceDefault(boolean value) {
            Json.put(json, "is_workspace_default", value);
            return this;
        }

        /** Sets {@code member_ids}. Complete new list of assigned members. Send together with `api_key_hashes`, or omit both to keep the stored assignments. */
        public Builder memberIds(List<String> value) {
            Json.put(json, "member_ids", value);
            return this;
        }

        /** Sets {@code member_ids}. Complete new list of assigned members. Send together with `api_key_hashes`, or omit both to keep the stored assignments. */
        public Builder memberIds(String... values) {
            Json.put(json, "member_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code name}. Policy name */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code opted_out_api_key_hashes}. API key hashes */
        public Builder optedOutApiKeyHashes(List<String> value) {
            Json.put(json, "opted_out_api_key_hashes", value);
            return this;
        }

        /** Sets {@code opted_out_api_key_hashes}. API key hashes */
        public Builder optedOutApiKeyHashes(String... values) {
            Json.put(json, "opted_out_api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code opted_out_member_ids}. Organization member user IDs */
        public Builder optedOutMemberIds(List<String> value) {
            Json.put(json, "opted_out_member_ids", value);
            return this;
        }

        /** Sets {@code opted_out_member_ids}. Organization member user IDs */
        public Builder optedOutMemberIds(String... values) {
            Json.put(json, "opted_out_member_ids", java.util.Arrays.asList(values));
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

        public UpdateModelAvailabilityGuardrailPolicyRequest build() {

            Json.require(json, "config");

            Json.require(json, "name");

            return of(json);
        }
    }
}
