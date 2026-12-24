package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Input for a response request - can be a string or array of items
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class Inputs extends JsonValue {

    private Inputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Inputs of(Object raw) {
        return raw == null ? null : new Inputs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static Inputs of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<InputsObjectListItem>} form. */
    public static Inputs ofListInputsObjectListItem(List<InputsObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<InputsObjectListItem>}, or {@code null} when it has another form */
    public List<InputsObjectListItem> asListInputsObjectListItem() {
        return Json.<List<InputsObjectListItem>>as(raw(), Json.isList(InputsObjectListItem::matches), Json.list(InputsObjectListItem::of));
    }
}
