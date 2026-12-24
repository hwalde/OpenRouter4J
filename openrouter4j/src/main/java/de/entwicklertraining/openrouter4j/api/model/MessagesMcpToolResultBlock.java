package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * MCP tool result block paired with a prior `mcp_tool_use` block for replay.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesMcpToolResultBlock extends JsonValue {

    private MessagesMcpToolResultBlock(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMcpToolResultBlock of(Object raw) {
        return raw == null ? null : new MessagesMcpToolResultBlock(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "mcp_tool_result") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cache_control}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicCacheControlDirective cacheControl() {
        return get("cache_control", AnthropicCacheControlDirective::of);
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public MessagesMcpToolResultBlockContent content() {
        return get("content", MessagesMcpToolResultBlockContent::of);
    }

    /**
     *
     *
     * @return JSON field {@code is_error}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isError() {
        return get("is_error", Json::bool);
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
            json.put("type", "mcp_tool_result");
        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(AnthropicCacheControlDirective value) {
            Json.put(json, "cache_control", value);
            return this;
        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(UnaryOperator<AnthropicCacheControlDirective.Builder> spec) {
            Json.put(json, "cache_control", spec.apply(AnthropicCacheControlDirective.builder()).build());
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(MessagesMcpToolResultBlockContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", MessagesMcpToolResultBlockContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<AnthropicTextBlockParam> value) {
            Json.put(json, "content", MessagesMcpToolResultBlockContent.ofListAnthropicTextBlockParam(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicTextBlockParam... values) {
            Json.put(json, "content", MessagesMcpToolResultBlockContent.ofListAnthropicTextBlockParam(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code is_error}.  */
        public Builder isError(Boolean value) {
            Json.put(json, "is_error", value);
            return this;
        }

        /** Sets {@code is_error}.  */
        public Builder isError(boolean value) {
            Json.put(json, "is_error", value);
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

        public MessagesMcpToolResultBlock build() {

            Json.require(json, "tool_use_id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
