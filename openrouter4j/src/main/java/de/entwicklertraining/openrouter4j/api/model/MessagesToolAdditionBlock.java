package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Adds a tool mid-conversation without invalidating the prompt cache: either a previously deferred tool (declared in `tools` with `defer_loading: true`, referenced by name) or a full inline `tool_definition`. Only valid in `role: "system"` messages. Not supported on Claude Sonnet 5 or models older than Claude Opus 4.8.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesToolAdditionBlock extends JsonValue {

    private MessagesToolAdditionBlock(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesToolAdditionBlock of(Object raw) {
        return raw == null ? null : new MessagesToolAdditionBlock(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "tool_addition") && raw != null;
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
     * @return JSON field {@code tool}, {@code null} (a list or map: empty) when absent
     */
    public MessagesToolAdditionBlockTool tool() {
        return get("tool", MessagesToolAdditionBlockTool::of);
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
            json.put("type", "tool_addition");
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

        /** Sets {@code tool}.  */
        public Builder tool(MessagesToolAdditionBlockTool value) {
            Json.put(json, "tool", value);
            return this;
        }

        /** Sets {@code tool}.  */
        public Builder tool(MessagesToolAdditionBlockToolToolReference value) {
            Json.put(json, "tool", MessagesToolAdditionBlockTool.of(value));
            return this;
        }

        /** Sets {@code tool}.  */
        public Builder tool(MessagesToolAdditionBlockToolMcpToolReference value) {
            Json.put(json, "tool", MessagesToolAdditionBlockTool.of(value));
            return this;
        }

        /** Sets {@code tool}.  */
        public Builder tool(MessagesToolAdditionBlockToolMcpToolsetReference value) {
            Json.put(json, "tool", MessagesToolAdditionBlockTool.of(value));
            return this;
        }

        /** Sets {@code tool}.  */
        public Builder tool(MessagesToolAdditionBlockToolToolDefinition value) {
            Json.put(json, "tool", MessagesToolAdditionBlockTool.of(value));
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

        public MessagesToolAdditionBlock build() {

            Json.require(json, "tool");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
