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
public final class CustomToolCallOutputItemOutput extends JsonValue {

    private CustomToolCallOutputItemOutput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CustomToolCallOutputItemOutput of(Object raw) {
        return raw == null ? null : new CustomToolCallOutputItemOutput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static CustomToolCallOutputItemOutput of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<CustomToolCallOutputItemOutputObjectListItem>} form. */
    public static CustomToolCallOutputItemOutput ofListCustomToolCallOutputItemOutputObjectListItem(List<CustomToolCallOutputItemOutputObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<CustomToolCallOutputItemOutputObjectListItem>}, or {@code null} when it has another form */
    public List<CustomToolCallOutputItemOutputObjectListItem> asListCustomToolCallOutputItemOutputObjectListItem() {
        return Json.<List<CustomToolCallOutputItemOutputObjectListItem>>as(raw(), Json.isList(CustomToolCallOutputItemOutputObjectListItem::matches), Json.list(CustomToolCallOutputItemOutputObjectListItem::of));
    }
}
