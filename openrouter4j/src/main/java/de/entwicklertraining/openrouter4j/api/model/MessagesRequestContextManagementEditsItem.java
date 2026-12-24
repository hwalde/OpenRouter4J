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
public final class MessagesRequestContextManagementEditsItem extends JsonValue {

    private MessagesRequestContextManagementEditsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestContextManagementEditsItem of(Object raw) {
        return raw == null ? null : new MessagesRequestContextManagementEditsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code MessagesRequestContextManagementEditsItemClearToolUses20250919} form. */
    public static MessagesRequestContextManagementEditsItem of(MessagesRequestContextManagementEditsItemClearToolUses20250919 value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestContextManagementEditsItemClearToolUses20250919}, or {@code null} when it has another form */
    public MessagesRequestContextManagementEditsItemClearToolUses20250919 asMessagesRequestContextManagementEditsItemClearToolUses20250919() {
        return Json.<MessagesRequestContextManagementEditsItemClearToolUses20250919>as(raw(), MessagesRequestContextManagementEditsItemClearToolUses20250919::matches, MessagesRequestContextManagementEditsItemClearToolUses20250919::of);
    }

    /** Creates this value from its {@code MessagesRequestContextManagementEditsItemClearThinking20251015} form. */
    public static MessagesRequestContextManagementEditsItem of(MessagesRequestContextManagementEditsItemClearThinking20251015 value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestContextManagementEditsItemClearThinking20251015}, or {@code null} when it has another form */
    public MessagesRequestContextManagementEditsItemClearThinking20251015 asMessagesRequestContextManagementEditsItemClearThinking20251015() {
        return Json.<MessagesRequestContextManagementEditsItemClearThinking20251015>as(raw(), MessagesRequestContextManagementEditsItemClearThinking20251015::matches, MessagesRequestContextManagementEditsItemClearThinking20251015::of);
    }

    /** Creates this value from its {@code MessagesRequestContextManagementEditsItemCompact20260112} form. */
    public static MessagesRequestContextManagementEditsItem of(MessagesRequestContextManagementEditsItemCompact20260112 value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestContextManagementEditsItemCompact20260112}, or {@code null} when it has another form */
    public MessagesRequestContextManagementEditsItemCompact20260112 asMessagesRequestContextManagementEditsItemCompact20260112() {
        return Json.<MessagesRequestContextManagementEditsItemCompact20260112>as(raw(), MessagesRequestContextManagementEditsItemCompact20260112::matches, MessagesRequestContextManagementEditsItemCompact20260112::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
