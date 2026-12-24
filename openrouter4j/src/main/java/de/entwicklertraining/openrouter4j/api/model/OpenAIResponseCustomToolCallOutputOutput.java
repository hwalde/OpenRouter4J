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
public final class OpenAIResponseCustomToolCallOutputOutput extends JsonValue {

    private OpenAIResponseCustomToolCallOutputOutput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponseCustomToolCallOutputOutput of(Object raw) {
        return raw == null ? null : new OpenAIResponseCustomToolCallOutputOutput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static OpenAIResponseCustomToolCallOutputOutput of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<OpenAIResponseCustomToolCallOutputOutputObjectListItem>} form. */
    public static OpenAIResponseCustomToolCallOutputOutput ofListOpenAIResponseCustomToolCallOutputOutputObjectListItem(List<OpenAIResponseCustomToolCallOutputOutputObjectListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<OpenAIResponseCustomToolCallOutputOutputObjectListItem>}, or {@code null} when it has another form */
    public List<OpenAIResponseCustomToolCallOutputOutputObjectListItem> asListOpenAIResponseCustomToolCallOutputOutputObjectListItem() {
        return Json.<List<OpenAIResponseCustomToolCallOutputOutputObjectListItem>>as(raw(), Json.isList(OpenAIResponseCustomToolCallOutputOutputObjectListItem::matches), Json.list(OpenAIResponseCustomToolCallOutputOutputObjectListItem::of));
    }
}
