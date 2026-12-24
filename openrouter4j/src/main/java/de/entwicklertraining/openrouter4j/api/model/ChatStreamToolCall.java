package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Tool call delta for streaming responses
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatStreamToolCall extends JsonValue {

    private ChatStreamToolCall(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatStreamToolCall of(Object raw) {
        return raw == null ? null : new ChatStreamToolCall(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "index") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code function}, {@code null} (a list or map: empty) when absent
     */
    public ChatStreamToolCallFunction function() {
        return get("function", ChatStreamToolCallFunction::of);
    }

    /**
     * Tool call identifier
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Tool call index in the array
     *
     * @return JSON field {@code index}, {@code null} (a list or map: empty) when absent
     */
    public Long index() {
        return get("index", Json::integer);
    }

    /**
     * Tool call type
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
        }

        /** Sets {@code function}.  */
        public Builder function(ChatStreamToolCallFunction value) {
            Json.put(json, "function", value);
            return this;
        }

        /** Sets {@code function}.  */
        public Builder function(UnaryOperator<ChatStreamToolCallFunction.Builder> spec) {
            Json.put(json, "function", spec.apply(ChatStreamToolCallFunction.builder()).build());
            return this;
        }

        /** Sets {@code id}. Tool call identifier */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code index}. Tool call index in the array */
        public Builder index(Long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code index}. Tool call index in the array */
        public Builder index(long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code type}. Tool call type */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatStreamToolCall build() {

            Json.require(json, "index");

            return of(Json.copy(json));
        }
    }
}
