package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * User message content
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatUserMessageContent extends JsonValue {

    private ChatUserMessageContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatUserMessageContent of(Object raw) {
        return raw == null ? null : new ChatUserMessageContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static ChatUserMessageContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<ChatContentItems>} form. */
    public static ChatUserMessageContent ofListChatContentItems(List<ChatContentItems> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<ChatContentItems>}, or {@code null} when it has another form */
    public List<ChatContentItems> asListChatContentItems() {
        return Json.<List<ChatContentItems>>as(raw(), Json.isList(ChatContentItems::matches), Json.list(ChatContentItems::of));
    }
}
