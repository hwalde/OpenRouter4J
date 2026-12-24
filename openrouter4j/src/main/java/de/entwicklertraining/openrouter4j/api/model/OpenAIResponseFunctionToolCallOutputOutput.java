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
public final class OpenAIResponseFunctionToolCallOutputOutput extends JsonValue {

    private OpenAIResponseFunctionToolCallOutputOutput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponseFunctionToolCallOutputOutput of(Object raw) {
        return raw == null ? null : new OpenAIResponseFunctionToolCallOutputOutput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static OpenAIResponseFunctionToolCallOutputOutput of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), raw -> true, Json::string);
    }

    /** Creates this value from its {@code List<OpenAIResponseFunctionToolCallOutputOutputListItem>} form. */
    public static OpenAIResponseFunctionToolCallOutputOutput ofListOpenAIResponseFunctionToolCallOutputOutputListItem(List<OpenAIResponseFunctionToolCallOutputOutputListItem> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<OpenAIResponseFunctionToolCallOutputOutputListItem>}, or {@code null} when it has another form */
    public List<OpenAIResponseFunctionToolCallOutputOutputListItem> asListOpenAIResponseFunctionToolCallOutputOutputListItem() {
        return Json.<List<OpenAIResponseFunctionToolCallOutputOutputListItem>>as(raw(), raw -> true, Json.list(OpenAIResponseFunctionToolCallOutputOutputListItem::of));
    }
}
