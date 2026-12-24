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
}
