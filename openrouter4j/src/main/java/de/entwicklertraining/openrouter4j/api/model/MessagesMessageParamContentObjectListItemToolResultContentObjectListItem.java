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
public final class MessagesMessageParamContentObjectListItemToolResultContentObjectListItem extends JsonValue {

    private MessagesMessageParamContentObjectListItemToolResultContentObjectListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentObjectListItemToolResultContentObjectListItem of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentObjectListItemToolResultContentObjectListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicTextBlockParam} form. */
    public static MessagesMessageParamContentObjectListItemToolResultContentObjectListItem of(AnthropicTextBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicTextBlockParam}, or {@code null} when it has another form */
    public AnthropicTextBlockParam asAnthropicTextBlockParam() {
        return Json.<AnthropicTextBlockParam>as(raw(), AnthropicTextBlockParam::matches, AnthropicTextBlockParam::of);
    }

    /** Creates this value from its {@code AnthropicImageBlockParam} form. */
    public static MessagesMessageParamContentObjectListItemToolResultContentObjectListItem of(AnthropicImageBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicImageBlockParam}, or {@code null} when it has another form */
    public AnthropicImageBlockParam asAnthropicImageBlockParam() {
        return Json.<AnthropicImageBlockParam>as(raw(), AnthropicImageBlockParam::matches, AnthropicImageBlockParam::of);
    }

    /** Creates this value from its {@code MessagesMessageParamContentObjectListItemToolResultContentObjectListItemToolReference} form. */
    public static MessagesMessageParamContentObjectListItemToolResultContentObjectListItem of(MessagesMessageParamContentObjectListItemToolResultContentObjectListItemToolReference value) {
        return of((Object) value);
    }

    /** @return this value as {@code MessagesMessageParamContentObjectListItemToolResultContentObjectListItemToolReference}, or {@code null} when it has another form */
    public MessagesMessageParamContentObjectListItemToolResultContentObjectListItemToolReference asMessagesMessageParamContentObjectListItemToolResultContentObjectListItemToolReference() {
        return Json.<MessagesMessageParamContentObjectListItemToolResultContentObjectListItemToolReference>as(raw(), MessagesMessageParamContentObjectListItemToolResultContentObjectListItemToolReference::matches, MessagesMessageParamContentObjectListItemToolResultContentObjectListItemToolReference::of);
    }

    /** Creates this value from its {@code AnthropicSearchResultBlockParam} form. */
    public static MessagesMessageParamContentObjectListItemToolResultContentObjectListItem of(AnthropicSearchResultBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicSearchResultBlockParam}, or {@code null} when it has another form */
    public AnthropicSearchResultBlockParam asAnthropicSearchResultBlockParam() {
        return Json.<AnthropicSearchResultBlockParam>as(raw(), AnthropicSearchResultBlockParam::matches, AnthropicSearchResultBlockParam::of);
    }

    /** Creates this value from its {@code AnthropicDocumentBlockParam} form. */
    public static MessagesMessageParamContentObjectListItemToolResultContentObjectListItem of(AnthropicDocumentBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicDocumentBlockParam}, or {@code null} when it has another form */
    public AnthropicDocumentBlockParam asAnthropicDocumentBlockParam() {
        return Json.<AnthropicDocumentBlockParam>as(raw(), AnthropicDocumentBlockParam::matches, AnthropicDocumentBlockParam::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
