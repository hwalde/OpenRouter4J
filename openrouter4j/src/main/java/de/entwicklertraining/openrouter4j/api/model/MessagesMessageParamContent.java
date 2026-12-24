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
public final class MessagesMessageParamContent extends JsonValue {

    private MessagesMessageParamContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContent of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static MessagesMessageParamContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<MessagesMessageParamContentObjectListItem>} form. */
    public static MessagesMessageParamContent ofListMessagesMessageParamContentObjectListItem(List<MessagesMessageParamContentObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<MessagesMessageParamContentObjectListItem>}, or {@code null} when it has another form */
    public List<MessagesMessageParamContentObjectListItem> asListMessagesMessageParamContentObjectListItem() {
        return Json.<List<MessagesMessageParamContentObjectListItem>>as(raw(), Json.isList(MessagesMessageParamContentObjectListItem::matches), Json.list(MessagesMessageParamContentObjectListItem::of));
    }
}
