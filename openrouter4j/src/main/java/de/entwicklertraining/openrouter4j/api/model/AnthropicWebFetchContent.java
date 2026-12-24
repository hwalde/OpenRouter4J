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
public final class AnthropicWebFetchContent extends JsonValue {

    private AnthropicWebFetchContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicWebFetchContent of(Object raw) {
        return raw == null ? null : new AnthropicWebFetchContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicWebFetchToolResultError} form. */
    public static AnthropicWebFetchContent of(AnthropicWebFetchToolResultError value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicWebFetchToolResultError}, or {@code null} when it has another form */
    public AnthropicWebFetchToolResultError asAnthropicWebFetchToolResultError() {
        return Json.<AnthropicWebFetchToolResultError>as(raw(), AnthropicWebFetchToolResultError::matches, AnthropicWebFetchToolResultError::of);
    }

    /** Creates this value from its {@code AnthropicWebFetchBlock} form. */
    public static AnthropicWebFetchContent of(AnthropicWebFetchBlock value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicWebFetchBlock}, or {@code null} when it has another form */
    public AnthropicWebFetchBlock asAnthropicWebFetchBlock() {
        return Json.<AnthropicWebFetchBlock>as(raw(), AnthropicWebFetchBlock::matches, AnthropicWebFetchBlock::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
