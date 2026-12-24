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
public final class ModerationGuardrailPolicyDetail extends JsonValue {

    private ModerationGuardrailPolicyDetail(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModerationGuardrailPolicyDetail of(Object raw) {
        return raw == null ? null : new ModerationGuardrailPolicyDetail(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "policy_type", "moderation") && raw != null;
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
    public GuardrailModerationPolicyConfig config() {
        return get("config", GuardrailModerationPolicyConfig::of);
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
     * Whether this is an account-owned policy rather than a workspace policy
     *
     * @return JSON field {@code is_account_policy}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isAccountPolicy() {
        return get("is_account_policy", Json::bool);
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
     * Organization member user IDs
     *
     * @return JSON field {@code member_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> memberIds() {
        return getList("member_ids", Json.list(Json::string));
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
     * API key hashes
     *
     * @return JSON field {@code opted_out_api_key_hashes}, {@code null} (a list or map: empty) when absent
     */
    public List<String> optedOutApiKeyHashes() {
        return getList("opted_out_api_key_hashes", Json.list(Json::string));
    }

    /**
     * Organization member user IDs
     *
     * @return JSON field {@code opted_out_member_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> optedOutMemberIds() {
        return getList("opted_out_member_ids", Json.list(Json::string));
    }

    /**
     * API keys that have a different policy of this type assigned directly
     *
     * @return JSON field {@code overridden_api_key_hashes}, {@code null} (a list or map: empty) when absent
     */
    public List<String> overriddenApiKeyHashes() {
        return getList("overridden_api_key_hashes", Json.list(Json::string));
    }

    /**
     * Members that have a different policy of this type assigned directly
     *
     * @return JSON field {@code overridden_member_ids}, {@code null} (a list or map: empty) when absent
     */
    public List<String> overriddenMemberIds() {
        return getList("overridden_member_ids", Json.list(Json::string));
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
     * `legacy_mapping` when the policy is synced from a v1 guardrail, `account_default` when it is an account-wide default, otherwise `null`
     *
     * @return JSON field {@code reference}, {@code null} (a list or map: empty) when absent
     */
    public String reference() {
        return get("reference", Json::string);
    }

    /**
     * Whether this workspace copy replaced a v1 workspace default guardrail that still exists; it cannot be deleted
     *
     * @return JSON field {@code replaces_legacy_default}, {@code null} (a list or map: empty) when absent
     */
    public Boolean replacesLegacyDefault() {
        return get("replaces_legacy_default", Json::bool);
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
            json.put("policy_type", "moderation");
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
        public Builder config(GuardrailModerationPolicyConfig value) {
            Json.put(json, "config", value);
            return this;
        }

        /** Sets {@code config}.  */
        public Builder config(UnaryOperator<GuardrailModerationPolicyConfig.Builder> spec) {
            Json.put(json, "config", spec.apply(GuardrailModerationPolicyConfig.builder()).build());
            return this;
        }

        /** Sets {@code id}. Policy ID */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code is_account_policy}. Whether this is an account-owned policy rather than a workspace policy */
        public Builder isAccountPolicy(Boolean value) {
            Json.put(json, "is_account_policy", value);
            return this;
        }

        /** Sets {@code is_account_policy}. Whether this is an account-owned policy rather than a workspace policy */
        public Builder isAccountPolicy(boolean value) {
            Json.put(json, "is_account_policy", value);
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

        /** Adds one entry to {@code opted_out_api_key_hashes}. API key hashes */
        public Builder addOptedOutApiKeyHash(String value) {
            Json.add(json, "opted_out_api_key_hashes", value);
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

        /** Adds one entry to {@code opted_out_member_ids}. Organization member user IDs */
        public Builder addOptedOutMemberId(String value) {
            Json.add(json, "opted_out_member_ids", value);
            return this;
        }

        /** Sets {@code overridden_api_key_hashes}. API keys that have a different policy of this type assigned directly */
        public Builder overriddenApiKeyHashes(List<String> value) {
            Json.put(json, "overridden_api_key_hashes", value);
            return this;
        }

        /** Sets {@code overridden_api_key_hashes}. API keys that have a different policy of this type assigned directly */
        public Builder overriddenApiKeyHashes(String... values) {
            Json.put(json, "overridden_api_key_hashes", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code overridden_api_key_hashes}. API keys that have a different policy of this type assigned directly */
        public Builder addOverriddenApiKeyHash(String value) {
            Json.add(json, "overridden_api_key_hashes", value);
            return this;
        }

        /** Sets {@code overridden_member_ids}. Members that have a different policy of this type assigned directly */
        public Builder overriddenMemberIds(List<String> value) {
            Json.put(json, "overridden_member_ids", value);
            return this;
        }

        /** Sets {@code overridden_member_ids}. Members that have a different policy of this type assigned directly */
        public Builder overriddenMemberIds(String... values) {
            Json.put(json, "overridden_member_ids", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code overridden_member_ids}. Members that have a different policy of this type assigned directly */
        public Builder addOverriddenMemberId(String value) {
            Json.add(json, "overridden_member_ids", value);
            return this;
        }

        /** Sets {@code policy_type}.  */
        public Builder policyType(String value) {
            Json.put(json, "policy_type", value);
            return this;
        }

        /** Sets {@code reference}. `legacy_mapping` when the policy is synced from a v1 guardrail, `account_default` when it is an account-wide default, otherwise `null` */
        public Builder reference(String value) {
            Json.put(json, "reference", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reference}. */
        public Builder referenceNull() {
            json.put("reference", JSONObject.NULL);
            return this;
        }

        /** Sets {@code replaces_legacy_default}. Whether this workspace copy replaced a v1 workspace default guardrail that still exists; it cannot be deleted */
        public Builder replacesLegacyDefault(Boolean value) {
            Json.put(json, "replaces_legacy_default", value);
            return this;
        }

        /** Sets {@code replaces_legacy_default}. Whether this workspace copy replaced a v1 workspace default guardrail that still exists; it cannot be deleted */
        public Builder replacesLegacyDefault(boolean value) {
            Json.put(json, "replaces_legacy_default", value);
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

        public ModerationGuardrailPolicyDetail build() {

            Json.require(json, "api_key_hashes");

            Json.require(json, "config");

            Json.require(json, "id");

            Json.require(json, "member_ids");

            Json.require(json, "name");

            Json.require(json, "opted_out_api_key_hashes");

            Json.require(json, "overridden_api_key_hashes");

            Json.require(json, "policy_type");

            Json.require(json, "updated_at");

            return of(Json.copy(json));
        }
    }
}
