package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Developer message content
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatDeveloperMessageContent extends JsonValue {

    private ChatDeveloperMessageContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatDeveloperMessageContent of(Object raw) {
        return raw == null ? null : new ChatDeveloperMessageContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static ChatDeveloperMessageContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<ChatContentText>} form. */
    public static ChatDeveloperMessageContent ofListChatContentText(List<ChatContentText> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<ChatContentText>}, or {@code null} when it has another form */
    public List<ChatContentText> asListChatContentText() {
        return Json.<List<ChatContentText>>as(raw(), Json.isList(ChatContentText::matches), Json.list(ChatContentText::of));
    }
}
