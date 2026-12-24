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
public final class ServerToolDetails extends JsonValue {

    private ServerToolDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ServerToolDetails of(Object raw) {
        return raw == null ? null : new ServerToolDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "aliases") && Json.has(raw, "default_engine") && Json.has(raw, "docs_url") && Json.has(raw, "engines") && Json.has(raw, "fallback_engine") && Json.has(raw, "id") && Json.has(raw, "input_schema") && Json.has(raw, "name") && Json.has(raw, "native_support") && Json.has(raw, "output_schema") && Json.has(raw, "parameters_schema") && Json.has(raw, "status") && Json.has(raw, "summary") && Json.has(raw, "supported_api_formats") && Json.has(raw, "tool_description") && raw != null;
    }

    /**
     * Every spelling accepted in `tools[].type` for this tool, including the canonical `id`, and what the call surfaces as under each
     *
     * @return JSON field {@code aliases}, {@code null} (a list or map: empty) when absent
     */
    public List<ServerToolInputName> aliases() {
        return getList("aliases", Json.list(ServerToolInputName::of));
    }

    /**
     * The engine a request without `parameters.engine` (or with `engine: "auto"`) runs on; `native` applies where the endpoint runs the tool itself, otherwise `fallback_engine`. A request pinned to a data region skips either engine when its `data_regions` does not list that region. Null for a tool without an engine parameter
     *
     * @return JSON field {@code default_engine}, {@code null} (a list or map: empty) when absent
     */
    public String defaultEngine() {
        return get("default_engine", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code docs_url}, {@code null} (a list or map: empty) when absent
     */
    public String docsUrl() {
        return get("docs_url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code engines}, {@code null} (a list or map: empty) when absent
     */
    public List<ServerToolEngine> engines() {
        return getList("engines", Json.list(ServerToolEngine::of));
    }

    /**
     * The engine an unpinned request runs on when `default_engine` is `native` and the endpoint does not run the tool itself; null when there is no fallback
     *
     * @return JSON field {@code fallback_engine}, {@code null} (a list or map: empty) when absent
     */
    public String fallbackEngine() {
        return get("fallback_engine", Json::string);
    }

    /**
     * Canonical `openrouter:*` name; the stable `tools[].type` on every API format in `supported_api_formats`
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * JSON Schema of the arguments the model emits when calling the tool
     *
     * @return JSON field {@code input_schema}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> inputSchema() {
        return getMap("input_schema", Json.map(Json::any));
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
     * @return JSON field {@code native_support}, {@code null} (a list or map: empty) when absent
     */
    public ServerToolDetailsNativeSupport nativeSupport() {
        return get("native_support", ServerToolDetailsNativeSupport::of);
    }

    /**
     * JSON Schema of the result returned to the model; null when undeclared
     *
     * @return JSON field {@code output_schema}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> outputSchema() {
        return getMap("output_schema", Json.map(Json::any));
    }

    /**
     * JSON Schema for the caller-side `tools[].parameters` object
     *
     * @return JSON field {@code parameters_schema}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> parametersSchema() {
        return getMap("parameters_schema", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
    }

    /**
     * One sentence for cards and search results; never sent to a model
     *
     * @return JSON field {@code summary}, {@code null} (a list or map: empty) when absent
     */
    public String summary() {
        return get("summary", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code supported_api_formats}, {@code null} (a list or map: empty) when absent
     */
    public List<String> supportedApiFormats() {
        return getList("supported_api_formats", Json.list(Json::string));
    }

    /**
     * The description sent upstream as the function tool description
     *
     * @return JSON field {@code tool_description}, {@code null} (a list or map: empty) when absent
     */
    public String toolDescription() {
        return get("tool_description", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code aliases}. Every spelling accepted in `tools[].type` for this tool, including the canonical `id`, and what the call surfaces as under each */
        public Builder aliases(List<ServerToolInputName> value) {
            Json.put(json, "aliases", value);
            return this;
        }

        /** Sets {@code aliases}. Every spelling accepted in `tools[].type` for this tool, including the canonical `id`, and what the call surfaces as under each */
        public Builder aliases(ServerToolInputName... values) {
            Json.put(json, "aliases", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code aliases}. Every spelling accepted in `tools[].type` for this tool, including the canonical `id`, and what the call surfaces as under each */
        public Builder addAliase(ServerToolInputName value) {
            Json.add(json, "aliases", value);
            return this;
        }

        /** Adds one entry to {@code aliases}. Every spelling accepted in `tools[].type` for this tool, including the canonical `id`, and what the call surfaces as under each */
        public Builder addAliase(UnaryOperator<ServerToolInputName.Builder> spec) {
            Json.add(json, "aliases", spec.apply(ServerToolInputName.builder()).build());
            return this;
        }

        /** Sets {@code default_engine}. The engine a request without `parameters.engine` (or with `engine: "auto"`) runs on; `native` applies where the endpoint runs the tool itself, otherwise `fallback_engine`. A request pinned to a data region skips either engine when its `data_regions` does not list that region. Null for a tool without an engine parameter */
        public Builder defaultEngine(String value) {
            Json.put(json, "default_engine", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code default_engine}. */
        public Builder defaultEngineNull() {
            json.put("default_engine", JSONObject.NULL);
            return this;
        }

        /** Sets {@code docs_url}.  */
        public Builder docsUrl(String value) {
            Json.put(json, "docs_url", value);
            return this;
        }

        /** Sets {@code engines}.  */
        public Builder engines(List<ServerToolEngine> value) {
            Json.put(json, "engines", value);
            return this;
        }

        /** Sets {@code engines}.  */
        public Builder engines(ServerToolEngine... values) {
            Json.put(json, "engines", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code engines}.  */
        public Builder addEngine(ServerToolEngine value) {
            Json.add(json, "engines", value);
            return this;
        }

        /** Adds one entry to {@code engines}.  */
        public Builder addEngine(UnaryOperator<ServerToolEngine.Builder> spec) {
            Json.add(json, "engines", spec.apply(ServerToolEngine.builder()).build());
            return this;
        }

        /** Sets {@code fallback_engine}. The engine an unpinned request runs on when `default_engine` is `native` and the endpoint does not run the tool itself; null when there is no fallback */
        public Builder fallbackEngine(String value) {
            Json.put(json, "fallback_engine", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code fallback_engine}. */
        public Builder fallbackEngineNull() {
            json.put("fallback_engine", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. Canonical `openrouter:*` name; the stable `tools[].type` on every API format in `supported_api_formats` */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code input_schema}. JSON Schema of the arguments the model emits when calling the tool */
        public Builder inputSchema(Map<String, Object> value) {
            Json.put(json, "input_schema", value);
            return this;
        }

        /** Sets {@code input_schema}. JSON Schema of the arguments the model emits when calling the tool */
        public Builder inputSchema(org.json.JSONObject value) {
            Json.put(json, "input_schema", value);
            return this;
        }

        /** Adds one entry to {@code input_schema}. JSON Schema of the arguments the model emits when calling the tool */
        public Builder addInputSchema(String key, Object value) {
            Json.entry(json, "input_schema", key, value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code native_support}.  */
        public Builder nativeSupport(ServerToolDetailsNativeSupport value) {
            Json.put(json, "native_support", value);
            return this;
        }

        /** Sets {@code native_support}.  */
        public Builder nativeSupport(UnaryOperator<ServerToolDetailsNativeSupport.Builder> spec) {
            Json.put(json, "native_support", spec.apply(ServerToolDetailsNativeSupport.builder()).build());
            return this;
        }

        /** Sets {@code output_schema}. JSON Schema of the result returned to the model; null when undeclared */
        public Builder outputSchema(Map<String, Object> value) {
            Json.put(json, "output_schema", value);
            return this;
        }

        /** Sets {@code output_schema}. JSON Schema of the result returned to the model; null when undeclared */
        public Builder outputSchema(org.json.JSONObject value) {
            Json.put(json, "output_schema", value);
            return this;
        }

        /** Adds one entry to {@code output_schema}. JSON Schema of the result returned to the model; null when undeclared */
        public Builder addOutputSchema(String key, Object value) {
            Json.entry(json, "output_schema", key, value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code output_schema}. */
        public Builder outputSchemaNull() {
            json.put("output_schema", JSONObject.NULL);
            return this;
        }

        /** Sets {@code parameters_schema}. JSON Schema for the caller-side `tools[].parameters` object */
        public Builder parametersSchema(Map<String, Object> value) {
            Json.put(json, "parameters_schema", value);
            return this;
        }

        /** Sets {@code parameters_schema}. JSON Schema for the caller-side `tools[].parameters` object */
        public Builder parametersSchema(org.json.JSONObject value) {
            Json.put(json, "parameters_schema", value);
            return this;
        }

        /** Adds one entry to {@code parameters_schema}. JSON Schema for the caller-side `tools[].parameters` object */
        public Builder addParametersSchema(String key, Object value) {
            Json.entry(json, "parameters_schema", key, value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code summary}. One sentence for cards and search results; never sent to a model */
        public Builder summary(String value) {
            Json.put(json, "summary", value);
            return this;
        }

        /** Sets {@code supported_api_formats}.  */
        public Builder supportedApiFormats(List<String> value) {
            Json.put(json, "supported_api_formats", value);
            return this;
        }

        /** Sets {@code supported_api_formats}.  */
        public Builder supportedApiFormats(String... values) {
            Json.put(json, "supported_api_formats", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code supported_api_formats}.  */
        public Builder addSupportedApiFormat(String value) {
            Json.add(json, "supported_api_formats", value);
            return this;
        }

        /** Sets {@code tool_description}. The description sent upstream as the function tool description */
        public Builder toolDescription(String value) {
            Json.put(json, "tool_description", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ServerToolDetails build() {

            Json.require(json, "aliases");

            Json.require(json, "default_engine");

            Json.require(json, "docs_url");

            Json.require(json, "engines");

            Json.require(json, "fallback_engine");

            Json.require(json, "id");

            Json.require(json, "input_schema");

            Json.require(json, "name");

            Json.require(json, "native_support");

            Json.require(json, "output_schema");

            Json.require(json, "parameters_schema");

            Json.require(json, "status");

            Json.require(json, "summary");

            Json.require(json, "supported_api_formats");

            Json.require(json, "tool_description");

            return of(Json.copy(json));
        }
    }
}
