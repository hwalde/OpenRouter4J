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
public final class MessagesMessageParamContentListItemWebSearchToolResult extends JsonValue {

    private MessagesMessageParamContentListItemWebSearchToolResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentListItemWebSearchToolResult of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentListItemWebSearchToolResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "web_search_tool_result") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cache_control}, or {@code null} when absent
     */
    public AnthropicCacheControlDirective cacheControl() {
        return get("cache_control", AnthropicCacheControlDirective::of);
    }

    /**
     *
     *
     * @return JSON field {@code content}, or {@code null} when absent
     */
    public MessagesMessageParamContentListItemWebSearchToolResultContent content() {
        return get("content", MessagesMessageParamContentListItemWebSearchToolResultContent::of);
    }

    /**
     *
     *
     * @return JSON field {@code tool_use_id}, or {@code null} when absent
     */
    public String toolUseId() {
        return get("tool_use_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, or {@code null} when absent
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
        public Builder content(MessagesMessageParamContentListItemWebSearchToolResultContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<AnthropicWebSearchResultBlockParam> value) {
            Json.put(json, "content", MessagesMessageParamContentListItemWebSearchToolResultContent.ofListAnthropicWebSearchResultBlockParam(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicWebSearchResultBlockParam... values) {
            Json.put(json, "content", MessagesMessageParamContentListItemWebSearchToolResultContent.ofListAnthropicWebSearchResultBlockParam(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(MessagesMessageParamContentListItemWebSearchToolResultContentWebSearchToolResultError value) {
            Json.put(json, "content", MessagesMessageParamContentListItemWebSearchToolResultContent.of(value));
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

        public MessagesMessageParamContentListItemWebSearchToolResult build() {

            Json.require(json, "content");

            Json.require(json, "tool_use_id");

            Json.require(json, "type");

            return of(json);
        }
    }
}
