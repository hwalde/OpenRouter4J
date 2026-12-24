package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The updated API key information
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateKeysResultData extends JsonValue {

    private UpdateKeysResultData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateKeysResultData of(Object raw) {
        return raw == null ? null : new UpdateKeysResultData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "byok_usage") && Json.has(raw, "byok_usage_daily") && Json.has(raw, "byok_usage_monthly") && Json.has(raw, "byok_usage_weekly") && Json.has(raw, "created_at") && Json.has(raw, "creator_user_id") && Json.has(raw, "disabled") && Json.has(raw, "external_user") && Json.has(raw, "hash") && Json.has(raw, "include_byok_in_limit") && Json.has(raw, "label") && Json.has(raw, "last_used_at") && Json.has(raw, "limit") && Json.has(raw, "limit_remaining") && Json.has(raw, "limit_reset") && Json.has(raw, "name") && Json.has(raw, "tags") && Json.has(raw, "updated_at") && Json.has(raw, "usage") && Json.has(raw, "usage_daily") && Json.has(raw, "usage_monthly") && Json.has(raw, "usage_weekly") && Json.has(raw, "workspace_id") && raw != null;
    }

    /**
     * Total external BYOK usage (in USD) for the API key. This is the inference cost OpenRouter records for requests served through your own provider keys, computed from token counts and configured prices, not the amount your provider invoices you. It is not included in the `usage*` fields.
     *
     * @return JSON field {@code byok_usage}, {@code null} (a list or map: empty) when absent
     */
    public Double byokUsage() {
        return get("byok_usage", Json::number);
    }

    /**
     * External BYOK usage (in USD) for the current UTC day
     *
     * @return JSON field {@code byok_usage_daily}, {@code null} (a list or map: empty) when absent
     */
    public Double byokUsageDaily() {
        return get("byok_usage_daily", Json::number);
    }

    /**
     * External BYOK usage (in USD) for the current UTC calendar month, resetting at 00:00 UTC on the 1st.
     *
     * @return JSON field {@code byok_usage_monthly}, {@code null} (a list or map: empty) when absent
     */
    public Double byokUsageMonthly() {
        return get("byok_usage_monthly", Json::number);
    }

    /**
     * External BYOK usage (in USD) for the current UTC week (Monday-Sunday)
     *
     * @return JSON field {@code byok_usage_weekly}, {@code null} (a list or map: empty) when absent
     */
    public Double byokUsageWeekly() {
        return get("byok_usage_weekly", Json::number);
    }

    /**
     * ISO 8601 timestamp of when the API key was created
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /**
     * The user ID of the key creator. For organization-owned keys, this is the member who owns the key, or null for a workspace-owned key. It is also null when the management key lacks permission to view organization or workspace members, so null alone does not mean the key is workspace-owned. For individual users, this is the user's own ID.
     *
     * @return JSON field {@code creator_user_id}, {@code null} (a list or map: empty) when absent
     */
    public String creatorUserId() {
        return get("creator_user_id", Json::string);
    }

    /**
     * Whether the API key is disabled
     *
     * @return JSON field {@code disabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean disabled() {
        return get("disabled", Json::bool);
    }

    /**
     * ISO 8601 UTC timestamp when the API key expires, or null if no expiration
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public String expiresAt() {
        return get("expires_at", Json::string);
    }

    /**
     * Partner's end-user identifier used for attribution.
     *
     * @return JSON field {@code external_user}, {@code null} (a list or map: empty) when absent
     */
    public String externalUser() {
        return get("external_user", Json::string);
    }

    /**
     * Unique hash identifier for the API key
     *
     * @return JSON field {@code hash}, {@code null} (a list or map: empty) when absent
     */
    public String hash() {
        return get("hash", Json::string);
    }

    /**
     * Whether external BYOK usage counts toward this key's limit. When false, only credit usage is checked against `limit`.
     *
     * @return JSON field {@code include_byok_in_limit}, {@code null} (a list or map: empty) when absent
     */
    public Boolean includeByokInLimit() {
        return get("include_byok_in_limit", Json::bool);
    }

    /**
     * Human-readable label for the API key
     *
     * @return JSON field {@code label}, {@code null} (a list or map: empty) when absent
     */
    public String label() {
        return get("label", Json::string);
    }

    /**
     * ISO 8601 UTC timestamp of the most recent usage recorded for the API key, or null if no usage has been recorded since the end of 2025
     *
     * @return JSON field {@code last_used_at}, {@code null} (a list or map: empty) when absent
     */
    public String lastUsedAt() {
        return get("last_used_at", Json::string);
    }

    /**
     * Spending limit for the API key in USD
     *
     * @return JSON field {@code limit}, {@code null} (a list or map: empty) when absent
     */
    public Double limit() {
        return get("limit", Json::number);
    }

    /**
     * Remaining spending limit in USD. Credit usage always counts toward `limit`; BYOK usage counts only when `include_byok_in_limit` is true.
     *
     * @return JSON field {@code limit_remaining}, {@code null} (a list or map: empty) when absent
     */
    public Double limitRemaining() {
        return get("limit_remaining", Json::number);
    }

    /**
     * Type of limit reset for the API key
     *
     * @return JSON field {@code limit_reset}, {@code null} (a list or map: empty) when absent
     */
    public String limitReset() {
        return get("limit_reset", Json::string);
    }

    /**
     * Name of the API key
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Custom key-value tags attached to this API key.
     *
     * @return JSON field {@code tags}, {@code null} (a list or map: empty) when absent
     */
    public List<UpdateKeysResultDataTagsItem> tags() {
        return getList("tags", Json.list(UpdateKeysResultDataTagsItem::of));
    }

    /**
     * ISO 8601 timestamp of when the API key was last updated
     *
     * @return JSON field {@code updated_at}, {@code null} (a list or map: empty) when absent
     */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    /**
     * Total OpenRouter credit usage (in USD) for the API key: the spend allocated to this key, including requests funded from a credit pool. It is not a debit total for the account balance. It excludes external BYOK inference cost, which is reported separately in `byok_usage`, but a BYOK platform fee, where charged, is credit spend and is included here.
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public Double usage() {
        return get("usage", Json::number);
    }

    /**
     * OpenRouter credit usage (in USD) for the current UTC day. Excludes external BYOK inference cost.
     *
     * @return JSON field {@code usage_daily}, {@code null} (a list or map: empty) when absent
     */
    public Double usageDaily() {
        return get("usage_daily", Json::number);
    }

    /**
     * OpenRouter credit usage (in USD) for the current UTC calendar month, resetting at 00:00 UTC on the 1st. Excludes external BYOK inference cost.
     *
     * @return JSON field {@code usage_monthly}, {@code null} (a list or map: empty) when absent
     */
    public Double usageMonthly() {
        return get("usage_monthly", Json::number);
    }

    /**
     * OpenRouter credit usage (in USD) for the current UTC week (Monday-Sunday). Excludes external BYOK inference cost.
     *
     * @return JSON field {@code usage_weekly}, {@code null} (a list or map: empty) when absent
     */
    public Double usageWeekly() {
        return get("usage_weekly", Json::number);
    }

    /**
     * The workspace ID this API key belongs to.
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
        }

        /** Sets {@code byok_usage}. Total external BYOK usage (in USD) for the API key. This is the inference cost OpenRouter records for requests served through your own provider keys, computed from token counts and configured prices, not the amount your provider invoices you. It is not included in the `usage*` fields. */
        public Builder byokUsage(Double value) {
            Json.put(json, "byok_usage", value);
            return this;
        }

        /** Sets {@code byok_usage}. Total external BYOK usage (in USD) for the API key. This is the inference cost OpenRouter records for requests served through your own provider keys, computed from token counts and configured prices, not the amount your provider invoices you. It is not included in the `usage*` fields. */
        public Builder byokUsage(double value) {
            Json.put(json, "byok_usage", value);
            return this;
        }

        /** Sets {@code byok_usage_daily}. External BYOK usage (in USD) for the current UTC day */
        public Builder byokUsageDaily(Double value) {
            Json.put(json, "byok_usage_daily", value);
            return this;
        }

        /** Sets {@code byok_usage_daily}. External BYOK usage (in USD) for the current UTC day */
        public Builder byokUsageDaily(double value) {
            Json.put(json, "byok_usage_daily", value);
            return this;
        }

        /** Sets {@code byok_usage_monthly}. External BYOK usage (in USD) for the current UTC calendar month, resetting at 00:00 UTC on the 1st. */
        public Builder byokUsageMonthly(Double value) {
            Json.put(json, "byok_usage_monthly", value);
            return this;
        }

        /** Sets {@code byok_usage_monthly}. External BYOK usage (in USD) for the current UTC calendar month, resetting at 00:00 UTC on the 1st. */
        public Builder byokUsageMonthly(double value) {
            Json.put(json, "byok_usage_monthly", value);
            return this;
        }

        /** Sets {@code byok_usage_weekly}. External BYOK usage (in USD) for the current UTC week (Monday-Sunday) */
        public Builder byokUsageWeekly(Double value) {
            Json.put(json, "byok_usage_weekly", value);
            return this;
        }

        /** Sets {@code byok_usage_weekly}. External BYOK usage (in USD) for the current UTC week (Monday-Sunday) */
        public Builder byokUsageWeekly(double value) {
            Json.put(json, "byok_usage_weekly", value);
            return this;
        }

        /** Sets {@code created_at}. ISO 8601 timestamp of when the API key was created */
        public Builder createdAt(String value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code creator_user_id}. The user ID of the key creator. For organization-owned keys, this is the member who owns the key, or null for a workspace-owned key. It is also null when the management key lacks permission to view organization or workspace members, so null alone does not mean the key is workspace-owned. For individual users, this is the user's own ID. */
        public Builder creatorUserId(String value) {
            Json.put(json, "creator_user_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code creator_user_id}. */
        public Builder creatorUserIdNull() {
            json.put("creator_user_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code disabled}. Whether the API key is disabled */
        public Builder disabled(Boolean value) {
            Json.put(json, "disabled", value);
            return this;
        }

        /** Sets {@code disabled}. Whether the API key is disabled */
        public Builder disabled(boolean value) {
            Json.put(json, "disabled", value);
            return this;
        }

        /** Sets {@code expires_at}. ISO 8601 UTC timestamp when the API key expires, or null if no expiration */
        public Builder expiresAt(String value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code expires_at}. */
        public Builder expiresAtNull() {
            json.put("expires_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code external_user}. Partner's end-user identifier used for attribution. */
        public Builder externalUser(String value) {
            Json.put(json, "external_user", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code external_user}. */
        public Builder externalUserNull() {
            json.put("external_user", JSONObject.NULL);
            return this;
        }

        /** Sets {@code hash}. Unique hash identifier for the API key */
        public Builder hash(String value) {
            Json.put(json, "hash", value);
            return this;
        }

        /** Sets {@code include_byok_in_limit}. Whether external BYOK usage counts toward this key's limit. When false, only credit usage is checked against `limit`. */
        public Builder includeByokInLimit(Boolean value) {
            Json.put(json, "include_byok_in_limit", value);
            return this;
        }

        /** Sets {@code include_byok_in_limit}. Whether external BYOK usage counts toward this key's limit. When false, only credit usage is checked against `limit`. */
        public Builder includeByokInLimit(boolean value) {
            Json.put(json, "include_byok_in_limit", value);
            return this;
        }

        /** Sets {@code label}. Human-readable label for the API key */
        public Builder label(String value) {
            Json.put(json, "label", value);
            return this;
        }

        /** Sets {@code last_used_at}. ISO 8601 UTC timestamp of the most recent usage recorded for the API key, or null if no usage has been recorded since the end of 2025 */
        public Builder lastUsedAt(String value) {
            Json.put(json, "last_used_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code last_used_at}. */
        public Builder lastUsedAtNull() {
            json.put("last_used_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code limit}. Spending limit for the API key in USD */
        public Builder limit(Double value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sets {@code limit}. Spending limit for the API key in USD */
        public Builder limit(double value) {
            Json.put(json, "limit", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code limit}. */
        public Builder limitNull() {
            json.put("limit", JSONObject.NULL);
            return this;
        }

        /** Sets {@code limit_remaining}. Remaining spending limit in USD. Credit usage always counts toward `limit`; BYOK usage counts only when `include_byok_in_limit` is true. */
        public Builder limitRemaining(Double value) {
            Json.put(json, "limit_remaining", value);
            return this;
        }

        /** Sets {@code limit_remaining}. Remaining spending limit in USD. Credit usage always counts toward `limit`; BYOK usage counts only when `include_byok_in_limit` is true. */
        public Builder limitRemaining(double value) {
            Json.put(json, "limit_remaining", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code limit_remaining}. */
        public Builder limitRemainingNull() {
            json.put("limit_remaining", JSONObject.NULL);
            return this;
        }

        /** Sets {@code limit_reset}. Type of limit reset for the API key */
        public Builder limitReset(String value) {
            Json.put(json, "limit_reset", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code limit_reset}. */
        public Builder limitResetNull() {
            json.put("limit_reset", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}. Name of the API key */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code tags}. Custom key-value tags attached to this API key. */
        public Builder tags(List<UpdateKeysResultDataTagsItem> value) {
            Json.put(json, "tags", value);
            return this;
        }

        /** Sets {@code tags}. Custom key-value tags attached to this API key. */
        public Builder tags(UpdateKeysResultDataTagsItem... values) {
            Json.put(json, "tags", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tags}. Custom key-value tags attached to this API key. */
        public Builder addTag(UpdateKeysResultDataTagsItem value) {
            Json.add(json, "tags", value);
            return this;
        }

        /** Adds one entry to {@code tags}. Custom key-value tags attached to this API key. */
        public Builder addTag(UnaryOperator<UpdateKeysResultDataTagsItem.Builder> spec) {
            Json.add(json, "tags", spec.apply(UpdateKeysResultDataTagsItem.builder()).build());
            return this;
        }

        /** Sets {@code updated_at}. ISO 8601 timestamp of when the API key was last updated */
        public Builder updatedAt(String value) {
            Json.put(json, "updated_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code updated_at}. */
        public Builder updatedAtNull() {
            json.put("updated_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code usage}. Total OpenRouter credit usage (in USD) for the API key: the spend allocated to this key, including requests funded from a credit pool. It is not a debit total for the account balance. It excludes external BYOK inference cost, which is reported separately in `byok_usage`, but a BYOK platform fee, where charged, is credit spend and is included here. */
        public Builder usage(Double value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}. Total OpenRouter credit usage (in USD) for the API key: the spend allocated to this key, including requests funded from a credit pool. It is not a debit total for the account balance. It excludes external BYOK inference cost, which is reported separately in `byok_usage`, but a BYOK platform fee, where charged, is credit spend and is included here. */
        public Builder usage(double value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage_daily}. OpenRouter credit usage (in USD) for the current UTC day. Excludes external BYOK inference cost. */
        public Builder usageDaily(Double value) {
            Json.put(json, "usage_daily", value);
            return this;
        }

        /** Sets {@code usage_daily}. OpenRouter credit usage (in USD) for the current UTC day. Excludes external BYOK inference cost. */
        public Builder usageDaily(double value) {
            Json.put(json, "usage_daily", value);
            return this;
        }

        /** Sets {@code usage_monthly}. OpenRouter credit usage (in USD) for the current UTC calendar month, resetting at 00:00 UTC on the 1st. Excludes external BYOK inference cost. */
        public Builder usageMonthly(Double value) {
            Json.put(json, "usage_monthly", value);
            return this;
        }

        /** Sets {@code usage_monthly}. OpenRouter credit usage (in USD) for the current UTC calendar month, resetting at 00:00 UTC on the 1st. Excludes external BYOK inference cost. */
        public Builder usageMonthly(double value) {
            Json.put(json, "usage_monthly", value);
            return this;
        }

        /** Sets {@code usage_weekly}. OpenRouter credit usage (in USD) for the current UTC week (Monday-Sunday). Excludes external BYOK inference cost. */
        public Builder usageWeekly(Double value) {
            Json.put(json, "usage_weekly", value);
            return this;
        }

        /** Sets {@code usage_weekly}. OpenRouter credit usage (in USD) for the current UTC week (Monday-Sunday). Excludes external BYOK inference cost. */
        public Builder usageWeekly(double value) {
            Json.put(json, "usage_weekly", value);
            return this;
        }

        /** Sets {@code workspace_id}. The workspace ID this API key belongs to. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateKeysResultData build() {

            Json.require(json, "byok_usage");

            Json.require(json, "byok_usage_daily");

            Json.require(json, "byok_usage_monthly");

            Json.require(json, "byok_usage_weekly");

            Json.require(json, "created_at");

            Json.require(json, "creator_user_id");

            Json.require(json, "disabled");

            Json.require(json, "external_user");

            Json.require(json, "hash");

            Json.require(json, "include_byok_in_limit");

            Json.require(json, "label");

            Json.require(json, "last_used_at");

            Json.require(json, "limit");

            Json.require(json, "limit_remaining");

            Json.require(json, "limit_reset");

            Json.require(json, "name");

            Json.require(json, "tags");

            Json.require(json, "updated_at");

            Json.require(json, "usage");

            Json.require(json, "usage_daily");

            Json.require(json, "usage_monthly");

            Json.require(json, "usage_weekly");

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}
