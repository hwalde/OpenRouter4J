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
public final class OutputItemWebSearchCallAction extends JsonValue {

    private OutputItemWebSearchCallAction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemWebSearchCallAction of(Object raw) {
        return raw == null ? null : new OutputItemWebSearchCallAction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code OutputItemWebSearchCallActionSearch} form. */
    public static OutputItemWebSearchCallAction of(OutputItemWebSearchCallActionSearch value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemWebSearchCallActionSearch}, or {@code null} when it has another form */
    public OutputItemWebSearchCallActionSearch asOutputItemWebSearchCallActionSearch() {
        return Json.<OutputItemWebSearchCallActionSearch>as(raw(), OutputItemWebSearchCallActionSearch::matches, OutputItemWebSearchCallActionSearch::of);
    }

    /** Creates this value from its {@code OutputItemWebSearchCallActionOpenPage} form. */
    public static OutputItemWebSearchCallAction of(OutputItemWebSearchCallActionOpenPage value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemWebSearchCallActionOpenPage}, or {@code null} when it has another form */
    public OutputItemWebSearchCallActionOpenPage asOutputItemWebSearchCallActionOpenPage() {
        return Json.<OutputItemWebSearchCallActionOpenPage>as(raw(), OutputItemWebSearchCallActionOpenPage::matches, OutputItemWebSearchCallActionOpenPage::of);
    }

    /** Creates this value from its {@code OutputItemWebSearchCallActionFindInPage} form. */
    public static OutputItemWebSearchCallAction of(OutputItemWebSearchCallActionFindInPage value) {
        return of((Object) value);
    }

    /** @return this value as {@code OutputItemWebSearchCallActionFindInPage}, or {@code null} when it has another form */
    public OutputItemWebSearchCallActionFindInPage asOutputItemWebSearchCallActionFindInPage() {
        return Json.<OutputItemWebSearchCallActionFindInPage>as(raw(), OutputItemWebSearchCallActionFindInPage::matches, OutputItemWebSearchCallActionFindInPage::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
