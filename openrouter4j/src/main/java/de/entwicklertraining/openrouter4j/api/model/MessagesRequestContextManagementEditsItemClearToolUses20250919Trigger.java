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
public final class MessagesRequestContextManagementEditsItemClearToolUses20250919Trigger extends JsonValue {

    private MessagesRequestContextManagementEditsItemClearToolUses20250919Trigger(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestContextManagementEditsItemClearToolUses20250919Trigger of(Object raw) {
        return raw == null ? null : new MessagesRequestContextManagementEditsItemClearToolUses20250919Trigger(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicInputTokensTrigger} form. */
    public static MessagesRequestContextManagementEditsItemClearToolUses20250919Trigger of(AnthropicInputTokensTrigger value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicInputTokensTrigger}, or {@code null} when it has another form */
    public AnthropicInputTokensTrigger asAnthropicInputTokensTrigger() {
        return Json.<AnthropicInputTokensTrigger>as(raw(), AnthropicInputTokensTrigger::matches, AnthropicInputTokensTrigger::of);
    }

    /** Creates this value from its {@code AnthropicToolUsesTrigger} form. */
    public static MessagesRequestContextManagementEditsItemClearToolUses20250919Trigger of(AnthropicToolUsesTrigger value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolUsesTrigger}, or {@code null} when it has another form */
    public AnthropicToolUsesTrigger asAnthropicToolUsesTrigger() {
        return Json.<AnthropicToolUsesTrigger>as(raw(), AnthropicToolUsesTrigger::matches, AnthropicToolUsesTrigger::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }

    /** @return JSON field {@code value}, which every form has, or {@code null} when absent */
    public Long value() {
        return get("value", Json::integer);
    }
}
