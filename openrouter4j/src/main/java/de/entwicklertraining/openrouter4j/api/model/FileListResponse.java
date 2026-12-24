package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A page of files, in the negotiated shape.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FileListResponse extends JsonValue {

    private FileListResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FileListResponse of(Object raw) {
        return raw == null ? null : new FileListResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code OpenRouterFileList} form. */
    public static FileListResponse of(OpenRouterFileList value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenRouterFileList}, or {@code null} when it has another form */
    public OpenRouterFileList asOpenRouterFileList() {
        return Json.<OpenRouterFileList>as(raw(), OpenRouterFileList::matches, OpenRouterFileList::of);
    }

    /** Creates this value from its {@code OpenAIFileList} form. */
    public static FileListResponse of(OpenAIFileList value) {
        return of((Object) value);
    }

    /** @return this value as {@code OpenAIFileList}, or {@code null} when it has another form */
    public OpenAIFileList asOpenAIFileList() {
        return Json.<OpenAIFileList>as(raw(), OpenAIFileList::matches, OpenAIFileList::of);
    }

    /** Creates this value from its {@code AnthropicFileList} form. */
    public static FileListResponse of(AnthropicFileList value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicFileList}, or {@code null} when it has another form */
    public AnthropicFileList asAnthropicFileList() {
        return Json.<AnthropicFileList>as(raw(), AnthropicFileList::matches, AnthropicFileList::of);
    }

    /** @return JSON field {@code _shape}, which every form has, or {@code null} when absent */
    public String shape() {
        return get("_shape", Json::string);
    }

    /** @return JSON field {@code first_id}, which every form has, or {@code null} when absent */
    public String firstId() {
        return get("first_id", Json::string);
    }

    /** @return JSON field {@code has_more}, which every form has, or {@code null} when absent */
    public Boolean hasMore() {
        return get("has_more", Json::bool);
    }

    /** @return JSON field {@code last_id}, which every form has, or {@code null} when absent */
    public String lastId() {
        return get("last_id", Json::string);
    }
}
