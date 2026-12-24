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
public final class InputsObjectListItemMessageContent extends JsonValue {

    private InputsObjectListItemMessageContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputsObjectListItemMessageContent of(Object raw) {
        return raw == null ? null : new InputsObjectListItemMessageContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code List<InputsObjectListItemMessageContentObjectListItem>} form. */
    public static InputsObjectListItemMessageContent ofListInputsObjectListItemMessageContentObjectListItem(List<InputsObjectListItemMessageContentObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<InputsObjectListItemMessageContentObjectListItem>}, or {@code null} when it has another form */
    public List<InputsObjectListItemMessageContentObjectListItem> asListInputsObjectListItemMessageContentObjectListItem() {
        return Json.<List<InputsObjectListItemMessageContentObjectListItem>>as(raw(), Json.isList(InputsObjectListItemMessageContentObjectListItem::matches), Json.list(InputsObjectListItemMessageContentObjectListItem::of));
    }

    /** Creates this value from its {@code String} form. */
    public static InputsObjectListItemMessageContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }
}
