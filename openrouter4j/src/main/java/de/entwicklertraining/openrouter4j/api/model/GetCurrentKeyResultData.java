package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Current API key information
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetCurrentKeyResultData extends JsonValue {

    private GetCurrentKeyResultData(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GetCurrentKeyResultData of(Object raw) {
        return raw == null ? null : new GetCurrentKeyResultData(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "allowed_data_regions") && Json.has(raw, "budgets") && Json.has(raw, "byok_usage") && Json.has(raw, "byok_usage_daily") && Json.has(raw, "byok_usage_monthly") && Json.has(raw, "byok_usage_weekly") && Json.has(raw, "creator_user_id") && Json.has(raw, "data_policy") && Json.has(raw, "effective_budget") && Json.has(raw, "free_model_daily_requests") && Json.has(raw, "include_byok_in_limit") && Json.has(raw, "is_free_tier") && Json.has(raw, "is_management_key") && Json.has(raw, "is_provisioning_key") && Json.has(raw, "label") && Json.has(raw, "limit") && Json.has(raw, "limit_remaining") && Json.has(raw, "limit_reset") && Json.has(raw, "organization_id") && Json.has(raw, "rate_limit") && Json.has(raw, "usage") && Json.has(raw, "usage_daily") && Json.has(raw, "usage_monthly") && Json.has(raw, "usage_weekly") && Json.has(raw, "workspace_id") && raw != null;
    }

    /**
     * Data regions permitted for this API key by the guardrail policies on the key and the account regional-routing entitlement. Empty when no region is permitted. Reflects region policy only: other key restrictions, such as management keys being blocked from inference, still apply.
     *
     * @return JSON field {@code allowed_data_regions}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedDataRegions() {
        return getList("allowed_data_regions", Json.list(Json::string));
    }

    /**
     * Every budget layer enforcement checks for requests made with this key, in the order it checks them: guardrail budgets, workspace budgets, then the key's own limit. Empty when nothing is budgeted. `effective_budget` is the budget that blocks requests first: the entry enforcement rejects on when one is already spent, otherwise the entry with the least `remaining_usd`; null when nothing is budgeted. `limit` and `limit_remaining` above describe only the key's own limit.
     *
     * @return JSON field {@code budgets}, {@code null} (a list or map: empty) when absent
     */
    public List<KeyBudget> budgets() {
        return getList("budgets", Json.list(KeyBudget::of));
    }

    /**
     * Total external BYOK usage (in USD) for the API key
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
     * External BYOK usage (in USD) for current UTC month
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
     * The user ID of the key creator. For organization-owned keys, this is the member who created the key. For individual users, this is the user's own ID.
     *
     * @return JSON field {@code creator_user_id}, {@code null} (a list or map: empty) when absent
     */
    public String creatorUserId() {
        return get("creator_user_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code data_policy}, {@code null} (a list or map: empty) when absent
     */
    public KeyDataPolicy dataPolicy() {
        return get("data_policy", KeyDataPolicy::of);
    }

    /**
     *
     *
     * @return JSON field {@code effective_budget}, {@code null} (a list or map: empty) when absent
     */
    public KeyBudget effectiveBudget() {
        return get("effective_budget", KeyBudget::of);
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
     *
     *
     * @return JSON field {@code free_model_daily_requests}, {@code null} (a list or map: empty) when absent
     */
    public FreeModelDailyRequests freeModelDailyRequests() {
        return get("free_model_daily_requests", FreeModelDailyRequests::of);
    }

    /**
     * Whether to include external BYOK usage in the credit limit
     *
     * @return JSON field {@code include_byok_in_limit}, {@code null} (a list or map: empty) when absent
     */
    public Boolean includeByokInLimit() {
        return get("include_byok_in_limit", Json::bool);
    }

    /**
     * Whether this is a free tier API key
     *
     * @return JSON field {@code is_free_tier}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isFreeTier() {
        return get("is_free_tier", Json::bool);
    }

    /**
     * Whether this is a management key
     *
     * @return JSON field {@code is_management_key}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isManagementKey() {
        return get("is_management_key", Json::bool);
    }

    /**
     * Whether this is a management key
     *
     * @return JSON field {@code is_provisioning_key}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public Boolean isProvisioningKey() {
        return get("is_provisioning_key", Json::bool);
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
     * Spending limit for the API key in USD
     *
     * @return JSON field {@code limit}, {@code null} (a list or map: empty) when absent
     */
    public Double limit() {
        return get("limit", Json::number);
    }

    /**
     * Remaining spending limit in USD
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
     * The ID of the organization that owns this API key, or null when an individual account owns it.
     *
     * @return JSON field {@code organization_id}, {@code null} (a list or map: empty) when absent
     */
    public String organizationId() {
        return get("organization_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code rate_limit}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public GetCurrentKeyResultDataRateLimit rateLimit() {
        return get("rate_limit", GetCurrentKeyResultDataRateLimit::of);
    }

    /**
     * Total OpenRouter credit usage (in USD) for the API key
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public Double usage() {
        return get("usage", Json::number);
    }

    /**
     * OpenRouter credit usage (in USD) for the current UTC day
     *
     * @return JSON field {@code usage_daily}, {@code null} (a list or map: empty) when absent
     */
    public Double usageDaily() {
        return get("usage_daily", Json::number);
    }

    /**
     * OpenRouter credit usage (in USD) for the current UTC month
     *
     * @return JSON field {@code usage_monthly}, {@code null} (a list or map: empty) when absent
     */
    public Double usageMonthly() {
        return get("usage_monthly", Json::number);
    }

    /**
     * OpenRouter credit usage (in USD) for the current UTC week (Monday-Sunday)
     *
     * @return JSON field {@code usage_weekly}, {@code null} (a list or map: empty) when absent
     */
    public Double usageWeekly() {
        return get("usage_weekly", Json::number);
    }

    /**
     * The ID of the workspace this API key spends in, or null when no active workspace resolved for it, for example because the key's workspace was deleted.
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

        /** Sets {@code allowed_data_regions}. Data regions permitted for this API key by the guardrail policies on the key and the account regional-routing entitlement. Empty when no region is permitted. Reflects region policy only: other key restrictions, such as management keys being blocked from inference, still apply. */
        public Builder allowedDataRegions(List<String> value) {
            Json.put(json, "allowed_data_regions", value);
            return this;
        }

        /** Sets {@code allowed_data_regions}. Data regions permitted for this API key by the guardrail policies on the key and the account regional-routing entitlement. Empty when no region is permitted. Reflects region policy only: other key restrictions, such as management keys being blocked from inference, still apply. */
        public Builder allowedDataRegions(String... values) {
            Json.put(json, "allowed_data_regions", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_data_regions}. Data regions permitted for this API key by the guardrail policies on the key and the account regional-routing entitlement. Empty when no region is permitted. Reflects region policy only: other key restrictions, such as management keys being blocked from inference, still apply. */
        public Builder addAllowedDataRegion(String value) {
            Json.add(json, "allowed_data_regions", value);
            return this;
        }

        /** Sets {@code budgets}. Every budget layer enforcement checks for requests made with this key, in the order it checks them: guardrail budgets, workspace budgets, then the key's own limit. Empty when nothing is budgeted. `effective_budget` is the budget that blocks requests first: the entry enforcement rejects on when one is already spent, otherwise the entry with the least `remaining_usd`; null when nothing is budgeted. `limit` and `limit_remaining` above describe only the key's own limit. */
        public Builder budgets(List<KeyBudget> value) {
            Json.put(json, "budgets", value);
            return this;
        }

        /** Sets {@code budgets}. Every budget layer enforcement checks for requests made with this key, in the order it checks them: guardrail budgets, workspace budgets, then the key's own limit. Empty when nothing is budgeted. `effective_budget` is the budget that blocks requests first: the entry enforcement rejects on when one is already spent, otherwise the entry with the least `remaining_usd`; null when nothing is budgeted. `limit` and `limit_remaining` above describe only the key's own limit. */
        public Builder budgets(KeyBudget... values) {
            Json.put(json, "budgets", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code budgets}. Every budget layer enforcement checks for requests made with this key, in the order it checks them: guardrail budgets, workspace budgets, then the key's own limit. Empty when nothing is budgeted. `effective_budget` is the budget that blocks requests first: the entry enforcement rejects on when one is already spent, otherwise the entry with the least `remaining_usd`; null when nothing is budgeted. `limit` and `limit_remaining` above describe only the key's own limit. */
        public Builder addBudget(KeyBudget value) {
            Json.add(json, "budgets", value);
            return this;
        }

        /** Adds one entry to {@code budgets}. Every budget layer enforcement checks for requests made with this key, in the order it checks them: guardrail budgets, workspace budgets, then the key's own limit. Empty when nothing is budgeted. `effective_budget` is the budget that blocks requests first: the entry enforcement rejects on when one is already spent, otherwise the entry with the least `remaining_usd`; null when nothing is budgeted. `limit` and `limit_remaining` above describe only the key's own limit. */
        public Builder addBudget(UnaryOperator<KeyBudget.Builder> spec) {
            Json.add(json, "budgets", spec.apply(KeyBudget.builder()).build());
            return this;
        }

        /** Sets {@code byok_usage}. Total external BYOK usage (in USD) for the API key */
        public Builder byokUsage(Double value) {
            Json.put(json, "byok_usage", value);
            return this;
        }

        /** Sets {@code byok_usage}. Total external BYOK usage (in USD) for the API key */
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

        /** Sets {@code byok_usage_monthly}. External BYOK usage (in USD) for current UTC month */
        public Builder byokUsageMonthly(Double value) {
            Json.put(json, "byok_usage_monthly", value);
            return this;
        }

        /** Sets {@code byok_usage_monthly}. External BYOK usage (in USD) for current UTC month */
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

        /** Sets {@code creator_user_id}. The user ID of the key creator. For organization-owned keys, this is the member who created the key. For individual users, this is the user's own ID. */
        public Builder creatorUserId(String value) {
            Json.put(json, "creator_user_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code creator_user_id}. */
        public Builder creatorUserIdNull() {
            json.put("creator_user_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code data_policy}.  */
        public Builder dataPolicy(KeyDataPolicy value) {
            Json.put(json, "data_policy", value);
            return this;
        }

        /** Sets {@code data_policy}.  */
        public Builder dataPolicy(UnaryOperator<KeyDataPolicy.Builder> spec) {
            Json.put(json, "data_policy", spec.apply(KeyDataPolicy.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code data_policy}. */
        public Builder dataPolicyNull() {
            json.put("data_policy", JSONObject.NULL);
            return this;
        }

        /** Sets {@code effective_budget}.  */
        public Builder effectiveBudget(KeyBudget value) {
            Json.put(json, "effective_budget", value);
            return this;
        }

        /** Sets {@code effective_budget}.  */
        public Builder effectiveBudget(UnaryOperator<KeyBudget.Builder> spec) {
            Json.put(json, "effective_budget", spec.apply(KeyBudget.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code effective_budget}. */
        public Builder effectiveBudgetNull() {
            json.put("effective_budget", JSONObject.NULL);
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

        /** Sets {@code free_model_daily_requests}.  */
        public Builder freeModelDailyRequests(FreeModelDailyRequests value) {
            Json.put(json, "free_model_daily_requests", value);
            return this;
        }

        /** Sets {@code free_model_daily_requests}.  */
        public Builder freeModelDailyRequests(UnaryOperator<FreeModelDailyRequests.Builder> spec) {
            Json.put(json, "free_model_daily_requests", spec.apply(FreeModelDailyRequests.builder()).build());
            return this;
        }

        /** Sets {@code include_byok_in_limit}. Whether to include external BYOK usage in the credit limit */
        public Builder includeByokInLimit(Boolean value) {
            Json.put(json, "include_byok_in_limit", value);
            return this;
        }

        /** Sets {@code include_byok_in_limit}. Whether to include external BYOK usage in the credit limit */
        public Builder includeByokInLimit(boolean value) {
            Json.put(json, "include_byok_in_limit", value);
            return this;
        }

        /** Sets {@code is_free_tier}. Whether this is a free tier API key */
        public Builder isFreeTier(Boolean value) {
            Json.put(json, "is_free_tier", value);
            return this;
        }

        /** Sets {@code is_free_tier}. Whether this is a free tier API key */
        public Builder isFreeTier(boolean value) {
            Json.put(json, "is_free_tier", value);
            return this;
        }

        /** Sets {@code is_management_key}. Whether this is a management key */
        public Builder isManagementKey(Boolean value) {
            Json.put(json, "is_management_key", value);
            return this;
        }

        /** Sets {@code is_management_key}. Whether this is a management key */
        public Builder isManagementKey(boolean value) {
            Json.put(json, "is_management_key", value);
            return this;
        }

        /** Sets {@code is_provisioning_key}. Whether this is a management key */
        @Deprecated
        public Builder isProvisioningKey(Boolean value) {
            Json.put(json, "is_provisioning_key", value);
            return this;
        }

        /** Sets {@code is_provisioning_key}. Whether this is a management key */
        @Deprecated
        public Builder isProvisioningKey(boolean value) {
            Json.put(json, "is_provisioning_key", value);
            return this;
        }

        /** Sets {@code label}. Human-readable label for the API key */
        public Builder label(String value) {
            Json.put(json, "label", value);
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

        /** Sets {@code limit_remaining}. Remaining spending limit in USD */
        public Builder limitRemaining(Double value) {
            Json.put(json, "limit_remaining", value);
            return this;
        }

        /** Sets {@code limit_remaining}. Remaining spending limit in USD */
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

        /** Sets {@code organization_id}. The ID of the organization that owns this API key, or null when an individual account owns it. */
        public Builder organizationId(String value) {
            Json.put(json, "organization_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code organization_id}. */
        public Builder organizationIdNull() {
            json.put("organization_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code rate_limit}.  */
        @Deprecated
        public Builder rateLimit(GetCurrentKeyResultDataRateLimit value) {
            Json.put(json, "rate_limit", value);
            return this;
        }

        /** Sets {@code rate_limit}.  */
        @Deprecated
        public Builder rateLimit(UnaryOperator<GetCurrentKeyResultDataRateLimit.Builder> spec) {
            Json.put(json, "rate_limit", spec.apply(GetCurrentKeyResultDataRateLimit.builder()).build());
            return this;
        }

        /** Sets {@code usage}. Total OpenRouter credit usage (in USD) for the API key */
        public Builder usage(Double value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}. Total OpenRouter credit usage (in USD) for the API key */
        public Builder usage(double value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage_daily}. OpenRouter credit usage (in USD) for the current UTC day */
        public Builder usageDaily(Double value) {
            Json.put(json, "usage_daily", value);
            return this;
        }

        /** Sets {@code usage_daily}. OpenRouter credit usage (in USD) for the current UTC day */
        public Builder usageDaily(double value) {
            Json.put(json, "usage_daily", value);
            return this;
        }

        /** Sets {@code usage_monthly}. OpenRouter credit usage (in USD) for the current UTC month */
        public Builder usageMonthly(Double value) {
            Json.put(json, "usage_monthly", value);
            return this;
        }

        /** Sets {@code usage_monthly}. OpenRouter credit usage (in USD) for the current UTC month */
        public Builder usageMonthly(double value) {
            Json.put(json, "usage_monthly", value);
            return this;
        }

        /** Sets {@code usage_weekly}. OpenRouter credit usage (in USD) for the current UTC week (Monday-Sunday) */
        public Builder usageWeekly(Double value) {
            Json.put(json, "usage_weekly", value);
            return this;
        }

        /** Sets {@code usage_weekly}. OpenRouter credit usage (in USD) for the current UTC week (Monday-Sunday) */
        public Builder usageWeekly(double value) {
            Json.put(json, "usage_weekly", value);
            return this;
        }

        /** Sets {@code workspace_id}. The ID of the workspace this API key spends in, or null when no active workspace resolved for it, for example because the key's workspace was deleted. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code workspace_id}. */
        public Builder workspaceIdNull() {
            json.put("workspace_id", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GetCurrentKeyResultData build() {

            Json.require(json, "allowed_data_regions");

            Json.require(json, "budgets");

            Json.require(json, "byok_usage");

            Json.require(json, "byok_usage_daily");

            Json.require(json, "byok_usage_monthly");

            Json.require(json, "byok_usage_weekly");

            Json.require(json, "creator_user_id");

            Json.require(json, "data_policy");

            Json.require(json, "effective_budget");

            Json.require(json, "free_model_daily_requests");

            Json.require(json, "include_byok_in_limit");

            Json.require(json, "is_free_tier");

            Json.require(json, "is_management_key");

            Json.require(json, "is_provisioning_key");

            Json.require(json, "label");

            Json.require(json, "limit");

            Json.require(json, "limit_remaining");

            Json.require(json, "limit_reset");

            Json.require(json, "organization_id");

            Json.require(json, "rate_limit");

            Json.require(json, "usage");

            Json.require(json, "usage_daily");

            Json.require(json, "usage_monthly");

            Json.require(json, "usage_weekly");

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}
