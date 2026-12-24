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
public final class FunctionCallOutputItemOutput extends JsonValue {

    private FunctionCallOutputItemOutput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FunctionCallOutputItemOutput of(Object raw) {
        return raw == null ? null : new FunctionCallOutputItemOutput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static FunctionCallOutputItemOutput of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<FunctionCallOutputItemOutputObjectListItem>} form. */
    public static FunctionCallOutputItemOutput ofListFunctionCallOutputItemOutputObjectListItem(List<FunctionCallOutputItemOutputObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<FunctionCallOutputItemOutputObjectListItem>}, or {@code null} when it has another form */
    public List<FunctionCallOutputItemOutputObjectListItem> asListFunctionCallOutputItemOutputObjectListItem() {
        return Json.<List<FunctionCallOutputItemOutputObjectListItem>>as(raw(), Json.isList(FunctionCallOutputItemOutputObjectListItem::matches), Json.list(FunctionCallOutputItemOutputObjectListItem::of));
    }
}
