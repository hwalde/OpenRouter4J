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
public final class AnthropicWebSearchToolResult extends JsonValue {

    private AnthropicWebSearchToolResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicWebSearchToolResult of(Object raw) {
        return raw == null ? null : new AnthropicWebSearchToolResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "web_search_tool_result") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code caller}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicCaller caller() {
        return get("caller", AnthropicCaller::of);
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicWebSearchToolResultContent content() {
        return get("content", AnthropicWebSearchToolResultContent::of);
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
            json.put("type", "web_search_tool_result");
        }

        /** Sets {@code caller}.  */
        public Builder caller(AnthropicCaller value) {
            Json.put(json, "caller", value);
            return this;
        }

        /** Sets {@code caller}.  */
        public Builder caller(AnthropicDirectCaller value) {
            Json.put(json, "caller", AnthropicCaller.of(value));
            return this;
        }

        /** Sets {@code caller}.  */
        public Builder caller(AnthropicCodeExecution20250825Caller value) {
            Json.put(json, "caller", AnthropicCaller.of(value));
            return this;
        }

        /** Sets {@code caller}.  */
        public Builder caller(AnthropicCodeExecution20260120Caller value) {
            Json.put(json, "caller", AnthropicCaller.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicWebSearchToolResultContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<AnthropicWebSearchResult> value) {
            Json.put(json, "content", AnthropicWebSearchToolResultContent.ofListAnthropicWebSearchResult(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicWebSearchResult... values) {
            Json.put(json, "content", AnthropicWebSearchToolResultContent.ofListAnthropicWebSearchResult(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicWebSearchToolResultError value) {
            Json.put(json, "content", AnthropicWebSearchToolResultContent.of(value));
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

        public AnthropicWebSearchToolResult build() {

            Json.require(json, "caller");

            Json.require(json, "content");

            Json.require(json, "tool_use_id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
