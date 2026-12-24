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
public final class AnthropicTextEditorCodeExecutionViewResult extends JsonValue {

    private AnthropicTextEditorCodeExecutionViewResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicTextEditorCodeExecutionViewResult of(Object raw) {
        return raw == null ? null : new AnthropicTextEditorCodeExecutionViewResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "text_editor_code_execution_view_result") && Json.is(raw, "file_type", "text", "image", "pdf") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public String content() {
        return get("content", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code file_type}, {@code null} (a list or map: empty) when absent
     */
    public String fileType() {
        return get("file_type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code num_lines}, {@code null} (a list or map: empty) when absent
     */
    public Long numLines() {
        return get("num_lines", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code start_line}, {@code null} (a list or map: empty) when absent
     */
    public Long startLine() {
        return get("start_line", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code total_lines}, {@code null} (a list or map: empty) when absent
     */
    public Long totalLines() {
        return get("total_lines", Json::integer);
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
            json.put("type", "text_editor_code_execution_view_result");
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code file_type}.  */
        public Builder fileType(String value) {
            Json.put(json, "file_type", value);
            return this;
        }

        /** Sets {@code num_lines}.  */
        public Builder numLines(Long value) {
            Json.put(json, "num_lines", value);
            return this;
        }

        /** Sets {@code num_lines}.  */
        public Builder numLines(long value) {
            Json.put(json, "num_lines", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code num_lines}. */
        public Builder numLinesNull() {
            json.put("num_lines", JSONObject.NULL);
            return this;
        }

        /** Sets {@code start_line}.  */
        public Builder startLine(Long value) {
            Json.put(json, "start_line", value);
            return this;
        }

        /** Sets {@code start_line}.  */
        public Builder startLine(long value) {
            Json.put(json, "start_line", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code start_line}. */
        public Builder startLineNull() {
            json.put("start_line", JSONObject.NULL);
            return this;
        }

        /** Sets {@code total_lines}.  */
        public Builder totalLines(Long value) {
            Json.put(json, "total_lines", value);
            return this;
        }

        /** Sets {@code total_lines}.  */
        public Builder totalLines(long value) {
            Json.put(json, "total_lines", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code total_lines}. */
        public Builder totalLinesNull() {
            json.put("total_lines", JSONObject.NULL);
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

        public AnthropicTextEditorCodeExecutionViewResult build() {

            Json.require(json, "content");

            Json.require(json, "file_type");

            Json.require(json, "num_lines");

            Json.require(json, "start_line");

            Json.require(json, "total_lines");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
