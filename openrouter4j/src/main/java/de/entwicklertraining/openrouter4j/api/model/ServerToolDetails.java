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
        return raw != null;
    }

    /**
     * Every spelling accepted in `tools[].type` for this tool, including the canonical `id`, and what the call surfaces as under each
     *
     * @return JSON field {@code aliases}, or {@code null} when absent
     */
    public List<ServerToolInputName> aliases() {
        return get("aliases", Json.list(ServerToolInputName::of));
    }

    /**
     * The engine a request without `parameters.engine` (or with `engine: "auto"`) runs on; `native` applies where the endpoint runs the tool itself, otherwise `fallback_engine`. A request pinned to a data region skips either engine when its `data_regions` does not list that region. Null for a tool without an engine parameter
     *
     * @return JSON field {@code default_engine}, or {@code null} when absent
     */
    public String defaultEngine() {
        return get("default_engine", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code docs_url}, or {@code null} when absent
     */
    public String docsUrl() {
        return get("docs_url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code engines}, or {@code null} when absent
     */
    public List<ServerToolEngine> engines() {
        return get("engines", Json.list(ServerToolEngine::of));
    }

    /**
     * The engine an unpinned request runs on when `default_engine` is `native` and the endpoint does not run the tool itself; null when there is no fallback
     *
     * @return JSON field {@code fallback_engine}, or {@code null} when absent
     */
    public String fallbackEngine() {
        return get("fallback_engine", Json::string);
    }

    /**
     * Canonical `openrouter:*` name; the stable `tools[].type` on every API format in `supported_api_formats`
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * JSON Schema of the arguments the model emits when calling the tool
     *
     * @return JSON field {@code input_schema}, or {@code null} when absent
     */
    public Map<String, Object> inputSchema() {
        return get("input_schema", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code name}, or {@code null} when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code native_support}, or {@code null} when absent
     */
    public ServerToolDetailsNativeSupport nativeSupport() {
        return get("native_support", ServerToolDetailsNativeSupport::of);
    }

    /**
     * JSON Schema of the result returned to the model; null when undeclared
     *
     * @return JSON field {@code output_schema}, or {@code null} when absent
     */
    public Map<String, Object> outputSchema() {
        return get("output_schema", Json.map(Json::any));
    }

    /**
     * JSON Schema for the caller-side `tools[].parameters` object
     *
     * @return JSON field {@code parameters_schema}, or {@code null} when absent
     */
    public Map<String, Object> parametersSchema() {
        return get("parameters_schema", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code status}, or {@code null} when absent
     */
    public String status() {
        return get("status", Json::string);
    }

    /**
     * One sentence for cards and search results; never sent to a model
     *
     * @return JSON field {@code summary}, or {@code null} when absent
     */
    public String summary() {
        return get("summary", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code supported_api_formats}, or {@code null} when absent
     */
    public List<String> supportedApiFormats() {
        return get("supported_api_formats", Json.list(Json::string));
    }

    /**
     * The description sent upstream as the function tool description
     *
     * @return JSON field {@code tool_description}, or {@code null} when absent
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

            return of(json);
        }
    }
}
