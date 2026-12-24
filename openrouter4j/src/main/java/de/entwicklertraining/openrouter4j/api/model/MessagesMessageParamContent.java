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
        return Json.<String>as(raw(), raw -> true, Json::string);
    }

    /** Creates this value from its {@code List<MessagesMessageParamContentListItem>} form. */
    public static MessagesMessageParamContent ofListMessagesMessageParamContentListItem(List<MessagesMessageParamContentListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<MessagesMessageParamContentListItem>}, or {@code null} when it has another form */
    public List<MessagesMessageParamContentListItem> asListMessagesMessageParamContentListItem() {
        return Json.<List<MessagesMessageParamContentListItem>>as(raw(), raw -> true, Json.list(MessagesMessageParamContentListItem::of));
    }
}
