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
public final class AnthropicWebSearchToolResultContent extends JsonValue {

    private AnthropicWebSearchToolResultContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicWebSearchToolResultContent of(Object raw) {
        return raw == null ? null : new AnthropicWebSearchToolResultContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code List<AnthropicWebSearchResult>} form. */
    public static AnthropicWebSearchToolResultContent ofListAnthropicWebSearchResult(List<AnthropicWebSearchResult> value) {
        return of((Object) value);
    }

    /** @return this value as {@code List<AnthropicWebSearchResult>}, or {@code null} when it has another form */
    public List<AnthropicWebSearchResult> asListAnthropicWebSearchResult() {
        return Json.<List<AnthropicWebSearchResult>>as(raw(), Json.isList(AnthropicWebSearchResult::matches), Json.list(AnthropicWebSearchResult::of));
    }

    /** Creates this value from its {@code AnthropicWebSearchToolResultError} form. */
    public static AnthropicWebSearchToolResultContent of(AnthropicWebSearchToolResultError value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicWebSearchToolResultError}, or {@code null} when it has another form */
    public AnthropicWebSearchToolResultError asAnthropicWebSearchToolResultError() {
        return Json.<AnthropicWebSearchToolResultError>as(raw(), AnthropicWebSearchToolResultError::matches, AnthropicWebSearchToolResultError::of);
    }
}
