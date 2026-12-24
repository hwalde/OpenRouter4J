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
public final class UpsertWorkspaceBudgetRequest extends JsonValue {

    private UpsertWorkspaceBudgetRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpsertWorkspaceBudgetRequest of(Object raw) {
        return raw == null ? null : new UpsertWorkspaceBudgetRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "limit_usd") && raw != null;
    }

    /**
     * Whether to include BYOK (bring-your-own-key) spend when enforcing the workspace's budgets. This is a workspace-wide setting: it applies to every budget interval (daily, weekly, monthly, and lifetime), not just the interval being upserted in this request. Omit to leave the current setting unchanged.
     *
     * @return JSON field {@code include_byok_in_budgets}, {@code null} (a list or map: empty) when absent
     */
    public Boolean includeByokInBudgets() {
        return get("include_byok_in_budgets", Json::bool);
    }

    /**
     * Spending limit in USD. Must be at least 0.000001 and less than 100000000.
     *
     * @return JSON field {@code limit_usd}, {@code null} (a list or map: empty) when absent
     */
    public Double limitUsd() {
        return get("limit_usd", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code include_byok_in_budgets}. Whether to include BYOK (bring-your-own-key) spend when enforcing the workspace's budgets. This is a workspace-wide setting: it applies to every budget interval (daily, weekly, monthly, and lifetime), not just the interval being upserted in this request. Omit to leave the current setting unchanged. */
        public Builder includeByokInBudgets(Boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets {@code include_byok_in_budgets}. Whether to include BYOK (bring-your-own-key) spend when enforcing the workspace's budgets. This is a workspace-wide setting: it applies to every budget interval (daily, weekly, monthly, and lifetime), not just the interval being upserted in this request. Omit to leave the current setting unchanged. */
        public Builder includeByokInBudgets(boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets {@code limit_usd}. Spending limit in USD. Must be at least 0.000001 and less than 100000000. */
        public Builder limitUsd(Double value) {
            Json.put(json, "limit_usd", value);
            return this;
        }

        /** Sets {@code limit_usd}. Spending limit in USD. Must be at least 0.000001 and less than 100000000. */
        public Builder limitUsd(double value) {
            Json.put(json, "limit_usd", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpsertWorkspaceBudgetRequest build() {

            Json.require(json, "limit_usd");

            return of(Json.copy(json));
        }
    }
}
