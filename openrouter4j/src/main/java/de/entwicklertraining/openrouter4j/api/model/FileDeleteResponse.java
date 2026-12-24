package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Confirmation that a file was deleted, in the negotiated shape.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FileDeleteResponse extends JsonValue {

    private FileDeleteResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FileDeleteResponse of(Object raw) {
        return raw == null ? null : new FileDeleteResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code OpenRouterFileDeleted} form. */
    public static FileDeleteResponse of(OpenRouterFileDeleted value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenRouterFileDeleted}, or {@code null} when it has another form */
    public OpenRouterFileDeleted asOpenRouterFileDeleted() {
        return Json.<OpenRouterFileDeleted>as(raw(), OpenRouterFileDeleted::matches, OpenRouterFileDeleted::of);
    }

    /** Creates this value from its {@code OpenAIFileDeleted} form. */
    public static FileDeleteResponse of(OpenAIFileDeleted value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIFileDeleted}, or {@code null} when it has another form */
    public OpenAIFileDeleted asOpenAIFileDeleted() {
        return Json.<OpenAIFileDeleted>as(raw(), OpenAIFileDeleted::matches, OpenAIFileDeleted::of);
    }

    /** Creates this value from its {@code AnthropicFileDeleted} form. */
    public static FileDeleteResponse of(AnthropicFileDeleted value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicFileDeleted}, or {@code null} when it has another form */
    public AnthropicFileDeleted asAnthropicFileDeleted() {
        return Json.<AnthropicFileDeleted>as(raw(), AnthropicFileDeleted::matches, AnthropicFileDeleted::of);
    }

    /** @return JSON field {@code _shape}, which every form has, or {@code null} when absent */
    public String shape() {
        return get("_shape", Json::string);
    }

    /** @return JSON field {@code id}, which every form has, or {@code null} when absent */
    public String id() {
        return get("id", Json::string);
    }
}
