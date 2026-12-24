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
public final class AnthropicDocumentBlockParamSource extends JsonValue {

    private AnthropicDocumentBlockParamSource(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicDocumentBlockParamSource of(Object raw) {
        return raw == null ? null : new AnthropicDocumentBlockParamSource(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicBase64PdfSource} form. */
    public static AnthropicDocumentBlockParamSource of(AnthropicBase64PdfSource value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicBase64PdfSource}, or {@code null} when it has another form */
    public AnthropicBase64PdfSource asAnthropicBase64PdfSource() {
        return Json.<AnthropicBase64PdfSource>as(raw(), AnthropicBase64PdfSource::matches, AnthropicBase64PdfSource::of);
    }

    /** Creates this value from its {@code AnthropicPlainTextSource} form. */
    public static AnthropicDocumentBlockParamSource of(AnthropicPlainTextSource value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicPlainTextSource}, or {@code null} when it has another form */
    public AnthropicPlainTextSource asAnthropicPlainTextSource() {
        return Json.<AnthropicPlainTextSource>as(raw(), AnthropicPlainTextSource::matches, AnthropicPlainTextSource::of);
    }

    /** Creates this value from its {@code AnthropicDocumentBlockParamSourceContent} form. */
    public static AnthropicDocumentBlockParamSource of(AnthropicDocumentBlockParamSourceContent value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicDocumentBlockParamSourceContent}, or {@code null} when it has another form */
    public AnthropicDocumentBlockParamSourceContent asAnthropicDocumentBlockParamSourceContent() {
        return Json.<AnthropicDocumentBlockParamSourceContent>as(raw(), AnthropicDocumentBlockParamSourceContent::matches, AnthropicDocumentBlockParamSourceContent::of);
    }

    /** Creates this value from its {@code AnthropicUrlPdfSource} form. */
    public static AnthropicDocumentBlockParamSource of(AnthropicUrlPdfSource value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicUrlPdfSource}, or {@code null} when it has another form */
    public AnthropicUrlPdfSource asAnthropicUrlPdfSource() {
        return Json.<AnthropicUrlPdfSource>as(raw(), AnthropicUrlPdfSource::matches, AnthropicUrlPdfSource::of);
    }

    /** Creates this value from its {@code AnthropicFileDocumentSource} form. */
    public static AnthropicDocumentBlockParamSource of(AnthropicFileDocumentSource value) {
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
