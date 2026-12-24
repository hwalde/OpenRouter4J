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
public final class AnthropicTextEditorCodeExecutionStrReplaceResult extends JsonValue {

    private AnthropicTextEditorCodeExecutionStrReplaceResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicTextEditorCodeExecutionStrReplaceResult of(Object raw) {
        return raw == null ? null : new AnthropicTextEditorCodeExecutionStrReplaceResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "text_editor_code_execution_str_replace_result") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code lines}, {@code null} (a list or map: empty) when absent
     */
    public List<String> lines() {
        return getList("lines", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code new_lines}, {@code null} (a list or map: empty) when absent
     */
    public Long newLines() {
        return get("new_lines", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code new_start}, {@code null} (a list or map: empty) when absent
     */
    public Long newStart() {
        return get("new_start", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code old_lines}, {@code null} (a list or map: empty) when absent
     */
    public Long oldLines() {
        return get("old_lines", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code old_start}, {@code null} (a list or map: empty) when absent
     */
    public Long oldStart() {
        return get("old_start", Json::integer);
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
            json.put("type", "text_editor_code_execution_str_replace_result");
        }

        /** Sets {@code lines}.  */
        public Builder lines(List<String> value) {
            Json.put(json, "lines", value);
            return this;
        }

        /** Sets {@code lines}.  */
        public Builder lines(String... values) {
            Json.put(json, "lines", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code lines}.  */
        public Builder addLine(String value) {
            Json.add(json, "lines", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code lines}. */
        public Builder linesNull() {
            json.put("lines", JSONObject.NULL);
            return this;
        }

        /** Sets {@code new_lines}.  */
        public Builder newLines(Long value) {
            Json.put(json, "new_lines", value);
            return this;
        }

        /** Sets {@code new_lines}.  */
        public Builder newLines(long value) {
            Json.put(json, "new_lines", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code new_lines}. */
        public Builder newLinesNull() {
            json.put("new_lines", JSONObject.NULL);
            return this;
        }

        /** Sets {@code new_start}.  */
        public Builder newStart(Long value) {
            Json.put(json, "new_start", value);
            return this;
        }

        /** Sets {@code new_start}.  */
        public Builder newStart(long value) {
            Json.put(json, "new_start", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code new_start}. */
        public Builder newStartNull() {
            json.put("new_start", JSONObject.NULL);
            return this;
        }

        /** Sets {@code old_lines}.  */
        public Builder oldLines(Long value) {
            Json.put(json, "old_lines", value);
            return this;
        }

        /** Sets {@code old_lines}.  */
        public Builder oldLines(long value) {
            Json.put(json, "old_lines", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code old_lines}. */
        public Builder oldLinesNull() {
            json.put("old_lines", JSONObject.NULL);
            return this;
        }

        /** Sets {@code old_start}.  */
        public Builder oldStart(Long value) {
            Json.put(json, "old_start", value);
            return this;
        }

        /** Sets {@code old_start}.  */
        public Builder oldStart(long value) {
            Json.put(json, "old_start", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code old_start}. */
        public Builder oldStartNull() {
            json.put("old_start", JSONObject.NULL);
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

        public AnthropicTextEditorCodeExecutionStrReplaceResult build() {

            Json.require(json, "lines");

            Json.require(json, "new_lines");

            Json.require(json, "new_start");

            Json.require(json, "old_lines");

            Json.require(json, "old_start");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
