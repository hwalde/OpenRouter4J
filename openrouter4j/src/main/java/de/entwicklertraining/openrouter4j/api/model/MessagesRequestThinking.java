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
public final class MessagesRequestThinking extends JsonValue {

    private MessagesRequestThinking(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestThinking of(Object raw) {
        return raw == null ? null : new MessagesRequestThinking(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code MessagesRequestThinkingEnabled} form. */
    public static MessagesRequestThinking of(MessagesRequestThinkingEnabled value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestThinkingEnabled}, or {@code null} when it has another form */
    public MessagesRequestThinkingEnabled asMessagesRequestThinkingEnabled() {
        return Json.<MessagesRequestThinkingEnabled>as(raw(), MessagesRequestThinkingEnabled::matches, MessagesRequestThinkingEnabled::of);
    }

    /** Creates this value from its {@code MessagesRequestThinkingDisabled} form. */
    public static MessagesRequestThinking of(MessagesRequestThinkingDisabled value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestThinkingDisabled}, or {@code null} when it has another form */
    public MessagesRequestThinkingDisabled asMessagesRequestThinkingDisabled() {
        return Json.<MessagesRequestThinkingDisabled>as(raw(), MessagesRequestThinkingDisabled::matches, MessagesRequestThinkingDisabled::of);
    }

    /** Creates this value from its {@code MessagesRequestThinkingAdaptive} form. */
    public static MessagesRequestThinking of(MessagesRequestThinkingAdaptive value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestThinkingAdaptive}, or {@code null} when it has another form */
    public MessagesRequestThinkingAdaptive asMessagesRequestThinkingAdaptive() {
        return Json.<MessagesRequestThinkingAdaptive>as(raw(), MessagesRequestThinkingAdaptive::matches, MessagesRequestThinkingAdaptive::of);
    }

    /** Creates this value from its {@code MessagesRequestThinkingBetweenTools} form. */
    public static MessagesRequestThinking of(MessagesRequestThinkingBetweenTools value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestThinkingBetweenTools}, or {@code null} when it has another form */
    public MessagesRequestThinkingBetweenTools asMessagesRequestThinkingBetweenTools() {
        return Json.<MessagesRequestThinkingBetweenTools>as(raw(), MessagesRequestThinkingBetweenTools::matches, MessagesRequestThinkingBetweenTools::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
