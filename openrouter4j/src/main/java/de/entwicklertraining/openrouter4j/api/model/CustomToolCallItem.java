package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A call to a custom (freeform-grammar) tool created by the model — distinct from `function_call`. Used for tools like Codex CLI's `apply_patch` whose payload is opaque text rather than JSON arguments.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CustomToolCallItem extends JsonValue {

    private CustomToolCallItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CustomToolCallItem of(Object raw) {
        return raw == null ? null : new CustomToolCallItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "custom_tool_call") && raw != null;
    }

    /**
     * True when the model called a tool declared with `async: true` and may continue its turn before the output is returned. Return the result in a later request as a `function_call_output` with this `call_id`.
     *
     * @return JSON field {@code async}, {@code null} (a list or map: empty) when absent
     */
    public Boolean async() {
        return get("async", Json::bool);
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
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code input}, {@code null} (a list or map: empty) when absent
     */
    public String input() {
        return get("input", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Namespace qualifier for tools registered as part of a namespace tool group (e.g. an MCP server)
     *
     * @return JSON field {@code namespace}, {@code null} (a list or map: empty) when absent
     */
    public String namespace() {
        return get("namespace", Json::string);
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
            json.put("type", "custom_tool_call");
        }

        /** Sets {@code async}. True when the model called a tool declared with `async: true` and may continue its turn before the output is returned. Return the result in a later request as a `function_call_output` with this `call_id`. */
        public Builder async(Boolean value) {
            Json.put(json, "async", value);
            return this;
        }

        /** Sets {@code async}. True when the model called a tool declared with `async: true` and may continue its turn before the output is returned. Return the result in a later request as a `function_call_output` with this `call_id`. */
        public Builder async(boolean value) {
            Json.put(json, "async", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code async}. */
        public Builder asyncNull() {
            json.put("async", JSONObject.NULL);
            return this;
        }

        /** Sets {@code call_id}.  */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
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

        /** Sets {@code input}.  */
        public Builder input(String value) {
            Json.put(json, "input", value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code namespace}. Namespace qualifier for tools registered as part of a namespace tool group (e.g. an MCP server) */
        public Builder namespace(String value) {
            Json.put(json, "namespace", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code namespace}. */
        public Builder namespaceNull() {
            json.put("namespace", JSONObject.NULL);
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

        /** Sends an explicit JSON {@code null} for {@code status}. */
        public Builder statusNull() {
            json.put("status", JSONObject.NULL);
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

        public CustomToolCallItem build() {

            Json.require(json, "call_id");

            Json.require(json, "input");

            Json.require(json, "name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
