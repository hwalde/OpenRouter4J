package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Function tool definition
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ToolSearchOutputItemToolsItemObject extends JsonValue {

    private ToolSearchOutputItemToolsItemObject(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ToolSearchOutputItemToolsItemObject of(Object raw) {
        return raw == null ? null : new ToolSearchOutputItemToolsItemObject(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "function") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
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
     *
     *
     * @return JSON field {@code parameters}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> parameters() {
        return getMap("parameters", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code strict}, {@code null} (a list or map: empty) when absent
     */
    public Boolean strict() {
        return get("strict", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code allowed_callers}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedCallers() {
        return getList("allowed_callers", Json.list(Json::string));
    }

    /**
     * Lets the model keep working after calling this tool instead of waiting for its output. The tool is still executed by the client; return the result in a later request as a `function_call_output` with the original `call_id`. Only honored by providers whose Responses API supports async tools; ignored elsewhere.
     *
     * @return JSON field {@code async}, {@code null} (a list or map: empty) when absent
     */
    public Boolean async() {
        return get("async", Json::bool);
    }

    /**
     * Withhold this tool from the model until `openrouter:tool_search` finds it. Where the request declares no search tool, OpenRouter may add `openrouter:tool_search` to serve the flag, and otherwise sends the tool in full. A request that declares the search tool itself must keep at least one tool non-deferred.
     *
     * @return JSON field {@code defer_loading}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deferLoading() {
        return get("defer_loading", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code output_schema}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> outputSchema() {
        return getMap("output_schema", Json.map(Json::any));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "function");
        }

        /** Sets {@code description}.  */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code description}. */
        public Builder descriptionNull() {
            json.put("description", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(Map<String, Object> value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(org.json.JSONObject value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Adds one entry to {@code parameters}.  */
        public Builder addParameter(String key, Object value) {
            Json.entry(json, "parameters", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code parameters}. */
        public Builder parametersNull() {
            json.put("parameters", JSONObject.NULL);
            return this;
        }

        /** Sets {@code strict}.  */
        public Builder strict(Boolean value) {
            Json.put(json, "strict", value);
            return this;
        }

        /** Sets {@code strict}.  */
        public Builder strict(boolean value) {
            Json.put(json, "strict", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code strict}. */
        public Builder strictNull() {
            json.put("strict", JSONObject.NULL);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code allowed_callers}.  */
        public Builder allowedCallers(List<String> value) {
            Json.put(json, "allowed_callers", value);
            return this;
        }

        /** Sets {@code allowed_callers}.  */
        public Builder allowedCallers(String... values) {
            Json.put(json, "allowed_callers", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_callers}.  */
        public Builder addAllowedCaller(String value) {
            Json.add(json, "allowed_callers", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_callers}. */
        public Builder allowedCallersNull() {
            json.put("allowed_callers", JSONObject.NULL);
            return this;
        }

        /** Sets {@code async}. Lets the model keep working after calling this tool instead of waiting for its output. The tool is still executed by the client; return the result in a later request as a `function_call_output` with the original `call_id`. Only honored by providers whose Responses API supports async tools; ignored elsewhere. */
        public Builder async(Boolean value) {
            Json.put(json, "async", value);
            return this;
        }

        /** Sets {@code async}. Lets the model keep working after calling this tool instead of waiting for its output. The tool is still executed by the client; return the result in a later request as a `function_call_output` with the original `call_id`. Only honored by providers whose Responses API supports async tools; ignored elsewhere. */
        public Builder async(boolean value) {
            Json.put(json, "async", value);
            return this;
        }

        /** Sets {@code defer_loading}. Withhold this tool from the model until `openrouter:tool_search` finds it. Where the request declares no search tool, OpenRouter may add `openrouter:tool_search` to serve the flag, and otherwise sends the tool in full. A request that declares the search tool itself must keep at least one tool non-deferred. */
        public Builder deferLoading(Boolean value) {
            Json.put(json, "defer_loading", value);
            return this;
        }

        /** Sets {@code defer_loading}. Withhold this tool from the model until `openrouter:tool_search` finds it. Where the request declares no search tool, OpenRouter may add `openrouter:tool_search` to serve the flag, and otherwise sends the tool in full. A request that declares the search tool itself must keep at least one tool non-deferred. */
        public Builder deferLoading(boolean value) {
            Json.put(json, "defer_loading", value);
            return this;
        }

        /** Sets {@code output_schema}.  */
        public Builder outputSchema(Map<String, Object> value) {
            Json.put(json, "output_schema", value);
            return this;
        }

        /** Sets {@code output_schema}.  */
        public Builder outputSchema(org.json.JSONObject value) {
            Json.put(json, "output_schema", value);
            return this;
        }

        /** Adds one entry to {@code output_schema}.  */
        public Builder addOutputSchema(String key, Object value) {
            Json.entry(json, "output_schema", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code output_schema}. */
        public Builder outputSchemaNull() {
            json.put("output_schema", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ToolSearchOutputItemToolsItemObject build() {

            Json.require(json, "name");

            Json.require(json, "parameters");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
