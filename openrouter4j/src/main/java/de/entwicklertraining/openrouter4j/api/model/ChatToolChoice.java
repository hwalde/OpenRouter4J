package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Tool choice configuration
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatToolChoice extends JsonValue {

    private ChatToolChoice(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatToolChoice of(Object raw) {
        return raw == null ? null : new ChatToolChoice(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static ChatToolChoice of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code ChatNamedToolChoice} form. */
    public static ChatToolChoice of(ChatNamedToolChoice value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatNamedToolChoice}, or {@code null} when it has another form */
    public ChatNamedToolChoice asChatNamedToolChoice() {
        return Json.<ChatNamedToolChoice>as(raw(), ChatNamedToolChoice::matches, ChatNamedToolChoice::of);
    }

    /** Creates this value from its {@code ChatServerToolChoice} form. */
    public static ChatToolChoice of(ChatServerToolChoice value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatServerToolChoice}, or {@code null} when it has another form */
    public ChatServerToolChoice asChatServerToolChoice() {
        return Json.<ChatServerToolChoice>as(raw(), ChatServerToolChoice::matches, ChatServerToolChoice::of);
    }
}
