package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The engine to use for parsing PDF files. "pdf-text" is deprecated and automatically redirected to "cloudflare-ai".
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PDFParserEngine extends JsonValue {
    public static final PDFParserEngine MISTRAL_OCR = of("mistral-ocr");
    public static final PDFParserEngine NATIVE = of("native");
    public static final PDFParserEngine CLOUDFLARE_AI = of("cloudflare-ai");
    public static final PDFParserEngine PDF_TEXT = of("pdf-text");

    private PDFParserEngine(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PDFParserEngine of(Object raw) {
        return raw == null ? null : new PDFParserEngine(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }
}
