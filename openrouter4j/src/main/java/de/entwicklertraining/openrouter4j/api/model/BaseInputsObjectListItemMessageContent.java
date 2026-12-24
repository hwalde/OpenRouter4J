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
public final class BaseInputsObjectListItemMessageContent extends JsonValue {

    private BaseInputsObjectListItemMessageContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BaseInputsObjectListItemMessageContent of(Object raw) {
        return raw == null ? null : new BaseInputsObjectListItemMessageContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code List<BaseInputsObjectListItemMessageContentObjectListItem>} form. */
    public static BaseInputsObjectListItemMessageContent ofListBaseInputsObjectListItemMessageContentObjectListItem(List<BaseInputsObjectListItemMessageContentObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<BaseInputsObjectListItemMessageContentObjectListItem>}, or {@code null} when it has another form */
    public List<BaseInputsObjectListItemMessageContentObjectListItem> asListBaseInputsObjectListItemMessageContentObjectListItem() {
        return Json.<List<BaseInputsObjectListItemMessageContentObjectListItem>>as(raw(), Json.isList(BaseInputsObjectListItemMessageContentObjectListItem::matches), Json.list(BaseInputsObjectListItemMessageContentObjectListItem::of));
    }

    /** Creates this value from its {@code String} form. */
    public static BaseInputsObjectListItemMessageContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }
}
