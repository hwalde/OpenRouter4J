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
public final class MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs extends JsonValue {

    private MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs of(Object raw) {
        return raw == null ? null : new MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code Boolean} form. */
    public static MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs of(Boolean value) {
        return of((Object) value);
    }

    /** @return this value as {@code Boolean}, or {@code null} when it has another form */
    public Boolean asBoolean() {
        return Json.<Boolean>as(raw(), Json::isBoolean, Json::bool);
    }

    /** Creates this value from its {@code List<String>} form. */
    public static MessagesRequestContextManagementEditsItemClearToolUses20250919ClearToolInputs ofListString(List<String> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<String>}, or {@code null} when it has another form */
    public List<String> asListString() {
        return Json.<List<String>>as(raw(), Json.isList(Json::isString), Json.list(Json::string));
    }
}
