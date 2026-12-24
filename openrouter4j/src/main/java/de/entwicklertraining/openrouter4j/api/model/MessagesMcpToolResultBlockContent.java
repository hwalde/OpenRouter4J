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
public final class MessagesMcpToolResultBlockContent extends JsonValue {

    private MessagesMcpToolResultBlockContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMcpToolResultBlockContent of(Object raw) {
        return raw == null ? null : new MessagesMcpToolResultBlockContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code String} form. */
    public static MessagesMcpToolResultBlockContent of(String value) {
        return of((Object) value);
    }

    /** @return this value as {@code String}, or {@code null} when it has another form */
    public String asString() {
        return Json.<String>as(raw(), Json::isString, Json::string);
    }

    /** Creates this value from its {@code List<AnthropicTextBlockParam>} form. */
    public static MessagesMcpToolResultBlockContent ofListAnthropicTextBlockParam(List<AnthropicTextBlockParam> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<AnthropicTextBlockParam>}, or {@code null} when it has another form */
    public List<AnthropicTextBlockParam> asListAnthropicTextBlockParam() {
        return Json.<List<AnthropicTextBlockParam>>as(raw(), Json.isList(AnthropicTextBlockParam::matches), Json.list(AnthropicTextBlockParam::of));
    }
}
