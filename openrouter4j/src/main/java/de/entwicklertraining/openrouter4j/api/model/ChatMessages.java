package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Chat completion message with role-based discrimination
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatMessages extends JsonValue {

    private ChatMessages(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatMessages of(Object raw) {
        return raw == null ? null : new ChatMessages(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code ChatSystemMessage} form. */
    public static ChatMessages of(ChatSystemMessage value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatSystemMessage}, or {@code null} when it has another form */
    public ChatSystemMessage asChatSystemMessage() {
        return Json.<ChatSystemMessage>as(raw(), ChatSystemMessage::matches, ChatSystemMessage::of);
    }

    /** Creates this value from its {@code ChatUserMessage} form. */
    public static ChatMessages of(ChatUserMessage value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatUserMessage}, or {@code null} when it has another form */
    public ChatUserMessage asChatUserMessage() {
        return Json.<ChatUserMessage>as(raw(), ChatUserMessage::matches, ChatUserMessage::of);
    }

    /** Creates this value from its {@code ChatDeveloperMessage} form. */
    public static ChatMessages of(ChatDeveloperMessage value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatDeveloperMessage}, or {@code null} when it has another form */
    public ChatDeveloperMessage asChatDeveloperMessage() {
        return Json.<ChatDeveloperMessage>as(raw(), ChatDeveloperMessage::matches, ChatDeveloperMessage::of);
    }

    /** Creates this value from its {@code ChatAssistantMessage} form. */
    public static ChatMessages of(ChatAssistantMessage value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatAssistantMessage}, or {@code null} when it has another form */
    public ChatAssistantMessage asChatAssistantMessage() {
        return Json.<ChatAssistantMessage>as(raw(), ChatAssistantMessage::matches, ChatAssistantMessage::of);
    }

    /** Creates this value from its {@code ChatToolMessage} form. */
    public static ChatMessages of(ChatToolMessage value) {
        return of((Object) value);
    }

    /** @return this value as {@code ChatToolMessage}, or {@code null} when it has another form */
    public ChatToolMessage asChatToolMessage() {
        return Json.<ChatToolMessage>as(raw(), ChatToolMessage::matches, ChatToolMessage::of);
    }

    /** @return JSON field {@code role}, which every form has, or {@code null} when absent */
    public String role() {
        return get("role", Json::string);
    }
}
