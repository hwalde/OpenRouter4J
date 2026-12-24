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
public final class MessagesMessageParamContentObjectListItemToolResultContent extends JsonValue {

    private MessagesMessageParamContentObjectListItemToolResultContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentObjectListItemToolResultContent of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentObjectListItemToolResultContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static MessagesMessageParamContentObjectListItemToolResultContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<MessagesMessageParamContentObjectListItemToolResultContentObjectListItem>} form. */
    public static MessagesMessageParamContentObjectListItemToolResultContent ofListMessagesMessageParamContentObjectListItemToolResultContentObjectListItem(List<MessagesMessageParamContentObjectListItemToolResultContentObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<MessagesMessageParamContentObjectListItemToolResultContentObjectListItem>}, or {@code null} when it has another form */
    public List<MessagesMessageParamContentObjectListItemToolResultContentObjectListItem> asListMessagesMessageParamContentObjectListItemToolResultContentObjectListItem() {
        return Json.<List<MessagesMessageParamContentObjectListItemToolResultContentObjectListItem>>as(raw(), Json.isList(MessagesMessageParamContentObjectListItemToolResultContentObjectListItem::matches), Json.list(MessagesMessageParamContentObjectListItemToolResultContentObjectListItem::of));
    }
}
