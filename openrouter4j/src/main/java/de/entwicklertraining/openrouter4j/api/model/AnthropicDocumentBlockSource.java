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
public final class AnthropicDocumentBlockSource extends JsonValue {

    private AnthropicDocumentBlockSource(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicDocumentBlockSource of(Object raw) {
        return raw == null ? null : new AnthropicDocumentBlockSource(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicBase64PdfSource} form. */
    public static AnthropicDocumentBlockSource of(AnthropicBase64PdfSource value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicBase64PdfSource}, or {@code null} when it has another form */
    public AnthropicBase64PdfSource asAnthropicBase64PdfSource() {
        return Json.<AnthropicBase64PdfSource>as(raw(), AnthropicBase64PdfSource::matches, AnthropicBase64PdfSource::of);
    }

    /** Creates this value from its {@code AnthropicPlainTextSource} form. */
    public static AnthropicDocumentBlockSource of(AnthropicPlainTextSource value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicPlainTextSource}, or {@code null} when it has another form */
    public AnthropicPlainTextSource asAnthropicPlainTextSource() {
        return Json.<AnthropicPlainTextSource>as(raw(), AnthropicPlainTextSource::matches, AnthropicPlainTextSource::of);
    }

    /** @return JSON field {@code data}, which every form has, or {@code null} when absent */
    public String data() {
        return get("data", Json::string);
    }

    /** @return JSON field {@code media_type}, which every form has, or {@code null} when absent */
    public String mediaType() {
        return get("media_type", Json::string);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
