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
public final class AnthropicTextEditorCodeExecutionContent extends JsonValue {

    private AnthropicTextEditorCodeExecutionContent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicTextEditorCodeExecutionContent of(Object raw) {
        return raw == null ? null : new AnthropicTextEditorCodeExecutionContent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /** Creates this value from its {@code AnthropicTextEditorCodeExecutionToolResultError} form. */
    public static AnthropicTextEditorCodeExecutionContent of(AnthropicTextEditorCodeExecutionToolResultError value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicTextEditorCodeExecutionToolResultError}, or {@code null} when it has another form */
    public AnthropicTextEditorCodeExecutionToolResultError asAnthropicTextEditorCodeExecutionToolResultError() {
        return Json.<AnthropicTextEditorCodeExecutionToolResultError>as(raw(), AnthropicTextEditorCodeExecutionToolResultError::matches, AnthropicTextEditorCodeExecutionToolResultError::of);
    }

    /** Creates this value from its {@code AnthropicTextEditorCodeExecutionViewResult} form. */
    public static AnthropicTextEditorCodeExecutionContent of(AnthropicTextEditorCodeExecutionViewResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicTextEditorCodeExecutionViewResult}, or {@code null} when it has another form */
    public AnthropicTextEditorCodeExecutionViewResult asAnthropicTextEditorCodeExecutionViewResult() {
        return Json.<AnthropicTextEditorCodeExecutionViewResult>as(raw(), AnthropicTextEditorCodeExecutionViewResult::matches, AnthropicTextEditorCodeExecutionViewResult::of);
    }

    /** Creates this value from its {@code AnthropicTextEditorCodeExecutionCreateResult} form. */
    public static AnthropicTextEditorCodeExecutionContent of(AnthropicTextEditorCodeExecutionCreateResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicTextEditorCodeExecutionCreateResult}, or {@code null} when it has another form */
    public AnthropicTextEditorCodeExecutionCreateResult asAnthropicTextEditorCodeExecutionCreateResult() {
        return Json.<AnthropicTextEditorCodeExecutionCreateResult>as(raw(), AnthropicTextEditorCodeExecutionCreateResult::matches, AnthropicTextEditorCodeExecutionCreateResult::of);
    }

    /** Creates this value from its {@code AnthropicTextEditorCodeExecutionStrReplaceResult} form. */
    public static AnthropicTextEditorCodeExecutionContent of(AnthropicTextEditorCodeExecutionStrReplaceResult value) {
        return of((Object) value);
    }

    /** @return this value as {@code AnthropicTextEditorCodeExecutionStrReplaceResult}, or {@code null} when it has another form */
    public AnthropicTextEditorCodeExecutionStrReplaceResult asAnthropicTextEditorCodeExecutionStrReplaceResult() {
        return Json.<AnthropicTextEditorCodeExecutionStrReplaceResult>as(raw(), AnthropicTextEditorCodeExecutionStrReplaceResult::matches, AnthropicTextEditorCodeExecutionStrReplaceResult::of);
    }

    /** @return JSON field {@code type}, which every form has, or {@code null} when absent */
    public String type() {
        return get("type", Json::string);
    }
}
