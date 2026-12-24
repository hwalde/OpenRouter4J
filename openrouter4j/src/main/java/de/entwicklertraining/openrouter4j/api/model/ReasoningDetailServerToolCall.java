package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Record of an OpenRouter server-tool invocation (e.g. openrouter:fusion), carried in reasoning_details so a prior tool call can be rehydrated into a later turn of the same conversation.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ReasoningDetailServerToolCall extends JsonValue {

    private ReasoningDetailServerToolCall(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ReasoningDetailServerToolCall of(Object raw) {
        return raw == null ? null : new ReasoningDetailServerToolCall(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "reasoning.server_tool_call") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code arguments}, {@code null} (a list or map: empty) when absent
     */
    public String arguments() {
        return get("arguments", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    @Deprecated
    public String format() {
        return get("format", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code index}, {@code null} (a list or map: empty) when absent
     */
    public Long index() {
        return get("index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code result}, {@code null} (a list or map: empty) when absent
     */
    public String result() {
        return get("result", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tool_call_id}, {@code null} (a list or map: empty) when absent
     */
    public String toolCallId() {
        return get("tool_call_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code tool_name}, {@code null} (a list or map: empty) when absent
     */
    public String toolName() {
        return get("tool_name", Json::string);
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
            json.put("type", "reasoning.server_tool_call");
        }

        /** Sets {@code arguments}.  */
        public Builder arguments(String value) {
            Json.put(json, "arguments", value);
            return this;
        }

        /** Sets {@code format}.  */
        @Deprecated
        public Builder format(String value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code format}. */
        public Builder formatNull() {
            json.put("format", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code id}. */
        public Builder idNull() {
            json.put("id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code index}.  */
        public Builder index(Long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code index}.  */
        public Builder index(long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code result}.  */
        public Builder result(String value) {
            Json.put(json, "result", value);
            return this;
        }

        /** Sets {@code tool_call_id}.  */
        public Builder toolCallId(String value) {
            Json.put(json, "tool_call_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code tool_call_id}. */
        public Builder toolCallIdNull() {
            json.put("tool_call_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code tool_name}.  */
        public Builder toolName(String value) {
            Json.put(json, "tool_name", value);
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

        public ReasoningDetailServerToolCall build() {

            Json.require(json, "arguments");

            Json.require(json, "result");

            Json.require(json, "tool_name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
