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
public final class FileSearchServerToolFilters extends JsonValue {

    private FileSearchServerToolFilters(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FileSearchServerToolFilters of(Object raw) {
        return raw == null ? null : new FileSearchServerToolFilters(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code FileSearchServerToolFiltersWithKey} form. */
    public static FileSearchServerToolFilters of(FileSearchServerToolFiltersWithKey value) {
        return of((Object) value);
    }

    /** @return this value as {@code FileSearchServerToolFiltersWithKey}, or {@code null} when it has another form */
    public FileSearchServerToolFiltersWithKey asFileSearchServerToolFiltersWithKey() {
        return Json.<FileSearchServerToolFiltersWithKey>as(raw(), FileSearchServerToolFiltersWithKey::matches, FileSearchServerToolFiltersWithKey::of);
    }

    /** Creates this value from its {@code CompoundFilter} form. */
    public static FileSearchServerToolFilters of(CompoundFilter value) {
        return of((Object) value);
    }

    /** @return this value as {@code CompoundFilter}, or {@code null} when it has another form */
    public CompoundFilter asCompoundFilter() {
        return Json.<CompoundFilter>as(raw(), CompoundFilter::matches, CompoundFilter::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
