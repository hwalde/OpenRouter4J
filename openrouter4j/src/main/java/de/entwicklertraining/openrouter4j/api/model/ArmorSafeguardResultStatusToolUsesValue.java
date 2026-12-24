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
public final class ArmorSafeguardResultStatusToolUsesValue extends JsonValue {

    private ArmorSafeguardResultStatusToolUsesValue(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ArmorSafeguardResultStatusToolUsesValue of(Object raw) {
        return raw == null ? null : new ArmorSafeguardResultStatusToolUsesValue(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ArmorSafeguardResultStatusToolUsesValueEvaluated} form. */
    public static ArmorSafeguardResultStatusToolUsesValue of(ArmorSafeguardResultStatusToolUsesValueEvaluated value) {
        return of((Object) value);
    }

    /** @return this value as {@code ArmorSafeguardResultStatusToolUsesValueEvaluated}, or {@code null} when it has another form */
    public ArmorSafeguardResultStatusToolUsesValueEvaluated asArmorSafeguardResultStatusToolUsesValueEvaluated() {
        return Json.<ArmorSafeguardResultStatusToolUsesValueEvaluated>as(raw(), ArmorSafeguardResultStatusToolUsesValueEvaluated::matches, ArmorSafeguardResultStatusToolUsesValueEvaluated::of);
    }

    /** Creates this value from its {@code ArmorSafeguardResultStatusToolUsesValueSkipped} form. */
    public static ArmorSafeguardResultStatusToolUsesValue of(ArmorSafeguardResultStatusToolUsesValueSkipped value) {
        return of((Object) value);
    }

    /** @return this value as {@code ArmorSafeguardResultStatusToolUsesValueSkipped}, or {@code null} when it has another form */
    public ArmorSafeguardResultStatusToolUsesValueSkipped asArmorSafeguardResultStatusToolUsesValueSkipped() {
        return Json.<ArmorSafeguardResultStatusToolUsesValueSkipped>as(raw(), ArmorSafeguardResultStatusToolUsesValueSkipped::matches, ArmorSafeguardResultStatusToolUsesValueSkipped::of);
    }

    /** Creates this value from its {@code ArmorSafeguardResultStatusToolUsesValueUnavailable} form. */
    public static ArmorSafeguardResultStatusToolUsesValue of(ArmorSafeguardResultStatusToolUsesValueUnavailable value) {
        return of((Object) value);
    }

    /** @return this value as {@code ArmorSafeguardResultStatusToolUsesValueUnavailable}, or {@code null} when it has another form */
    public ArmorSafeguardResultStatusToolUsesValueUnavailable asArmorSafeguardResultStatusToolUsesValueUnavailable() {
        return Json.<ArmorSafeguardResultStatusToolUsesValueUnavailable>as(raw(), ArmorSafeguardResultStatusToolUsesValueUnavailable::matches, ArmorSafeguardResultStatusToolUsesValueUnavailable::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
