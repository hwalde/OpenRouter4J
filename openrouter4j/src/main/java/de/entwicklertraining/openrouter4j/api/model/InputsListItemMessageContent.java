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
public final class InputsListItemMessageContent extends JsonValue {

    private InputsListItemMessageContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputsListItemMessageContent of(Object raw) {
        return raw == null ? null : new InputsListItemMessageContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code List<InputsListItemMessageContentListItem>} form. */
    public static InputsListItemMessageContent ofListInputsListItemMessageContentListItem(List<InputsListItemMessageContentListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<InputsListItemMessageContentListItem>}, or {@code null} when it has another form */
    public List<InputsListItemMessageContentListItem> asListInputsListItemMessageContentListItem() {
        return Json.<List<InputsListItemMessageContentListItem>>as(raw(), raw -> true, Json.list(InputsListItemMessageContentListItem::of));
    }

    /** Creates this value from its {@code String} form. */
    public static InputsListItemMessageContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), raw -> true, Json::string);
    }
}
