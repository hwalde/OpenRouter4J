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
public final class MessagesToolAdditionBlockToolToolDefinition extends JsonValue {

    private MessagesToolAdditionBlockToolToolDefinition(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesToolAdditionBlockToolToolDefinition of(Object raw) {
        return raw == null ? null : new MessagesToolAdditionBlockToolToolDefinition(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "tool_definition") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code definition}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicToolUnion definition() {
        return get("definition", AnthropicToolUnion::of);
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
            json.put("type", "tool_definition");
        }

        /** Sets {@code definition}.  */
        public Builder definition(AnthropicToolUnion value) {
            Json.put(json, "definition", value);
            return this;
        }

        /** Sets {@code definition}.  */
        public Builder definition(AnthropicToolUnionCustom value) {
            Json.put(json, "definition", AnthropicToolUnion.of(value));
            return this;
        }

        /** Sets {@code definition}.  */
        public Builder definition(AnthropicToolUnionBash20250124 value) {
            Json.put(json, "definition", AnthropicToolUnion.of(value));
            return this;
        }

        /** Sets {@code definition}.  */
        public Builder definition(AnthropicToolUnionTextEditor20250124 value) {
            Json.put(json, "definition", AnthropicToolUnion.of(value));
            return this;
        }

        /** Sets {@code definition}.  */
        public Builder definition(AnthropicToolUnionWebSearch20250305 value) {
            Json.put(json, "definition", AnthropicToolUnion.of(value));
            return this;
        }

        /** Sets {@code definition}.  */
        public Builder definition(AnthropicToolUnionWebSearch20260209 value) {
            Json.put(json, "definition", AnthropicToolUnion.of(value));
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

        public MessagesToolAdditionBlockToolToolDefinition build() {

            Json.require(json, "definition");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
