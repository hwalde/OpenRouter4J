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
public final class GuardrailBudgetPolicyConfig extends JsonValue {

    private GuardrailBudgetPolicyConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailBudgetPolicyConfig of(Object raw) {
        return raw == null ? null : new GuardrailBudgetPolicyConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Whether BYOK (bring-your-own-key) inference spend counts toward this guardrail's limit_usd, in addition to OpenRouter credit spend. Defaults to false.
     *
     * @return JSON field {@code include_byok_in_budgets}, {@code null} (a list or map: empty) when absent
     */
    public Boolean includeByokInBudgets() {
        return get("include_byok_in_budgets", Json::bool);
    }

    /**
     * Spending limit in USD
     *
     * @return JSON field {@code limit_usd}, {@code null} (a list or map: empty) when absent
     */
    public Double limitUsd() {
        return get("limit_usd", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code reset_interval}, {@code null} (a list or map: empty) when absent
     */
    public GuardrailInterval resetInterval() {
        return get("reset_interval", GuardrailInterval::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code include_byok_in_budgets}. Whether BYOK (bring-your-own-key) inference spend counts toward this guardrail's limit_usd, in addition to OpenRouter credit spend. Defaults to false. */
        public Builder includeByokInBudgets(Boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets {@code include_byok_in_budgets}. Whether BYOK (bring-your-own-key) inference spend counts toward this guardrail's limit_usd, in addition to OpenRouter credit spend. Defaults to false. */
        public Builder includeByokInBudgets(boolean value) {
            Json.put(json, "include_byok_in_budgets", value);
            return this;
        }

        /** Sets {@code limit_usd}. Spending limit in USD */
        public Builder limitUsd(Double value) {
            Json.put(json, "limit_usd", value);
            return this;
        }

        /** Sets {@code limit_usd}. Spending limit in USD */
        public Builder limitUsd(double value) {
            Json.put(json, "limit_usd", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code limit_usd}. */
        public Builder limitUsdNull() {
            json.put("limit_usd", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reset_interval}.  */
        public Builder resetInterval(GuardrailInterval value) {
            Json.put(json, "reset_interval", value);
            return this;
        }

        /** Sets {@code reset_interval}.  */
        public Builder resetInterval(String value) {
            Json.put(json, "reset_interval", GuardrailInterval.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reset_interval}. */
        public Builder resetIntervalNull() {
            json.put("reset_interval", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GuardrailBudgetPolicyConfig build() {

            return of(Json.copy(json));
        }
    }
}
