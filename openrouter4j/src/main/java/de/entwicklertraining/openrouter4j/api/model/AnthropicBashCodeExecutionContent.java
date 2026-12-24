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
public final class AnthropicBashCodeExecutionContent extends JsonValue {

    private AnthropicBashCodeExecutionContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicBashCodeExecutionContent of(Object raw) {
        return raw == null ? null : new AnthropicBashCodeExecutionContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicBashCodeExecutionToolResultError} form. */
    public static AnthropicBashCodeExecutionContent of(AnthropicBashCodeExecutionToolResultError value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicBashCodeExecutionToolResultError}, or {@code null} when it has another form */
    public AnthropicBashCodeExecutionToolResultError asAnthropicBashCodeExecutionToolResultError() {
        return Json.<AnthropicBashCodeExecutionToolResultError>as(raw(), AnthropicBashCodeExecutionToolResultError::matches, AnthropicBashCodeExecutionToolResultError::of);
    }

    /** Creates this value from its {@code AnthropicBashCodeExecutionResult} form. */
    public static AnthropicBashCodeExecutionContent of(AnthropicBashCodeExecutionResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicBashCodeExecutionResult}, or {@code null} when it has another form */
    public AnthropicBashCodeExecutionResult asAnthropicBashCodeExecutionResult() {
        return Json.<AnthropicBashCodeExecutionResult>as(raw(), AnthropicBashCodeExecutionResult::matches, AnthropicBashCodeExecutionResult::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
