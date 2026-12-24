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
public final class MessagesMessageParamContentListItemToolResultContent extends JsonValue {

    private MessagesMessageParamContentListItemToolResultContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentListItemToolResultContent of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentListItemToolResultContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static MessagesMessageParamContentListItemToolResultContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), raw -> true, Json::string);
    }

    /** Creates this value from its {@code List<MessagesMessageParamContentListItemToolResultContentListItem>} form. */
    public static MessagesMessageParamContentListItemToolResultContent ofListMessagesMessageParamContentListItemToolResultContentListItem(List<MessagesMessageParamContentListItemToolResultContentListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<MessagesMessageParamContentListItemToolResultContentListItem>}, or {@code null} when it has another form */
    public List<MessagesMessageParamContentListItemToolResultContentListItem> asListMessagesMessageParamContentListItemToolResultContentListItem() {
        return Json.<List<MessagesMessageParamContentListItemToolResultContentListItem>>as(raw(), raw -> true, Json.list(MessagesMessageParamContentListItemToolResultContentListItem::of));
    }
}
