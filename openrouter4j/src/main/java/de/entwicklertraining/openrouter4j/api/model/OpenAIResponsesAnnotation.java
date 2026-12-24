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
public final class OpenAIResponsesAnnotation extends JsonValue {

    private OpenAIResponsesAnnotation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponsesAnnotation of(Object raw) {
        return raw == null ? null : new OpenAIResponsesAnnotation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code FileCitation} form. */
    public static OpenAIResponsesAnnotation of(FileCitation value) {
        return of((Object) value);
    }

    /** @return this value as {@code FileCitation}, or {@code null} when it has another form */
    public FileCitation asFileCitation() {
        return Json.<FileCitation>as(raw(), FileCitation::matches, FileCitation::of);
    }

    /** Creates this value from its {@code URLCitation} form. */
    public static OpenAIResponsesAnnotation of(URLCitation value) {
        return of((Object) value);
    }

    /** @return this value as {@code URLCitation}, or {@code null} when it has another form */
    public URLCitation asURLCitation() {
        return Json.<URLCitation>as(raw(), URLCitation::matches, URLCitation::of);
    }

    /** Creates this value from its {@code FilePath} form. */
    public static OpenAIResponsesAnnotation of(FilePath value) {
        return of((Object) value);
    }

    /** @return this value as {@code FilePath}, or {@code null} when it has another form */
    public FilePath asFilePath() {
        return Json.<FilePath>as(raw(), FilePath::matches, FilePath::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
