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
public final class MessagesToolAdditionBlockTool extends JsonValue {

    private MessagesToolAdditionBlockTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesToolAdditionBlockTool of(Object raw) {
        return raw == null ? null : new MessagesToolAdditionBlockTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code MessagesToolAdditionBlockToolToolReference} form. */
    public static MessagesToolAdditionBlockTool of(MessagesToolAdditionBlockToolToolReference value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolAdditionBlockToolToolReference}, or {@code null} when it has another form */
    public MessagesToolAdditionBlockToolToolReference asMessagesToolAdditionBlockToolToolReference() {
        return Json.<MessagesToolAdditionBlockToolToolReference>as(raw(), MessagesToolAdditionBlockToolToolReference::matches, MessagesToolAdditionBlockToolToolReference::of);
    }

    /** Creates this value from its {@code MessagesToolAdditionBlockToolMcpToolReference} form. */
    public static MessagesToolAdditionBlockTool of(MessagesToolAdditionBlockToolMcpToolReference value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolAdditionBlockToolMcpToolReference}, or {@code null} when it has another form */
    public MessagesToolAdditionBlockToolMcpToolReference asMessagesToolAdditionBlockToolMcpToolReference() {
        return Json.<MessagesToolAdditionBlockToolMcpToolReference>as(raw(), MessagesToolAdditionBlockToolMcpToolReference::matches, MessagesToolAdditionBlockToolMcpToolReference::of);
    }

    /** Creates this value from its {@code MessagesToolAdditionBlockToolMcpToolsetReference} form. */
    public static MessagesToolAdditionBlockTool of(MessagesToolAdditionBlockToolMcpToolsetReference value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolAdditionBlockToolMcpToolsetReference}, or {@code null} when it has another form */
    public MessagesToolAdditionBlockToolMcpToolsetReference asMessagesToolAdditionBlockToolMcpToolsetReference() {
        return Json.<MessagesToolAdditionBlockToolMcpToolsetReference>as(raw(), MessagesToolAdditionBlockToolMcpToolsetReference::matches, MessagesToolAdditionBlockToolMcpToolsetReference::of);
    }

    /** Creates this value from its {@code MessagesToolAdditionBlockToolToolDefinition} form. */
    public static MessagesToolAdditionBlockTool of(MessagesToolAdditionBlockToolToolDefinition value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesToolAdditionBlockToolToolDefinition}, or {@code null} when it has another form */
    public MessagesToolAdditionBlockToolToolDefinition asMessagesToolAdditionBlockToolToolDefinition() {
        return Json.<MessagesToolAdditionBlockToolToolDefinition>as(raw(), MessagesToolAdditionBlockToolToolDefinition::matches, MessagesToolAdditionBlockToolToolDefinition::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
