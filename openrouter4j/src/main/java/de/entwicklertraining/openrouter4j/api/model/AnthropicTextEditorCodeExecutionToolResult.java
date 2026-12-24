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
public final class AnthropicTextEditorCodeExecutionToolResult extends JsonValue {

    private AnthropicTextEditorCodeExecutionToolResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicTextEditorCodeExecutionToolResult of(Object raw) {
        return raw == null ? null : new AnthropicTextEditorCodeExecutionToolResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "text_editor_code_execution_tool_result") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicTextEditorCodeExecutionContent content() {
        return get("content", AnthropicTextEditorCodeExecutionContent::of);
    }

    /**
     *
     *
     * @return JSON field {@code tool_use_id}, {@code null} (a list or map: empty) when absent
     */
    public String toolUseId() {
        return get("tool_use_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "text_editor_code_execution_tool_result");
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicTextEditorCodeExecutionContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicTextEditorCodeExecutionToolResultError value) {
            Json.put(json, "content", AnthropicTextEditorCodeExecutionContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicTextEditorCodeExecutionViewResult value) {
            Json.put(json, "content", AnthropicTextEditorCodeExecutionContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicTextEditorCodeExecutionCreateResult value) {
            Json.put(json, "content", AnthropicTextEditorCodeExecutionContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicTextEditorCodeExecutionStrReplaceResult value) {
            Json.put(json, "content", AnthropicTextEditorCodeExecutionContent.of(value));
            return this;
        }

        /** Sets {@code tool_use_id}.  */
        public Builder toolUseId(String value) {
            Json.put(json, "tool_use_id", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AnthropicTextEditorCodeExecutionToolResult build() {

            Json.require(json, "content");

            Json.require(json, "tool_use_id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
