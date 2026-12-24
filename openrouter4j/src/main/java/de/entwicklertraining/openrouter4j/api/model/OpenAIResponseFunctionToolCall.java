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
public final class OpenAIResponseFunctionToolCall extends JsonValue {

    private OpenAIResponseFunctionToolCall(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponseFunctionToolCall of(Object raw) {
        return raw == null ? null : new OpenAIResponseFunctionToolCall(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "function_call") && raw != null;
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
     * EXPERIMENTAL — subject to change without notice. String id that matches the `call_id` of the `openrouter:subagent` server tool call that spawned the subagent. Present on every `function_call` item the subagent projects; absent on ordinary function calls.
     *
     * @return JSON field {@code subagent_id}, {@code null} (a list or map: empty) when absent
     */
    public String subagentId() {
        return get("subagent_id", Json::string);
    }

    /**
     * EXPERIMENTAL — subject to change without notice. The subagent's output items produced on this turn. Treat this as an opaque object; you must replay it in the request so that the subagent can continue execution of the tool with the same context. If a subagent created multiple parallel tool calls, only the first tool call will have this field. The other tool calls will only have `subagent_id`. Present only if the tool call originates from a subagent spawned by the `openrouter:subagent` server tool.
     *
     * @return JSON field {@code subagent_items}, {@code null} (a list or map: empty) when absent
     */
    public List<OpenAIResponseFunctionToolCallSubagentItemsItem> subagentItems() {
        return getList("subagent_items", Json.list(OpenAIResponseFunctionToolCallSubagentItemsItem::of));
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
            json.put("type", "function_call");
        }

        /** Sets {@code arguments}.  */
        public Builder arguments(String value) {
            Json.put(json, "arguments", value);
            return this;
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

        /** Sets {@code subagent_id}. EXPERIMENTAL — subject to change without notice. String id that matches the `call_id` of the `openrouter:subagent` server tool call that spawned the subagent. Present on every `function_call` item the subagent projects; absent on ordinary function calls. */
        public Builder subagentId(String value) {
            Json.put(json, "subagent_id", value);
            return this;
        }

        /** Sets {@code subagent_items}. EXPERIMENTAL — subject to change without notice. The subagent's output items produced on this turn. Treat this as an opaque object; you must replay it in the request so that the subagent can continue execution of the tool with the same context. If a subagent created multiple parallel tool calls, only the first tool call will have this field. The other tool calls will only have `subagent_id`. Present only if the tool call originates from a subagent spawned by the `openrouter:subagent` server tool. */
        public Builder subagentItems(List<OpenAIResponseFunctionToolCallSubagentItemsItem> value) {
            Json.put(json, "subagent_items", value);
            return this;
        }

        /** Sets {@code subagent_items}. EXPERIMENTAL — subject to change without notice. The subagent's output items produced on this turn. Treat this as an opaque object; you must replay it in the request so that the subagent can continue execution of the tool with the same context. If a subagent created multiple parallel tool calls, only the first tool call will have this field. The other tool calls will only have `subagent_id`. Present only if the tool call originates from a subagent spawned by the `openrouter:subagent` server tool. */
        public Builder subagentItems(OpenAIResponseFunctionToolCallSubagentItemsItem... values) {
            Json.put(json, "subagent_items", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code subagent_items}. EXPERIMENTAL — subject to change without notice. The subagent's output items produced on this turn. Treat this as an opaque object; you must replay it in the request so that the subagent can continue execution of the tool with the same context. If a subagent created multiple parallel tool calls, only the first tool call will have this field. The other tool calls will only have `subagent_id`. Present only if the tool call originates from a subagent spawned by the `openrouter:subagent` server tool. */
        public Builder addSubagentItem(OpenAIResponseFunctionToolCallSubagentItemsItem value) {
            Json.add(json, "subagent_items", value);
            return this;
        }

        /** Adds one entry to {@code subagent_items}. EXPERIMENTAL — subject to change without notice. The subagent's output items produced on this turn. Treat this as an opaque object; you must replay it in the request so that the subagent can continue execution of the tool with the same context. If a subagent created multiple parallel tool calls, only the first tool call will have this field. The other tool calls will only have `subagent_id`. Present only if the tool call originates from a subagent spawned by the `openrouter:subagent` server tool. */
        public Builder addSubagentItem(UnaryOperator<OpenAIResponseFunctionToolCallSubagentItemsItem.Builder> spec) {
            Json.add(json, "subagent_items", spec.apply(OpenAIResponseFunctionToolCallSubagentItemsItem.builder()).build());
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

        public OpenAIResponseFunctionToolCall build() {

            Json.require(json, "arguments");

            Json.require(json, "call_id");

            Json.require(json, "name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
