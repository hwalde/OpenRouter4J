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
}
