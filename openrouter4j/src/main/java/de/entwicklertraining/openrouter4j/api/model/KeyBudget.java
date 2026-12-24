package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * One budget layer that applies to requests made with this key, with the spend enforcement compares against it.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class KeyBudget extends JsonValue {

    private KeyBudget(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static KeyBudget of(Object raw) {
        return raw == null ? null : new KeyBudget(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "budget_id") && Json.has(raw, "guardrail_id") && Json.has(raw, "include_byok") && Json.has(raw, "limit_usd") && Json.has(raw, "remaining_usd") && Json.has(raw, "reset_interval") && Json.has(raw, "resets_at") && Json.has(raw, "scope") && Json.has(raw, "spend_usd") && raw != null;
    }

    /**
     * ID of the workspace budget for the `workspace` scope; null for other scopes.
     *
     * @return JSON field {@code budget_id}, {@code null} (a list or map: empty) when absent
     */
    public String budgetId() {
        return get("budget_id", Json::string);
    }

    /**
     * ID of the guardrail policy whose budget applies at this layer. A budget still managed through v1 guardrails reports its synced policy ID, not its guardrail ID. Null for the `workspace` and `key_limit` scopes. Look up a policy ID with a management key that has guardrail read access (for a Custom key, select the `guardrails:read` grant): `GET /api/v1/guardrails/policies/budget/{id}` (an organization-wide key must add `?workspace_id=`, for example the `workspace_id` this endpoint returns), or find an account-level policy in `GET /api/v1/guardrails/policies/account` (organization-wide key only). A workspace-scoped key can read only policies its workspace owns, so it gets 404 for an account-level policy, such as an inherited account default or a policy synced from a v1 guardrail assigned only to members or API keys; look those up with an organization-wide key and `?workspace_id=`. Policies synced from v1 guardrails assigned only to members or API keys can be missing from the account-level list.
     *
     * @return JSON field {@code guardrail_id}, {@code null} (a list or map: empty) when absent
     */
    public String guardrailId() {
        return get("guardrail_id", Json::string);
    }

    /**
     * Whether external BYOK inference spend counts toward this budget.
     *
     * @return JSON field {@code include_byok}, {@code null} (a list or map: empty) when absent
     */
    public Boolean includeByok() {
        return get("include_byok", Json::bool);
    }

    /**
     * Budget limit in USD for the current window.
     *
     * @return JSON field {@code limit_usd}, {@code null} (a list or map: empty) when absent
     */
    public Double limitUsd() {
        return get("limit_usd", Json::number);
    }

    /**
     * `limit_usd - spend_usd`. Zero or negative means this layer rejects requests with a 403 until it resets.
     *
     * @return JSON field {@code remaining_usd}, {@code null} (a list or map: empty) when absent
     */
    public Double remainingUsd() {
        return get("remaining_usd", Json::number);
    }

    /**
     * UTC window the spend is counted over (weeks start Monday); null for a lifetime budget that never resets.
     *
     * @return JSON field {@code reset_interval}, {@code null} (a list or map: empty) when absent
     */
    public String resetInterval() {
        return get("reset_interval", Json::string);
    }

    /**
     * ISO 8601 UTC instant at which the window rolls over and spend returns to zero; null for a lifetime budget.
     *
     * @return JSON field {@code resets_at}, {@code null} (a list or map: empty) when absent
     */
    public String resetsAt() {
        return get("resets_at", Json::string);
    }

    /**
     * Which budget layer this is, in the order enforcement checks them: the workspace default guardrail against the member aggregate (`workspace_default_member`) and against this key (`workspace_default_key`), the member guardrail (`member`), the API key guardrail (`api_key`), a workspace budget (`workspace`), or the key's own limit (`key_limit`).
     *
     * @return JSON field {@code scope}, {@code null} (a list or map: empty) when absent
     */
    public String scope() {
        return get("scope", Json::string);
    }

    /**
     * Spend in USD that enforcement counts against this limit in the current window: the member aggregate for member-scoped layers, otherwise this key or workspace.
     *
     * @return JSON field {@code spend_usd}, {@code null} (a list or map: empty) when absent
     */
    public Double spendUsd() {
        return get("spend_usd", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code budget_id}. ID of the workspace budget for the `workspace` scope; null for other scopes. */
        public Builder budgetId(String value) {
            Json.put(json, "budget_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code budget_id}. */
        public Builder budgetIdNull() {
            json.put("budget_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code guardrail_id}. ID of the guardrail policy whose budget applies at this layer. A budget still managed through v1 guardrails reports its synced policy ID, not its guardrail ID. Null for the `workspace` and `key_limit` scopes. Look up a policy ID with a management key that has guardrail read access (for a Custom key, select the `guardrails:read` grant): `GET /api/v1/guardrails/policies/budget/{id}` (an organization-wide key must add `?workspace_id=`, for example the `workspace_id` this endpoint returns), or find an account-level policy in `GET /api/v1/guardrails/policies/account` (organization-wide key only). A workspace-scoped key can read only policies its workspace owns, so it gets 404 for an account-level policy, such as an inherited account default or a policy synced from a v1 guardrail assigned only to members or API keys; look those up with an organization-wide key and `?workspace_id=`. Policies synced from v1 guardrails assigned only to members or API keys can be missing from the account-level list. */
        public Builder guardrailId(String value) {
            Json.put(json, "guardrail_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code guardrail_id}. */
        public Builder guardrailIdNull() {
            json.put("guardrail_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code include_byok}. Whether external BYOK inference spend counts toward this budget. */
        public Builder includeByok(Boolean value) {
            Json.put(json, "include_byok", value);
            return this;
        }

        /** Sets {@code include_byok}. Whether external BYOK inference spend counts toward this budget. */
        public Builder includeByok(boolean value) {
            Json.put(json, "include_byok", value);
            return this;
        }

        /** Sets {@code limit_usd}. Budget limit in USD for the current window. */
        public Builder limitUsd(Double value) {
            Json.put(json, "limit_usd", value);
            return this;
        }

        /** Sets {@code limit_usd}. Budget limit in USD for the current window. */
        public Builder limitUsd(double value) {
            Json.put(json, "limit_usd", value);
            return this;
        }

        /** Sets {@code remaining_usd}. `limit_usd - spend_usd`. Zero or negative means this layer rejects requests with a 403 until it resets. */
        public Builder remainingUsd(Double value) {
            Json.put(json, "remaining_usd", value);
            return this;
        }

        /** Sets {@code remaining_usd}. `limit_usd - spend_usd`. Zero or negative means this layer rejects requests with a 403 until it resets. */
        public Builder remainingUsd(double value) {
            Json.put(json, "remaining_usd", value);
            return this;
        }

        /** Sets {@code reset_interval}. UTC window the spend is counted over (weeks start Monday); null for a lifetime budget that never resets. */
        public Builder resetInterval(String value) {
            Json.put(json, "reset_interval", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reset_interval}. */
        public Builder resetIntervalNull() {
            json.put("reset_interval", JSONObject.NULL);
            return this;
        }

        /** Sets {@code resets_at}. ISO 8601 UTC instant at which the window rolls over and spend returns to zero; null for a lifetime budget. */
        public Builder resetsAt(String value) {
            Json.put(json, "resets_at", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code resets_at}. */
        public Builder resetsAtNull() {
            json.put("resets_at", JSONObject.NULL);
            return this;
        }

        /** Sets {@code scope}. Which budget layer this is, in the order enforcement checks them: the workspace default guardrail against the member aggregate (`workspace_default_member`) and against this key (`workspace_default_key`), the member guardrail (`member`), the API key guardrail (`api_key`), a workspace budget (`workspace`), or the key's own limit (`key_limit`). */
        public Builder scope(String value) {
            Json.put(json, "scope", value);
            return this;
        }

        /** Sets {@code spend_usd}. Spend in USD that enforcement counts against this limit in the current window: the member aggregate for member-scoped layers, otherwise this key or workspace. */
        public Builder spendUsd(Double value) {
            Json.put(json, "spend_usd", value);
            return this;
        }

        /** Sets {@code spend_usd}. Spend in USD that enforcement counts against this limit in the current window: the member aggregate for member-scoped layers, otherwise this key or workspace. */
        public Builder spendUsd(double value) {
            Json.put(json, "spend_usd", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public KeyBudget build() {

            Json.require(json, "budget_id");

            Json.require(json, "guardrail_id");

            Json.require(json, "include_byok");

            Json.require(json, "limit_usd");

            Json.require(json, "remaining_usd");

            Json.require(json, "reset_interval");

            Json.require(json, "resets_at");

            Json.require(json, "scope");

            Json.require(json, "spend_usd");

            return of(Json.copy(json));
        }
    }
}
