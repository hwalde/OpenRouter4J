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
public final class MessagesRequestContextManagementEditsItemClearThinking20251015Keep extends JsonValue {

    private MessagesRequestContextManagementEditsItemClearThinking20251015Keep(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestContextManagementEditsItemClearThinking20251015Keep of(Object raw) {
        return raw == null ? null : new MessagesRequestContextManagementEditsItemClearThinking20251015Keep(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicThinkingTurns} form. */
    public static MessagesRequestContextManagementEditsItemClearThinking20251015Keep of(AnthropicThinkingTurns value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicThinkingTurns}, or {@code null} when it has another form */
    public AnthropicThinkingTurns asAnthropicThinkingTurns() {
        return Json.<AnthropicThinkingTurns>as(raw(), AnthropicThinkingTurns::matches, AnthropicThinkingTurns::of);
    }

    /** Creates this value from its {@code MessagesRequestContextManagementEditsItemClearThinking20251015KeepAll} form. */
    public static MessagesRequestContextManagementEditsItemClearThinking20251015Keep of(MessagesRequestContextManagementEditsItemClearThinking20251015KeepAll value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestContextManagementEditsItemClearThinking20251015KeepAll}, or {@code null} when it has another form */
    public MessagesRequestContextManagementEditsItemClearThinking20251015KeepAll asMessagesRequestContextManagementEditsItemClearThinking20251015KeepAll() {
        return Json.<MessagesRequestContextManagementEditsItemClearThinking20251015KeepAll>as(raw(), MessagesRequestContextManagementEditsItemClearThinking20251015KeepAll::matches, MessagesRequestContextManagementEditsItemClearThinking20251015KeepAll::of);
    }

    /** Creates this value from its {@code String} form. */
    public static MessagesRequestContextManagementEditsItemClearThinking20251015Keep of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }
}
