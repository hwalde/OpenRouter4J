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
public final class AccountGuardrailPolicyRequest extends JsonValue {

    private AccountGuardrailPolicyRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AccountGuardrailPolicyRequest of(Object raw) {
        return raw == null ? null : new AccountGuardrailPolicyRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code BudgetAccountGuardrailPolicyRequest} form. */
    public static AccountGuardrailPolicyRequest of(BudgetAccountGuardrailPolicyRequest value) {
        return of((Object) value);
    }

    /** @return this value as {@code BudgetAccountGuardrailPolicyRequest}, or {@code null} when it has another form */
    public BudgetAccountGuardrailPolicyRequest asBudgetAccountGuardrailPolicyRequest() {
        return Json.<BudgetAccountGuardrailPolicyRequest>as(raw(), BudgetAccountGuardrailPolicyRequest::matches, BudgetAccountGuardrailPolicyRequest::of);
    }

    /** Creates this value from its {@code ModerationAccountGuardrailPolicyRequest} form. */
    public static AccountGuardrailPolicyRequest of(ModerationAccountGuardrailPolicyRequest value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModerationAccountGuardrailPolicyRequest}, or {@code null} when it has another form */
    public ModerationAccountGuardrailPolicyRequest asModerationAccountGuardrailPolicyRequest() {
        return Json.<ModerationAccountGuardrailPolicyRequest>as(raw(), ModerationAccountGuardrailPolicyRequest::matches, ModerationAccountGuardrailPolicyRequest::of);
    }

    /** Creates this value from its {@code ModelAvailabilityAccountGuardrailPolicyRequest} form. */
    public static AccountGuardrailPolicyRequest of(ModelAvailabilityAccountGuardrailPolicyRequest value) {
        return of((Object) value);
    }

    /** @return this value as {@code ModelAvailabilityAccountGuardrailPolicyRequest}, or {@code null} when it has another form */
    public ModelAvailabilityAccountGuardrailPolicyRequest asModelAvailabilityAccountGuardrailPolicyRequest() {
        return Json.<ModelAvailabilityAccountGuardrailPolicyRequest>as(raw(), ModelAvailabilityAccountGuardrailPolicyRequest::matches, ModelAvailabilityAccountGuardrailPolicyRequest::of);
    }

    /** @return JSON field {@code is_default}, which every form has, or {@code null} when absent */
    public Boolean isDefault() {
        return get("is_default", Json::bool);
    }

    /** @return JSON field {@code keep_previous_default_workspaces}, which every form has, or {@code null} when absent */
    public Boolean keepPreviousDefaultWorkspaces() {
        return get("keep_previous_default_workspaces", Json::bool);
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

    /** @return JSON field {@code released_floor_workspace_ids}, which every form has, or {@code null} when absent */
    public List<String> releasedFloorWorkspaceIds() {
        return getList("released_floor_workspace_ids", Json.list(Json::string));
    }

    /** @return JSON field {@code workspace_ids}, which every form has, or {@code null} when absent */
    public List<String> workspaceIds() {
        return getList("workspace_ids", Json.list(Json::string));
    }
}
