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
public final class BaseInputsListItemMessageContent extends JsonValue {

    private BaseInputsListItemMessageContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BaseInputsListItemMessageContent of(Object raw) {
        return raw == null ? null : new BaseInputsListItemMessageContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code List<BaseInputsListItemMessageContentListItem>} form. */
    public static BaseInputsListItemMessageContent ofListBaseInputsListItemMessageContentListItem(List<BaseInputsListItemMessageContentListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<BaseInputsListItemMessageContentListItem>}, or {@code null} when it has another form */
    public List<BaseInputsListItemMessageContentListItem> asListBaseInputsListItemMessageContentListItem() {
        return Json.<List<BaseInputsListItemMessageContentListItem>>as(raw(), raw -> true, Json.list(BaseInputsListItemMessageContentListItem::of));
    }

    /** Creates this value from its {@code String} form. */
    public static BaseInputsListItemMessageContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), raw -> true, Json::string);
    }
}
