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
public final class MessagesMessageParamContentObjectListItemWebSearchToolResultContent extends JsonValue {

    private MessagesMessageParamContentObjectListItemWebSearchToolResultContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentObjectListItemWebSearchToolResultContent of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentObjectListItemWebSearchToolResultContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code List<AnthropicWebSearchResultBlockParam>} form. */
    public static MessagesMessageParamContentObjectListItemWebSearchToolResultContent ofListAnthropicWebSearchResultBlockParam(List<AnthropicWebSearchResultBlockParam> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<AnthropicWebSearchResultBlockParam>}, or {@code null} when it has another form */
    public List<AnthropicWebSearchResultBlockParam> asListAnthropicWebSearchResultBlockParam() {
        return Json.<List<AnthropicWebSearchResultBlockParam>>as(raw(), Json.isList(AnthropicWebSearchResultBlockParam::matches), Json.list(AnthropicWebSearchResultBlockParam::of));
    }

    /** Creates this value from its {@code MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError} form. */
    public static MessagesMessageParamContentObjectListItemWebSearchToolResultContent of(MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError}, or {@code null} when it has another form */
    public MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError asMessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError() {
        return Json.<MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError>as(raw(), MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError::matches, MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError::of);
    }
}
