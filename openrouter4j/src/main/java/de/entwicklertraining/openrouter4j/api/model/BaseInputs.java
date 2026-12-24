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
public final class BaseInputs extends JsonValue {

    private BaseInputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BaseInputs of(Object raw) {
        return raw == null ? null : new BaseInputs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static BaseInputs of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), raw -> true, Json::string);
    }

    /** Creates this value from its {@code List<BaseInputsListItem>} form. */
    public static BaseInputs ofListBaseInputsListItem(List<BaseInputsListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<BaseInputsListItem>}, or {@code null} when it has another form */
    public List<BaseInputsListItem> asListBaseInputsListItem() {
        return Json.<List<BaseInputsListItem>>as(raw(), raw -> true, Json.list(BaseInputsListItem::of));
    }
}
