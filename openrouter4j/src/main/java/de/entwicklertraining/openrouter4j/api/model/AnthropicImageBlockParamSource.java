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
public final class AnthropicImageBlockParamSource extends JsonValue {

    private AnthropicImageBlockParamSource(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicImageBlockParamSource of(Object raw) {
        return raw == null ? null : new AnthropicImageBlockParamSource(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicBase64ImageSource} form. */
    public static AnthropicImageBlockParamSource of(AnthropicBase64ImageSource value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicBase64ImageSource}, or {@code null} when it has another form */
    public AnthropicBase64ImageSource asAnthropicBase64ImageSource() {
        return Json.<AnthropicBase64ImageSource>as(raw(), AnthropicBase64ImageSource::matches, AnthropicBase64ImageSource::of);
    }

    /** Creates this value from its {@code AnthropicUrlImageSource} form. */
    public static AnthropicImageBlockParamSource of(AnthropicUrlImageSource value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicUrlImageSource}, or {@code null} when it has another form */
    public AnthropicUrlImageSource asAnthropicUrlImageSource() {
        return Json.<AnthropicUrlImageSource>as(raw(), AnthropicUrlImageSource::matches, AnthropicUrlImageSource::of);
    }

    /** Creates this value from its {@code AnthropicFileDocumentSource} form. */
    public static AnthropicImageBlockParamSource of(AnthropicFileDocumentSource value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicFileDocumentSource}, or {@code null} when it has another form */
    public AnthropicFileDocumentSource asAnthropicFileDocumentSource() {
        return Json.<AnthropicFileDocumentSource>as(raw(), AnthropicFileDocumentSource::matches, AnthropicFileDocumentSource::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
