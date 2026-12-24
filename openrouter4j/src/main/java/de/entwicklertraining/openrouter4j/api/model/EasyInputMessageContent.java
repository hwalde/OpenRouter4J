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
public final class EasyInputMessageContent extends JsonValue {

    private EasyInputMessageContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static EasyInputMessageContent of(Object raw) {
        return raw == null ? null : new EasyInputMessageContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code List<EasyInputMessageContentObjectListItem>} form. */
    public static EasyInputMessageContent ofListEasyInputMessageContentObjectListItem(List<EasyInputMessageContentObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<EasyInputMessageContentObjectListItem>}, or {@code null} when it has another form */
    public List<EasyInputMessageContentObjectListItem> asListEasyInputMessageContentObjectListItem() {
        return Json.<List<EasyInputMessageContentObjectListItem>>as(raw(), Json.isList(EasyInputMessageContentObjectListItem::matches), Json.list(EasyInputMessageContentObjectListItem::of));
    }

    /** Creates this value from its {@code String} form. */
    public static EasyInputMessageContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }
}
