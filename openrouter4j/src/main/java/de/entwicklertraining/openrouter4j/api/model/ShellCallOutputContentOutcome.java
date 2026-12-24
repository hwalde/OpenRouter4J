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
public final class ShellCallOutputContentOutcome extends JsonValue {

    private ShellCallOutputContentOutcome(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ShellCallOutputContentOutcome of(Object raw) {
        return raw == null ? null : new ShellCallOutputContentOutcome(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ShellCallOutputContentOutcomeExit} form. */
    public static ShellCallOutputContentOutcome of(ShellCallOutputContentOutcomeExit value) {
        return of((Object) value);
    }

    /** @return this value as {@code ShellCallOutputContentOutcomeExit}, or {@code null} when it has another form */
    public ShellCallOutputContentOutcomeExit asShellCallOutputContentOutcomeExit() {
        return Json.<ShellCallOutputContentOutcomeExit>as(raw(), ShellCallOutputContentOutcomeExit::matches, ShellCallOutputContentOutcomeExit::of);
    }

    /** Creates this value from its {@code ShellCallOutputContentOutcomeTimeout} form. */
    public static ShellCallOutputContentOutcome of(ShellCallOutputContentOutcomeTimeout value) {
        return of((Object) value);
    }

    /** @return this value as {@code ShellCallOutputContentOutcomeTimeout}, or {@code null} when it has another form */
    public ShellCallOutputContentOutcomeTimeout asShellCallOutputContentOutcomeTimeout() {
        return Json.<ShellCallOutputContentOutcomeTimeout>as(raw(), ShellCallOutputContentOutcomeTimeout::matches, ShellCallOutputContentOutcomeTimeout::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
