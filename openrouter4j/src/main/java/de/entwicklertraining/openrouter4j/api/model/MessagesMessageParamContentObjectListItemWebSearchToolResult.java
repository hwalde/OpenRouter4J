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
public final class MessagesMessageParamContentObjectListItemWebSearchToolResult extends JsonValue {

    private MessagesMessageParamContentObjectListItemWebSearchToolResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMessageParamContentObjectListItemWebSearchToolResult of(Object raw) {
        return raw == null ? null : new MessagesMessageParamContentObjectListItemWebSearchToolResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "web_search_tool_result") && raw != null;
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
    public MessagesMessageParamContentObjectListItemWebSearchToolResultContent content() {
        return get("content", MessagesMessageParamContentObjectListItemWebSearchToolResultContent::of);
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
        public Builder content(MessagesMessageParamContentObjectListItemWebSearchToolResultContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<AnthropicWebSearchResultBlockParam> value) {
            Json.put(json, "content", MessagesMessageParamContentObjectListItemWebSearchToolResultContent.ofListAnthropicWebSearchResultBlockParam(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicWebSearchResultBlockParam... values) {
            Json.put(json, "content", MessagesMessageParamContentObjectListItemWebSearchToolResultContent.ofListAnthropicWebSearchResultBlockParam(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(MessagesMessageParamContentObjectListItemWebSearchToolResultContentWebSearchToolResultError value) {
            Json.put(json, "content", MessagesMessageParamContentObjectListItemWebSearchToolResultContent.of(value));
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

        public MessagesMessageParamContentObjectListItemWebSearchToolResult build() {

            Json.require(json, "content");

            Json.require(json, "tool_use_id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
