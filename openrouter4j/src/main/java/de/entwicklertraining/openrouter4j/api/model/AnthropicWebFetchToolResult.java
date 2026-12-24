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
public final class AnthropicWebFetchToolResult extends JsonValue {

    private AnthropicWebFetchToolResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicWebFetchToolResult of(Object raw) {
        return raw == null ? null : new AnthropicWebFetchToolResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "web_fetch_tool_result") && raw != null;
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
    public AnthropicWebFetchContent content() {
        return get("content", AnthropicWebFetchContent::of);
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
            json.put("type", "web_fetch_tool_result");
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
        public Builder content(AnthropicWebFetchContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicWebFetchToolResultError value) {
            Json.put(json, "content", AnthropicWebFetchContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicWebFetchBlock value) {
            Json.put(json, "content", AnthropicWebFetchContent.of(value));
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

        public AnthropicWebFetchToolResult build() {

            Json.require(json, "caller");

            Json.require(json, "content");

            Json.require(json, "tool_use_id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
