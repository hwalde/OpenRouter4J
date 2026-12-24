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
public final class FileSearchServerToolFiltersWithKeyValue extends JsonValue {

    private FileSearchServerToolFiltersWithKeyValue(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FileSearchServerToolFiltersWithKeyValue of(Object raw) {
        return raw == null ? null : new FileSearchServerToolFiltersWithKeyValue(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static FileSearchServerToolFiltersWithKeyValue of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), raw -> true, Json::string);
    }

    /** Creates this value from its {@code Double} form. */
    public static FileSearchServerToolFiltersWithKeyValue of(Double value) {
        return of((Object) value);
    }

    /** @return this value as {@code Double}, or {@code null} when it has another form */
    public Double asDouble() {
        return Json.<Double>as(raw(), raw -> true, Json::number);
    }

    /** Creates this value from its {@code Boolean} form. */
    public static FileSearchServerToolFiltersWithKeyValue of(Boolean value) {
        return of((Object) value);
    }

    /** @return this value as {@code Boolean}, or {@code null} when it has another form */
    public Boolean asBoolean() {
        return Json.<Boolean>as(raw(), raw -> true, Json::bool);
    }

    /** Creates this value from its {@code List<FileSearchServerToolFiltersWithKeyValueObjectListItem>} form. */
    public static FileSearchServerToolFiltersWithKeyValue ofListFileSearchServerToolFiltersWithKeyValueObjectListItem(List<FileSearchServerToolFiltersWithKeyValueObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<FileSearchServerToolFiltersWithKeyValueObjectListItem>}, or {@code null} when it has another form */
    public List<FileSearchServerToolFiltersWithKeyValueObjectListItem> asListFileSearchServerToolFiltersWithKeyValueObjectListItem() {
        return Json.<List<FileSearchServerToolFiltersWithKeyValueObjectListItem>>as(raw(), raw -> true, Json.list(FileSearchServerToolFiltersWithKeyValueObjectListItem::of));
    }
}
