package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A stored file. The shape is negotiated per request — see the endpoint description.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FileResponse extends JsonValue {

    private FileResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FileResponse of(Object raw) {
        return raw == null ? null : new FileResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code OpenRouterFile} form. */
    public static FileResponse of(OpenRouterFile value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenRouterFile}, or {@code null} when it has another form */
    public OpenRouterFile asOpenRouterFile() {
        return Json.<OpenRouterFile>as(raw(), OpenRouterFile::matches, OpenRouterFile::of);
    }

    /** Creates this value from its {@code OpenAIFile} form. */
    public static FileResponse of(OpenAIFile value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIFile}, or {@code null} when it has another form */
    public OpenAIFile asOpenAIFile() {
        return Json.<OpenAIFile>as(raw(), OpenAIFile::matches, OpenAIFile::of);
    }

    /** Creates this value from its {@code AnthropicFile} form. */
    public static FileResponse of(AnthropicFile value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicFile}, or {@code null} when it has another form */
    public AnthropicFile asAnthropicFile() {
        return Json.<AnthropicFile>as(raw(), AnthropicFile::matches, AnthropicFile::of);
    }

    /** @return JSON field {@code _shape}, which every form has, or {@code null} when absent */
    public String shape() {
        return get("_shape", Json::string);
    }

    /** @return JSON field {@code filename}, which every form has, or {@code null} when absent */
    public String filename() {
        return get("filename", Json::string);
    }

    /** @return JSON field {@code id}, which every form has, or {@code null} when absent */
    public String id() {
        return get("id", Json::string);
    }
}
