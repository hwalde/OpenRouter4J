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
public final class Filter extends JsonValue {

    private Filter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Filter of(Object raw) {
        return raw == null ? null : new Filter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ScalarFilter} form. */
    public static Filter of(ScalarFilter value) {
        return of((Object) value);
    }

    /** @return this value as {@code ScalarFilter}, or {@code null} when it has another form */
    public ScalarFilter asScalarFilter() {
        return Json.<ScalarFilter>as(raw(), ScalarFilter::matches, ScalarFilter::of);
    }

    /** Creates this value from its {@code SetFilter} form. */
    public static Filter of(SetFilter value) {
        return of((Object) value);
    }

    /** @return this value as {@code SetFilter}, or {@code null} when it has another form */
    public SetFilter asSetFilter() {
        return Json.<SetFilter>as(raw(), SetFilter::matches, SetFilter::of);
    }

    /** @return JSON field {@code field}, which every form has, or {@code null} when absent */
    public String field_() {
        return get("field", Json::string);
    }
}
