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
public final class MessagesMessageParamContentListItemWebSearchToolResultContent extends JsonValue {

    private MessagesMessageParamContentListItemWebSearchToolResultContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentListItemWebSearchToolResultContent of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentListItemWebSearchToolResultContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code List<AnthropicWebSearchResultBlockParam>} form. */
    public static MessagesMessageParamContentListItemWebSearchToolResultContent ofListAnthropicWebSearchResultBlockParam(List<AnthropicWebSearchResultBlockParam> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<AnthropicWebSearchResultBlockParam>}, or {@code null} when it has another form */
    public List<AnthropicWebSearchResultBlockParam> asListAnthropicWebSearchResultBlockParam() {
        return Json.<List<AnthropicWebSearchResultBlockParam>>as(raw(), raw -> true, Json.list(AnthropicWebSearchResultBlockParam::of));
    }

    /** Creates this value from its {@code MessagesMessageParamContentListItemWebSearchToolResultContentWebSearchToolResultError} form. */
    public static MessagesMessageParamContentListItemWebSearchToolResultContent of(MessagesMessageParamContentListItemWebSearchToolResultContentWebSearchToolResultError value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentListItemWebSearchToolResultContentWebSearchToolResultError}, or {@code null} when it has another form */
    public MessagesMessageParamContentListItemWebSearchToolResultContentWebSearchToolResultError asMessagesMessageParamContentListItemWebSearchToolResultContentWebSearchToolResultError() {
        return Json.<MessagesMessageParamContentListItemWebSearchToolResultContentWebSearchToolResultError>as(raw(), MessagesMessageParamContentListItemWebSearchToolResultContentWebSearchToolResultError::matches, MessagesMessageParamContentListItemWebSearchToolResultContentWebSearchToolResultError::of);
    }
}
