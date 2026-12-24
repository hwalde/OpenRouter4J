package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A call the model made to a `tool_search` tool declared with `"execution": "client"`. The client runs the search and replays this item with a `tool_search_output` item.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputToolSearchCallItem extends JsonValue {

    private OutputToolSearchCallItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputToolSearchCallItem of(Object raw) {
        return raw == null ? null : new OutputToolSearchCallItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "execution", "client") && Json.is(raw, "type", "tool_search_call") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code arguments}, {@code null} (a list or map: empty) when absent
     */
    public Object arguments() {
        return get("arguments", Json::any);
    }

    /**
     *
     *
     * @return JSON field {@code call_id}, {@code null} (a list or map: empty) when absent
     */
    public String callId() {
        return get("call_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code execution}, {@code null} (a list or map: empty) when absent
     */
    public String execution() {
        return get("execution", Json::string);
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
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public ToolCallStatus status() {
        return get("status", ToolCallStatus::of);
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
            json.put("execution", "client");
            json.put("type", "tool_search_call");
        }

        /** Sets {@code arguments}.  */
        public Builder arguments(Object value) {
            Json.put(json, "arguments", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code arguments}. */
        public Builder argumentsNull() {
            json.put("arguments", JSONObject.NULL);
            return this;
        }

        /** Sets {@code call_id}.  */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code execution}.  */
        public Builder execution(String value) {
            Json.put(json, "execution", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(ToolCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", ToolCallStatus.of(value));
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

        public OutputToolSearchCallItem build() {

            Json.require(json, "call_id");

            Json.require(json, "execution");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
