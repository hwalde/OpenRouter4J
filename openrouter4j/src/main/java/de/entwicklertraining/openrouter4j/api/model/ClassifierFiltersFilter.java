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
public final class ClassifierFiltersFilter extends JsonValue {

    private ClassifierFiltersFilter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ClassifierFiltersFilter of(Object raw) {
        return raw == null ? null : new ClassifierFiltersFilter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ClassifierScalarFilter} form. */
    public static ClassifierFiltersFilter of(ClassifierScalarFilter value) {
        return of((Object) value);
    }

    /** @return this value as {@code ClassifierScalarFilter}, or {@code null} when it has another form */
    public ClassifierScalarFilter asClassifierScalarFilter() {
        return Json.<ClassifierScalarFilter>as(raw(), ClassifierScalarFilter::matches, ClassifierScalarFilter::of);
    }

    /** Creates this value from its {@code ClassifierSetFilter} form. */
    public static ClassifierFiltersFilter of(ClassifierSetFilter value) {
        return of((Object) value);
    }

    /** @return this value as {@code ClassifierSetFilter}, or {@code null} when it has another form */
    public ClassifierSetFilter asClassifierSetFilter() {
        return Json.<ClassifierSetFilter>as(raw(), ClassifierSetFilter::matches, ClassifierSetFilter::of);
    }

    /** @return JSON field {@code field}, which every form has, or {@code null} when absent */
    public String field_() {
        return get("field", Json::string);
    }
}
