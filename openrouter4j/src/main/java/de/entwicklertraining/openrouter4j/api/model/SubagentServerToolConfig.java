package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Configuration for one openrouter:subagent server tool entry.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SubagentServerToolConfig extends JsonValue {

    private SubagentServerToolConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SubagentServerToolConfig of(Object raw) {
        return raw == null ? null : new SubagentServerToolConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * EXPERIMENTAL — subject to change without notice. When true, the subagent inherits every client function defined in the request's top-level `tools` list. Supported on the Responses API (`/api/v1/responses`) only; other APIs reject it with a `400`.
     *
     * @return JSON field {@code inherit_functions}, {@code null} (a list or map: empty) when absent
     */
    public Boolean inheritFunctions() {
        return get("inherit_functions", Json::bool);
    }

    /**
     * EXPERIMENTAL — subject to change without notice. Names of the top-level function tools that the subagent will inherit. Any tool that matches by name will be copied fully into the tools array of the subagent. When `inherit_functions` is `true`, this list does nothing, because every client function will be inherited by default. Names are trimmed before validation, so a whitespace-only name is rejected with a `400`. Supported on the Responses API (`/api/v1/responses`) only; other APIs reject it with a `400`.
     *
     * @return JSON field {@code inherited_function_names}, {@code null} (a list or map: empty) when absent
     */
    public List<String> inheritedFunctionNames() {
        return getList("inherited_function_names", Json.list(Json::string));
    }

    /**
     * System instructions for the subagent. When omitted, the subagent responds with no system prompt of its own.
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public String instructions() {
        return get("instructions", Json::string);
    }

    /**
     * Maximum number of output tokens (including reasoning) the subagent may produce. When omitted, the provider's default applies.
     *
     * @return JSON field {@code max_completion_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxCompletionTokens() {
        return get("max_completion_tokens", Json::integer);
    }

    /**
     * Maximum number of tool-calling steps the subagent may take during its agentic loop. Capped at 25. Only relevant when the subagent is given tools. Forwarded to the subagent call as `max_tool_calls`.
     *
     * @return JSON field {@code max_tool_calls}, {@code null} (a list or map: empty) when absent
     */
    public Long maxToolCalls() {
        return get("max_tool_calls", Json::integer);
    }

    /**
     * Slug of the model that executes delegated tasks (any OpenRouter model). Typically a smaller, cheaper, faster model than the one delegating. When omitted, the model from the outer API request is used. The subagent tool itself cannot be the subagent model.
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * Optional name for this subagent. The model sees one tool per named subagent (and one default for an unnamed entry). Names must be unique across subagent entries. Letters, digits, spaces, underscores, and dashes; trimmed; 1–64 chars.
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code reasoning}, {@code null} (a list or map: empty) when absent
     */
    public SubagentReasoning reasoning() {
        return get("reasoning", SubagentReasoning::of);
    }

    /**
     * Sampling temperature forwarded to the subagent call. When omitted, the provider's default applies.
     *
     * @return JSON field {@code temperature}, {@code null} (a list or map: empty) when absent
     */
    public Double temperature() {
        return get("temperature", Json::number);
    }

    /**
     * Tools the subagent may use while executing a delegated task. The subagent runs as an agentic sub-agent over these tools, then returns its outcome. Only OpenRouter server tools are supported — function tools are rejected — and the list must not include the subagent tool itself.
     *
     * @return JSON field {@code tools}, {@code null} (a list or map: empty) when absent
     */
    public List<SubagentNestedTool> tools() {
        return getList("tools", Json.list(SubagentNestedTool::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code inherit_functions}. EXPERIMENTAL — subject to change without notice. When true, the subagent inherits every client function defined in the request's top-level `tools` list. Supported on the Responses API (`/api/v1/responses`) only; other APIs reject it with a `400`. */
        public Builder inheritFunctions(Boolean value) {
            Json.put(json, "inherit_functions", value);
            return this;
        }

        /** Sets {@code inherit_functions}. EXPERIMENTAL — subject to change without notice. When true, the subagent inherits every client function defined in the request's top-level `tools` list. Supported on the Responses API (`/api/v1/responses`) only; other APIs reject it with a `400`. */
        public Builder inheritFunctions(boolean value) {
            Json.put(json, "inherit_functions", value);
            return this;
        }

        /** Sets {@code inherited_function_names}. EXPERIMENTAL — subject to change without notice. Names of the top-level function tools that the subagent will inherit. Any tool that matches by name will be copied fully into the tools array of the subagent. When `inherit_functions` is `true`, this list does nothing, because every client function will be inherited by default. Names are trimmed before validation, so a whitespace-only name is rejected with a `400`. Supported on the Responses API (`/api/v1/responses`) only; other APIs reject it with a `400`. */
        public Builder inheritedFunctionNames(List<String> value) {
            Json.put(json, "inherited_function_names", value);
            return this;
        }

        /** Sets {@code inherited_function_names}. EXPERIMENTAL — subject to change without notice. Names of the top-level function tools that the subagent will inherit. Any tool that matches by name will be copied fully into the tools array of the subagent. When `inherit_functions` is `true`, this list does nothing, because every client function will be inherited by default. Names are trimmed before validation, so a whitespace-only name is rejected with a `400`. Supported on the Responses API (`/api/v1/responses`) only; other APIs reject it with a `400`. */
        public Builder inheritedFunctionNames(String... values) {
            Json.put(json, "inherited_function_names", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code inherited_function_names}. EXPERIMENTAL — subject to change without notice. Names of the top-level function tools that the subagent will inherit. Any tool that matches by name will be copied fully into the tools array of the subagent. When `inherit_functions` is `true`, this list does nothing, because every client function will be inherited by default. Names are trimmed before validation, so a whitespace-only name is rejected with a `400`. Supported on the Responses API (`/api/v1/responses`) only; other APIs reject it with a `400`. */
        public Builder addInheritedFunctionName(String value) {
            Json.add(json, "inherited_function_names", value);
            return this;
        }

        /** Sets {@code instructions}. System instructions for the subagent. When omitted, the subagent responds with no system prompt of its own. */
        public Builder instructions(String value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Maximum number of output tokens (including reasoning) the subagent may produce. When omitted, the provider's default applies. */
        public Builder maxCompletionTokens(Long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Maximum number of output tokens (including reasoning) the subagent may produce. When omitted, the provider's default applies. */
        public Builder maxCompletionTokens(long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sets {@code max_tool_calls}. Maximum number of tool-calling steps the subagent may take during its agentic loop. Capped at 25. Only relevant when the subagent is given tools. Forwarded to the subagent call as `max_tool_calls`. */
        public Builder maxToolCalls(Long value) {
            Json.put(json, "max_tool_calls", value);
            return this;
        }

        /** Sets {@code max_tool_calls}. Maximum number of tool-calling steps the subagent may take during its agentic loop. Capped at 25. Only relevant when the subagent is given tools. Forwarded to the subagent call as `max_tool_calls`. */
        public Builder maxToolCalls(long value) {
            Json.put(json, "max_tool_calls", value);
            return this;
        }

        /** Sets {@code model}. Slug of the model that executes delegated tasks (any OpenRouter model). Typically a smaller, cheaper, faster model than the one delegating. When omitted, the model from the outer API request is used. The subagent tool itself cannot be the subagent model. */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code name}. Optional name for this subagent. The model sees one tool per named subagent (and one default for an unnamed entry). Names must be unique across subagent entries. Letters, digits, spaces, underscores, and dashes; trimmed; 1–64 chars. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(SubagentReasoning value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(UnaryOperator<SubagentReasoning.Builder> spec) {
            Json.put(json, "reasoning", spec.apply(SubagentReasoning.builder()).build());
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature forwarded to the subagent call. When omitted, the provider's default applies. */
        public Builder temperature(Double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature forwarded to the subagent call. When omitted, the provider's default applies. */
        public Builder temperature(double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code tools}. Tools the subagent may use while executing a delegated task. The subagent runs as an agentic sub-agent over these tools, then returns its outcome. Only OpenRouter server tools are supported — function tools are rejected — and the list must not include the subagent tool itself. */
        public Builder tools(List<SubagentNestedTool> value) {
            Json.put(json, "tools", value);
            return this;
        }

        /** Sets {@code tools}. Tools the subagent may use while executing a delegated task. The subagent runs as an agentic sub-agent over these tools, then returns its outcome. Only OpenRouter server tools are supported — function tools are rejected — and the list must not include the subagent tool itself. */
        public Builder tools(SubagentNestedTool... values) {
            Json.put(json, "tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tools}. Tools the subagent may use while executing a delegated task. The subagent runs as an agentic sub-agent over these tools, then returns its outcome. Only OpenRouter server tools are supported — function tools are rejected — and the list must not include the subagent tool itself. */
        public Builder addTool(SubagentNestedTool value) {
            Json.add(json, "tools", value);
            return this;
        }

        /** Adds one entry to {@code tools}. Tools the subagent may use while executing a delegated task. The subagent runs as an agentic sub-agent over these tools, then returns its outcome. Only OpenRouter server tools are supported — function tools are rejected — and the list must not include the subagent tool itself. */
        public Builder addTool(UnaryOperator<SubagentNestedTool.Builder> spec) {
            Json.add(json, "tools", spec.apply(SubagentNestedTool.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SubagentServerToolConfig build() {

            return of(Json.copy(json));
        }
    }
}
