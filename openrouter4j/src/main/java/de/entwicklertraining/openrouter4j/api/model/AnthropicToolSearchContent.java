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
public final class AnthropicToolSearchContent extends JsonValue {

    private AnthropicToolSearchContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicToolSearchContent of(Object raw) {
        return raw == null ? null : new AnthropicToolSearchContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicToolSearchResultError} form. */
    public static AnthropicToolSearchContent of(AnthropicToolSearchResultError value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolSearchResultError}, or {@code null} when it has another form */
    public AnthropicToolSearchResultError asAnthropicToolSearchResultError() {
        return Json.<AnthropicToolSearchResultError>as(raw(), AnthropicToolSearchResultError::matches, AnthropicToolSearchResultError::of);
    }

    /** Creates this value from its {@code AnthropicToolSearchResult} form. */
    public static AnthropicToolSearchContent of(AnthropicToolSearchResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicToolSearchResult}, or {@code null} when it has another form */
    public AnthropicToolSearchResult asAnthropicToolSearchResult() {
        return Json.<AnthropicToolSearchResult>as(raw(), AnthropicToolSearchResult::matches, AnthropicToolSearchResult::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
