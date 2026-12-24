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
public final class MessagesToolRemovalBlockTool extends JsonValue {

    private MessagesToolRemovalBlockTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesToolRemovalBlockTool of(Object raw) {
        return raw == null ? null : new MessagesToolRemovalBlockTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code MessagesToolRemovalBlockToolToolReference} form. */
    public static MessagesToolRemovalBlockTool of(MessagesToolRemovalBlockToolToolReference value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolRemovalBlockToolToolReference}, or {@code null} when it has another form */
    public MessagesToolRemovalBlockToolToolReference asMessagesToolRemovalBlockToolToolReference() {
        return Json.<MessagesToolRemovalBlockToolToolReference>as(raw(), MessagesToolRemovalBlockToolToolReference::matches, MessagesToolRemovalBlockToolToolReference::of);
    }

    /** Creates this value from its {@code MessagesToolRemovalBlockToolMcpToolReference} form. */
    public static MessagesToolRemovalBlockTool of(MessagesToolRemovalBlockToolMcpToolReference value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolRemovalBlockToolMcpToolReference}, or {@code null} when it has another form */
    public MessagesToolRemovalBlockToolMcpToolReference asMessagesToolRemovalBlockToolMcpToolReference() {
        return Json.<MessagesToolRemovalBlockToolMcpToolReference>as(raw(), MessagesToolRemovalBlockToolMcpToolReference::matches, MessagesToolRemovalBlockToolMcpToolReference::of);
    }

    /** Creates this value from its {@code MessagesToolRemovalBlockToolMcpToolsetReference} form. */
    public static MessagesToolRemovalBlockTool of(MessagesToolRemovalBlockToolMcpToolsetReference value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolRemovalBlockToolMcpToolsetReference}, or {@code null} when it has another form */
    public MessagesToolRemovalBlockToolMcpToolsetReference asMessagesToolRemovalBlockToolMcpToolsetReference() {
        return Json.<MessagesToolRemovalBlockToolMcpToolsetReference>as(raw(), MessagesToolRemovalBlockToolMcpToolsetReference::matches, MessagesToolRemovalBlockToolMcpToolsetReference::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
