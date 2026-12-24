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
public final class MessagesRequestToolChoice extends JsonValue {

    private MessagesRequestToolChoice(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestToolChoice of(Object raw) {
        return raw == null ? null : new MessagesRequestToolChoice(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code MessagesRequestToolChoiceAuto} form. */
    public static MessagesRequestToolChoice of(MessagesRequestToolChoiceAuto value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestToolChoiceAuto}, or {@code null} when it has another form */
    public MessagesRequestToolChoiceAuto asMessagesRequestToolChoiceAuto() {
        return Json.<MessagesRequestToolChoiceAuto>as(raw(), MessagesRequestToolChoiceAuto::matches, MessagesRequestToolChoiceAuto::of);
    }

    /** Creates this value from its {@code MessagesRequestToolChoiceAny} form. */
    public static MessagesRequestToolChoice of(MessagesRequestToolChoiceAny value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestToolChoiceAny}, or {@code null} when it has another form */
    public MessagesRequestToolChoiceAny asMessagesRequestToolChoiceAny() {
        return Json.<MessagesRequestToolChoiceAny>as(raw(), MessagesRequestToolChoiceAny::matches, MessagesRequestToolChoiceAny::of);
    }

    /** Creates this value from its {@code MessagesRequestToolChoiceNone} form. */
    public static MessagesRequestToolChoice of(MessagesRequestToolChoiceNone value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestToolChoiceNone}, or {@code null} when it has another form */
    public MessagesRequestToolChoiceNone asMessagesRequestToolChoiceNone() {
        return Json.<MessagesRequestToolChoiceNone>as(raw(), MessagesRequestToolChoiceNone::matches, MessagesRequestToolChoiceNone::of);
    }

    /** Creates this value from its {@code MessagesRequestToolChoiceTool} form. */
    public static MessagesRequestToolChoice of(MessagesRequestToolChoiceTool value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesRequestToolChoiceTool}, or {@code null} when it has another form */
    public MessagesRequestToolChoiceTool asMessagesRequestToolChoiceTool() {
        return Json.<MessagesRequestToolChoiceTool>as(raw(), MessagesRequestToolChoiceTool::matches, MessagesRequestToolChoiceTool::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
