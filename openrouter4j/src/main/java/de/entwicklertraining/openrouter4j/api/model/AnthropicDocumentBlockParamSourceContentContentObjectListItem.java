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
public final class AnthropicDocumentBlockParamSourceContentContentObjectListItem extends JsonValue {

    private AnthropicDocumentBlockParamSourceContentContentObjectListItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicDocumentBlockParamSourceContentContentObjectListItem of(Object raw) {
        return raw == null ? null : new AnthropicDocumentBlockParamSourceContentContentObjectListItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicTextBlockParam} form. */
    public static AnthropicDocumentBlockParamSourceContentContentObjectListItem of(AnthropicTextBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicTextBlockParam}, or {@code null} when it has another form */
    public AnthropicTextBlockParam asAnthropicTextBlockParam() {
        return Json.<AnthropicTextBlockParam>as(raw(), AnthropicTextBlockParam::matches, AnthropicTextBlockParam::of);
    }

    /** Creates this value from its {@code AnthropicImageBlockParam} form. */
    public static AnthropicDocumentBlockParamSourceContentContentObjectListItem of(AnthropicImageBlockParam value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicImageBlockParam}, or {@code null} when it has another form */
    public AnthropicImageBlockParam asAnthropicImageBlockParam() {
        return Json.<AnthropicImageBlockParam>as(raw(), AnthropicImageBlockParam::matches, AnthropicImageBlockParam::of);
    }

    /** @return JSON field {@code cache_control}, which every form has, or {@code null} when absent */
    public AnthropicCacheControlDirective cacheControl() {
        return get("cache_control", AnthropicCacheControlDirective::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
