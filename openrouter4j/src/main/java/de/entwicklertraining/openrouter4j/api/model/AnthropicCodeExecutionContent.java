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
public final class AnthropicCodeExecutionContent extends JsonValue {

    private AnthropicCodeExecutionContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicCodeExecutionContent of(Object raw) {
        return raw == null ? null : new AnthropicCodeExecutionContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicCodeExecutionToolResultError} form. */
    public static AnthropicCodeExecutionContent of(AnthropicCodeExecutionToolResultError value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCodeExecutionToolResultError}, or {@code null} when it has another form */
    public AnthropicCodeExecutionToolResultError asAnthropicCodeExecutionToolResultError() {
        return Json.<AnthropicCodeExecutionToolResultError>as(raw(), AnthropicCodeExecutionToolResultError::matches, AnthropicCodeExecutionToolResultError::of);
    }

    /** Creates this value from its {@code AnthropicCodeExecutionResult} form. */
    public static AnthropicCodeExecutionContent of(AnthropicCodeExecutionResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicCodeExecutionResult}, or {@code null} when it has another form */
    public AnthropicCodeExecutionResult asAnthropicCodeExecutionResult() {
        return Json.<AnthropicCodeExecutionResult>as(raw(), AnthropicCodeExecutionResult::matches, AnthropicCodeExecutionResult::of);
    }

    /** Creates this value from its {@code AnthropicEncryptedCodeExecutionResult} form. */
    public static AnthropicCodeExecutionContent of(AnthropicEncryptedCodeExecutionResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicEncryptedCodeExecutionResult}, or {@code null} when it has another form */
    public AnthropicEncryptedCodeExecutionResult asAnthropicEncryptedCodeExecutionResult() {
        return Json.<AnthropicEncryptedCodeExecutionResult>as(raw(), AnthropicEncryptedCodeExecutionResult::matches, AnthropicEncryptedCodeExecutionResult::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
