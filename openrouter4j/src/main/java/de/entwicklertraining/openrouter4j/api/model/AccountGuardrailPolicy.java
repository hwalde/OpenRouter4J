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
public final class AccountGuardrailPolicy extends JsonValue {

    private AccountGuardrailPolicy(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AccountGuardrailPolicy of(Object raw) {
        return raw == null ? null : new AccountGuardrailPolicy(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code BudgetAccountGuardrailPolicy} form. */
    public static AccountGuardrailPolicy of(BudgetAccountGuardrailPolicy value) {
        return of((Object) value);
    }

    /** @return this value as {@code BudgetAccountGuardrailPolicy}, or {@code null} when it has another form */
    public BudgetAccountGuardrailPolicy asBudgetAccountGuardrailPolicy() {
        return Json.<BudgetAccountGuardrailPolicy>as(raw(), BudgetAccountGuardrailPolicy::matches, BudgetAccountGuardrailPolicy::of);
    }

    /** Creates this value from its {@code ModerationAccountGuardrailPolicy} form. */
    public static AccountGuardrailPolicy of(ModerationAccountGuardrailPolicy value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModerationAccountGuardrailPolicy}, or {@code null} when it has another form */
    public ModerationAccountGuardrailPolicy asModerationAccountGuardrailPolicy() {
        return Json.<ModerationAccountGuardrailPolicy>as(raw(), ModerationAccountGuardrailPolicy::matches, ModerationAccountGuardrailPolicy::of);
    }

    /** Creates this value from its {@code ModelAvailabilityAccountGuardrailPolicy} form. */
    public static AccountGuardrailPolicy of(ModelAvailabilityAccountGuardrailPolicy value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelAvailabilityAccountGuardrailPolicy}, or {@code null} when it has another form */
    public ModelAvailabilityAccountGuardrailPolicy asModelAvailabilityAccountGuardrailPolicy() {
        return Json.<ModelAvailabilityAccountGuardrailPolicy>as(raw(), ModelAvailabilityAccountGuardrailPolicy::matches, ModelAvailabilityAccountGuardrailPolicy::of);
    }

    /** @return JSON field {@code created_at}, which every form has, or {@code null} when absent */
    public String createdAt() {
        return get("created_at", Json::string);
    }

    /** @return JSON field {@code id}, which every form has, or {@code null} when absent */
    public String id() {
        return get("id", Json::string);
    }

    /** @return JSON field {@code is_default}, which every form has, or {@code null} when absent */
    public Boolean isDefault() {
        return get("is_default", Json::bool);
    }

    /** @return JSON field {@code is_synced}, which every form has, or {@code null} when absent */
    public Boolean isSynced() {
        return get("is_synced", Json::bool);
    }

    /** @return JSON field {@code is_workspace_default_synced}, which every form has, or {@code null} when absent */
    public Boolean isWorkspaceDefaultSynced() {
        return get("is_workspace_default_synced", Json::bool);
    }

    /** @return JSON field {@code name}, which every form has, or {@code null} when absent */
    public String name() {
        return get("name", Json::string);
    }

    /** @return JSON field {@code opted_out_workspace_ids}, which every form has, or {@code null} when absent */
    public List<String> optedOutWorkspaceIds() {
        return getList("opted_out_workspace_ids", Json.list(Json::string));
    }

    /** @return JSON field {@code policy_type}, which every form has, or {@code null} when absent */
    public String policyType() {
        return get("policy_type", Json::string);
    }

    /** @return JSON field {@code updated_at}, which every form has, or {@code null} when absent */
    public String updatedAt() {
        return get("updated_at", Json::string);
    }

    /** @return JSON field {@code workspace_count}, which every form has, or {@code null} when absent */
    public Long workspaceCount() {
        return get("workspace_count", Json::integer);
    }

    /** @return JSON field {@code workspace_ids}, which every form has, or {@code null} when absent */
    public List<String> workspaceIds() {
        return getList("workspace_ids", Json.list(Json::string));
    }
}
