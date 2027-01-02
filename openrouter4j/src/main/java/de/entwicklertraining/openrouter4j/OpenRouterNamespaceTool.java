package de.entwicklertraining.openrouter4j;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Typed implementation of the OpenAI Responses {@code namespace} tool (schemas
 * {@code NamespaceTool} and {@code NamespaceFunctionTool}): groups flat
 * function tools ({@link FunctionTool}) and custom/freeform tools
 * ({@link OpenRouterCustomTool}) under a shared namespace in the Responses API
 * {@code tools} array.
 * <p>
 * Emitted as
 * {@code {"type": "namespace", "name": ..., "description": ..., "tools": [...]}}
 * - all four top-level properties are required by the {@code NamespaceTool}
 * schema and enforced loudly at {@link Builder#build()}. Pass it to
 * {@link de.entwicklertraining.openrouter4j.responses.OpenRouterResponsesRequest.Builder#addTool(JSONObject)}
 * via {@link #toJson()}.
 * <p>
 * <strong>Responses-only.</strong> The published OpenAPI specification declares
 * {@code NamespaceTool} on the Responses request's {@code tools} union only -
 * the Chat Completions {@code tools} union does not accept it. Like
 * {@link OpenRouterCustomTool}, this class deliberately does not implement
 * {@link OpenRouterServerTool}, so it cannot be passed to the chat builder's
 * {@code serverTools(...)} by accident.
 * <p>
 * <strong>Traps:</strong>
 * <ul>
 *   <li><b>Flat child tool shape (no {@code function} wrapper):</b> each
 *       function child inside {@code tools[]} is a flat
 *       {@code NamespaceFunctionTool}
 *       ({@code {"type": "function", "name": ..., "description": ..., "parameters": ...}}),
 *       <em>not</em> the chat-completions nested
 *       {@code {"type": "function", "function": {...}}} shape emitted by
 *       {@link OpenRouterToolDefinition#toJson()}. Use {@link FunctionTool}
 *       (or {@link FunctionTool#from(OpenRouterToolDefinition)}, which unwraps
 *       the chat definition into the flat shape and omits chat-only
 *       {@code cache_control}) rather than passing
 *       {@code OpenRouterToolDefinition.toJson()} into {@link Builder#addToolRaw(JSONObject)}.</li>
 *   <li><b>{@code async} child tools:</b> setting {@code async(true)} on a
 *       {@link FunctionTool} or {@link OpenRouterCustomTool} lets the model
 *       keep working after calling the tool instead of waiting for its output.
 *       The tool is still executed by the client; return its result in a
 *       <em>later</em> Responses request as a {@code function_call_output}
 *       item carrying the original {@code call_id}. Async tools are honored
 *       only by providers whose Responses API supports them and ignored
 *       elsewhere.</li>
 *   <li><b>Required fields:</b> {@code type}, {@code name}, {@code description}
 *       and a non-empty {@code tools} array are all required on
 *       {@code NamespaceTool}; {@link Builder#build()} rejects a missing or
 *       blank {@code description} or an empty {@code tools} list loudly (unless
 *       supplied via the {@link Builder#option(String, Object)} escape hatch).</li>
 * </ul>
 *
 * @see FunctionTool
 * @see OpenRouterCustomTool
 * @see <a href="https://openrouter.ai/docs/api_reference/responses/tool-calling">Responses API tool calling</a>
 */
public final class OpenRouterNamespaceTool {

    /** The tool discriminator emitted as {@code tools[].type}. */
    public static final String TOOL_TYPE = "namespace";

    private final String name;
    private final String description;
    private final List<JSONObject> tools;
    private final Map<String, Object> extraOptions;

    private OpenRouterNamespaceTool(Builder builder) {
        this.name = builder.name;
        this.description = builder.description;
        this.tools = copyJsonList(builder.tools);
        this.extraOptions = copyExtraOptions(builder.extraOptions);
    }

    private static List<JSONObject> copyJsonList(List<JSONObject> source) {
        List<JSONObject> copy = new ArrayList<>(source.size());
        for (JSONObject item : source) {
            copy.add(new JSONObject(item.toString()));
        }
        return List.copyOf(copy);
    }

    private static Map<String, Object> copyExtraOptions(Map<String, Object> source) {
        Map<String, Object> copy = new LinkedHashMap<>();
        for (Map.Entry<String, Object> entry : source.entrySet()) {
            Object v = entry.getValue();
            if (v instanceof JSONObject jo) {
                copy.put(entry.getKey(), new JSONObject(jo.toString()));
            } else if (v instanceof JSONArray ja) {
                copy.put(entry.getKey(), new JSONArray(ja.toString()));
            } else {
                copy.put(entry.getKey(), v);
            }
        }
        return copy;
    }

    /**
     * Creates a new builder for a {@code namespace} tool with the given
     * required {@code name}.
     *
     * @param name the namespace name (must not be {@code null} or blank)
     * @return a new builder
     */
    public static Builder builder(String name) {
        return new Builder(name);
    }

    /**
     * Creates a new builder for a {@code namespace} tool with the given
     * required {@code name} and {@code description}.
     *
     * @param name        the namespace name (must not be {@code null} or blank)
     * @param description what the namespace group is for (may be set or updated
     *                    later via {@link Builder#description(String)})
     * @return a new builder
     */
    public static Builder builder(String name, String description) {
        return new Builder(name).description(description);
    }

    /**
     * Returns the tool discriminator {@code "namespace"} ({@code tools[].type}).
     *
     * @return {@code "namespace"}
     */
    public String type() {
        return TOOL_TYPE;
    }

    /**
     * Returns the namespace {@code name}.
     *
     * @return the namespace name
     */
    public String name() {
        return name;
    }

    /**
     * Returns the configured namespace {@code description}, or {@code null}
     * when supplied solely through {@link Builder#option(String, Object)}.
     *
     * @return the namespace description, or {@code null}
     */
    public String description() {
        return description;
    }

    /**
     * Returns the configured child tools as an immutable list of detached
     * {@link JSONObject} copies (empty only when {@code "tools"} was supplied
     * via {@link Builder#option(String, Object)}).
     *
     * @return the child tool objects (never {@code null})
     */
    public List<JSONObject> tools() {
        return copyJsonList(tools);
    }

    /**
     * Serializes this namespace tool to the JSON object emitted into the
     * Responses {@code tools} array:
     * {@code {"type": "namespace", "name": ..., "description": ..., "tools": [...]}}
     * plus any verbatim {@link Builder#option(String, Object)} entries.
     *
     * @return the JSON representation
     */
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("type", TOOL_TYPE);
        json.put("name", name);
        if (description != null) {
            json.put("description", description);
        }
        if (!tools.isEmpty()) {
            JSONArray arr = new JSONArray();
            for (JSONObject t : tools) {
                arr.put(new JSONObject(t.toString()));
            }
            json.put("tools", arr);
        }
        for (Map.Entry<String, Object> entry : extraOptions.entrySet()) {
            Object v = entry.getValue();
            if (v == null) {
                json.put(entry.getKey(), JSONObject.NULL);
            } else if (v instanceof JSONObject jo) {
                json.put(entry.getKey(), new JSONObject(jo.toString()));
            } else if (v instanceof JSONArray ja) {
                json.put(entry.getKey(), new JSONArray(ja.toString()));
            } else {
                json.put(entry.getKey(), v);
            }
        }
        return json;
    }

    /**
     * Typed implementation of a flat function tool grouped inside an
     * {@link OpenRouterNamespaceTool} (schema {@code NamespaceFunctionTool}).
     * <p>
     * Emitted as {@code {"type": "function", "name": ...}} with optional top-level
     * {@code description}, {@code parameters}, {@code strict}, {@code async},
     * {@code defer_loading}, {@code allowed_callers} and {@code output_schema}
     * fields - flat at the top level of the child object (unlike the
     * chat-completions {@link OpenRouterToolDefinition}, which nests its fields
     * inside a {@code "function"} wrapper).
     */
    public static final class FunctionTool {

        /** The child tool discriminator emitted as {@code tools[].tools[].type}. */
        public static final String TOOL_TYPE = "function";

        private final String name;
        private final String description;
        private final JSONObject parameters;
        private final Boolean strict;
        private final Boolean async;
        private final Boolean deferLoading;
        private final List<String> allowedCallers;
        private final JSONObject outputSchema;
        private final Map<String, Object> extraOptions;

        private FunctionTool(Builder builder) {
            this.name = builder.name;
            this.description = builder.description;
            this.parameters = builder.parameters == null
                    ? null
                    : new JSONObject(builder.parameters.toString());
            this.strict = builder.strict;
            this.async = builder.async;
            this.deferLoading = builder.deferLoading;
            this.allowedCallers = builder.allowedCallers == null
                    ? null
                    : List.copyOf(builder.allowedCallers);
            this.outputSchema = builder.outputSchema == null
                    ? null
                    : new JSONObject(builder.outputSchema.toString());
            this.extraOptions = copyExtraOptions(builder.extraOptions);
        }

        /**
         * Creates a new builder for a flat namespace function tool with the
         * given required {@code name}.
         *
         * @param name the function name (must not be {@code null} or blank)
         * @return a new builder
         */
        public static Builder builder(String name) {
            return new Builder(name);
        }

        /**
         * Creates a minimal flat namespace function tool with only the required
         * {@code type: "function"} and {@code name}.
         *
         * @param name the function name (must not be {@code null} or blank)
         * @return the built function tool
         */
        public static FunctionTool of(String name) {
            return builder(name).build();
        }

        /**
         * Creates a flat namespace function tool with {@code name}, optional
         * {@code description} and optional JSON-schema {@code parameters}.
         *
         * @param name        the function name (must not be {@code null} or blank)
         * @param description what the function does (may be {@code null})
         * @param parameters  the JSON-schema parameters object (may be {@code null})
         * @return the built function tool
         */
        public static FunctionTool of(String name, String description, JSONObject parameters) {
            return builder(name)
                    .description(description)
                    .parameters(parameters)
                    .build();
        }

        /**
         * Adapts an existing {@link OpenRouterToolDefinition} into a flat
         * {@link FunctionTool} by copying its {@code name}, {@code description},
         * {@code parameters}, {@code strict} and {@code deferLoading} fields
         * without the chat-completions {@code "function"} wrapper.
         * <p>
         * Trap: {@code OpenRouterToolDefinition}'s callback and chat-level
         * {@code cache_control} breakpoint have no counterpart in
         * {@code NamespaceFunctionTool} and are not copied.
         *
         * @param definition the tool definition to adapt (must not be {@code null})
         * @return the flat namespace function tool
         */
        public static FunctionTool from(OpenRouterToolDefinition definition) {
            if (definition == null) {
                throw new IllegalArgumentException("definition must not be null");
            }
            return builder(definition.name())
                    .description(definition.description())
                    .parameters(definition.parameters())
                    .strict(definition.strict())
                    .deferLoading(definition.deferLoading())
                    .build();
        }

        /**
         * Returns the child tool discriminator {@code "function"}.
         *
         * @return {@code "function"}
         */
        public String type() {
            return TOOL_TYPE;
        }

        /**
         * Returns the required function {@code name}.
         *
         * @return the function name
         */
        public String name() {
            return name;
        }

        /**
         * Returns the configured {@code description}, or {@code null} when unset.
         *
         * @return the description, or {@code null}
         */
        public String description() {
            return description;
        }

        /**
         * Returns a detached copy of the configured {@code parameters} JSON
         * schema object, or {@code null} when unset.
         *
         * @return the parameters schema, or {@code null}
         */
        public JSONObject parameters() {
            return parameters == null ? null : new JSONObject(parameters.toString());
        }

        /**
         * Returns the configured {@code strict} flag, or {@code null} when unset.
         *
         * @return the strict flag, or {@code null}
         */
        public Boolean strict() {
            return strict;
        }

        /**
         * Returns the configured {@code async} flag, or {@code null} when unset.
         *
         * @return the async flag, or {@code null}
         */
        public Boolean async() {
            return async;
        }

        /**
         * Returns the configured {@code defer_loading} flag, or {@code null} when unset.
         *
         * @return the defer_loading flag, or {@code null}
         */
        public Boolean deferLoading() {
            return deferLoading;
        }

        /**
         * Returns the configured {@code allowed_callers} list (immutable),
         * empty when unset (never {@code null}).
         *
         * @return the allowed callers, or an empty list when unset
         */
        public List<String> allowedCallers() {
            return allowedCallers == null ? List.of() : allowedCallers;
        }

        /**
         * Returns a detached copy of the configured {@code output_schema} JSON
         * object, or {@code null} when unset.
         *
         * @return the output schema, or {@code null}
         */
        public JSONObject outputSchema() {
            return outputSchema == null ? null : new JSONObject(outputSchema.toString());
        }

        /**
         * Serializes this function tool as a flat {@code NamespaceFunctionTool}
         * JSON object: {@code {"type": "function", "name": ...}} plus the
         * explicitly configured optional fields and verbatim escape-hatch
         * options.
         *
         * @return the JSON object
         */
        public JSONObject toJson() {
            JSONObject json = new JSONObject();
            json.put("type", TOOL_TYPE);
            json.put("name", name);
            if (description != null) {
                json.put("description", description);
            }
            if (parameters != null) {
                json.put("parameters", new JSONObject(parameters.toString()));
            }
            if (strict != null) {
                json.put("strict", strict);
            }
            if (async != null) {
                json.put("async", async);
            }
            if (deferLoading != null) {
                json.put("defer_loading", deferLoading);
            }
            if (allowedCallers != null && !allowedCallers.isEmpty()) {
                json.put("allowed_callers", new JSONArray(allowedCallers));
            }
            if (outputSchema != null) {
                json.put("output_schema", new JSONObject(outputSchema.toString()));
            }
            for (Map.Entry<String, Object> entry : extraOptions.entrySet()) {
                Object v = entry.getValue();
                if (v == null) {
                    json.put(entry.getKey(), JSONObject.NULL);
                } else if (v instanceof JSONObject jo) {
                    json.put(entry.getKey(), new JSONObject(jo.toString()));
                } else if (v instanceof JSONArray ja) {
                    json.put(entry.getKey(), new JSONArray(ja.toString()));
                } else {
                    json.put(entry.getKey(), v);
                }
            }
            return json;
        }

        /**
         * Builder for {@link FunctionTool} (schema {@code NamespaceFunctionTool}).
         * Only explicitly configured optional fields are emitted.
         */
        public static final class Builder {

            private final String name;
            private String description;
            private JSONObject parameters;
            private Boolean strict;
            private Boolean async;
            private Boolean deferLoading;
            private List<String> allowedCallers;
            private JSONObject outputSchema;
            private final Map<String, Object> extraOptions = new LinkedHashMap<>();

            private Builder(String name) {
                if (name == null || name.isBlank()) {
                    throw new IllegalArgumentException("name must not be null or blank");
                }
                this.name = name;
            }

            /**
             * Sets {@code description}: what the function tool does. Emitted
             * only when set; {@code null} unsets the field.
             *
             * @param description the function description, or {@code null} to unset
             * @return this builder
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * Sets {@code parameters}: the JSON Schema object describing the
             * function's input parameters. Stored as a detached copy so caller
             * mutation before or after {@link #build()} cannot alter the tool;
             * {@code null} unsets the field.
             *
             * @param parameters the JSON Schema object, or {@code null} to unset
             * @return this builder
             */
            public Builder parameters(JSONObject parameters) {
                this.parameters = parameters == null ? null : new JSONObject(parameters.toString());
                return this;
            }

            /**
             * Sets {@code strict}: whether the model's arguments must adhere
             * strictly to {@code parameters}. {@code false} is a set option and
             * is emitted; {@code null} unsets the field. On Claude models
             * OpenRouter removes {@code strict} without an error unless the request
             * also sends {@code anthropicBeta("structured-outputs-2025-11-13")}.
             * With that header Claude also requires
             * {@code additionalProperties: false} in {@code parameters} and answers
             * 400 without it.
             *
             * @param strict {@code true}, {@code false}, or {@code null} to unset
             * @return this builder
             */
            public Builder strict(Boolean strict) {
                this.strict = strict;
                return this;
            }

            /**
             * Sets {@code async}: lets the model keep working after calling this
             * tool instead of waiting for its output. {@code false} is a set
             * option and is emitted; {@code null} unsets the field.
             * <p>
             * Trap: the tool is still executed by the client; return the result
             * in a later request as a {@code function_call_output} item with the
             * original {@code call_id}. Only honored by providers whose
             * Responses API supports async tools; ignored elsewhere.
             *
             * @param async {@code true}, {@code false}, or {@code null} to unset
             * @return this builder
             */
            public Builder async(Boolean async) {
                this.async = async;
                return this;
            }

            /**
             * Sets {@code defer_loading}: whether this function tool is withheld
             * from the model until discovered via tool search. {@code false} is
             * a set option and is emitted; {@code null} unsets the field.
             *
             * @param deferLoading {@code true}, {@code false}, or {@code null} to unset
             * @return this builder
             */
            public Builder deferLoading(Boolean deferLoading) {
                this.deferLoading = deferLoading;
                return this;
            }

            /**
             * Sets {@code allowed_callers} (replaces any previously configured
             * callers; {@code null} or an empty array clears and omits the key).
             * <p>
             * Documented values (the schema marks this enum open with
             * {@code x-speakeasy-unknown-values: allow}, so unknown spellings
             * pass through verbatim): {@code "direct"}, {@code "programmatic"}.
             * Null or blank entries are rejected loudly.
             * <p>
             * Note: a bare {@code allowedCallers(null)} is ambiguous between the
             * varargs and {@link #allowedCallers(List)} overloads at compile
             * time; use {@code allowedCallers((List<String>) null)},
             * {@code allowedCallers((String[]) null)}, or no-arg
             * {@code allowedCallers()} to clear.
             *
             * @param callers the allowed caller kinds, or empty / {@code null} to clear
             * @return this builder
             */
            public Builder allowedCallers(String... callers) {
                if (callers == null || callers.length == 0) {
                    this.allowedCallers = null;
                    return this;
                }
                return allowedCallers(Arrays.asList(callers));
            }

            /**
             * List-based overload of {@link #allowedCallers(String...)};
             * replaces any previously configured callers ({@code null} or an
             * empty list clears and omits the key). Null or blank entries are
             * rejected loudly.
             *
             * @param callers the allowed caller kinds, or {@code null} / empty to clear
             * @return this builder
             */
            public Builder allowedCallers(List<String> callers) {
                if (callers == null || callers.isEmpty()) {
                    this.allowedCallers = null;
                    return this;
                }
                List<String> copy = new ArrayList<>(callers.size());
                for (String caller : callers) {
                    if (caller == null || caller.isBlank()) {
                        throw new IllegalArgumentException(
                                "allowed_callers entries must not be null or blank");
                    }
                    copy.add(caller);
                }
                this.allowedCallers = copy;
                return this;
            }

            /**
             * Appends one caller kind to {@code allowed_callers} (documented
             * values: {@code "direct"}, {@code "programmatic"}; unknown
             * spellings pass through verbatim).
             *
             * @param caller the caller kind to append (must not be {@code null} or blank)
             * @return this builder
             */
            public Builder addAllowedCaller(String caller) {
                if (caller == null || caller.isBlank()) {
                    throw new IllegalArgumentException(
                            "allowed_callers entry must not be null or blank");
                }
                if (this.allowedCallers == null) {
                    this.allowedCallers = new ArrayList<>();
                }
                this.allowedCallers.add(caller);
                return this;
            }

            /**
             * Sets {@code output_schema}: JSON Schema object describing the
             * tool's structured output. Stored as a detached copy so caller
             * mutation before or after {@link #build()} cannot alter the tool;
             * {@code null} unsets the field.
             *
             * @param outputSchema the output JSON Schema object, or {@code null} to unset
             * @return this builder
             */
            public Builder outputSchema(JSONObject outputSchema) {
                this.outputSchema = outputSchema == null
                        ? null
                        : new JSONObject(outputSchema.toString());
                return this;
            }

            /**
             * Adds a field to the child function tool verbatim - escape hatch
             * for keys this library does not type yet. Rejects {@code null},
             * {@code "type"} and {@code "name"} loudly; stores
             * {@link JSONObject} and {@link JSONArray} values as detached
             * copies; {@code null} values are emitted as JSON {@code null}.
             *
             * @param key   the field name (must not be {@code null}, {@code "type"} or {@code "name"})
             * @param value the field value
             * @return this builder
             */
            public Builder option(String key, Object value) {
                if (key == null) {
                    throw new IllegalArgumentException("option key must not be null");
                }
                if ("type".equals(key) || "name".equals(key)) {
                    throw new IllegalArgumentException(
                            "The '" + key + "' field is set from the constructor/typed API and must not be set via option()");
                }
                if (value instanceof JSONObject jo) {
                    this.extraOptions.put(key, new JSONObject(jo.toString()));
                } else if (value instanceof JSONArray ja) {
                    this.extraOptions.put(key, new JSONArray(ja.toString()));
                } else {
                    this.extraOptions.put(key, value);
                }
                return this;
            }

            /**
             * Builds the flat {@link FunctionTool}.
             *
             * @return the built function tool
             */
            public FunctionTool build() {
                return new FunctionTool(this);
            }
        }
    }

    /**
     * Builder for {@link OpenRouterNamespaceTool}. All four top-level schema
     * keys ({@code type}, {@code name}, {@code description}, {@code tools}) are
     * required; {@link #build()} validates loudly that {@code description} is
     * non-blank and {@code tools} is non-empty (unless supplied via
     * {@link #option(String, Object)}).
     */
    public static final class Builder {

        private final String name;
        private String description;
        private final List<JSONObject> tools = new ArrayList<>();
        private final Map<String, Object> extraOptions = new LinkedHashMap<>();

        private Builder(String name) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("name must not be null or blank");
            }
            this.name = name;
        }

        /**
         * Sets {@code description} (required by the {@code NamespaceTool}
         * schema): what the grouped tools in this namespace are for.
         *
         * @param description the namespace description (validated as non-blank
         *                    at {@link #build()})
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Appends a flat {@link FunctionTool} (schema
         * {@code NamespaceFunctionTool}) to {@code tools[]}.
         *
         * @param tool the function tool to append (must not be {@code null})
         * @return this builder
         */
        public Builder addFunctionTool(FunctionTool tool) {
            if (tool == null) {
                throw new IllegalArgumentException("tool must not be null");
            }
            this.tools.add(tool.toJson());
            return this;
        }

        /**
         * Convenience overload: builds and appends a flat {@link FunctionTool}
         * with the given {@code name}, optional {@code description} and
         * optional {@code parameters} schema.
         *
         * @param name        the function name (must not be {@code null} or blank)
         * @param description what the function does (may be {@code null})
         * @param parameters  the JSON-schema parameters object (may be {@code null})
         * @return this builder
         */
        public Builder addFunctionTool(String name, String description, JSONObject parameters) {
            return addFunctionTool(FunctionTool.of(name, description, parameters));
        }

        /**
         * Appends an {@link OpenRouterCustomTool} (schema {@code CustomTool})
         * to {@code tools[]}.
         *
         * @param tool the custom tool to append (must not be {@code null})
         * @return this builder
         */
        public Builder addCustomTool(OpenRouterCustomTool tool) {
            if (tool == null) {
                throw new IllegalArgumentException("tool must not be null");
            }
            this.tools.add(tool.toJson());
            return this;
        }

        /**
         * Appends a verbatim child tool {@link JSONObject} to {@code tools[]} -
         * escape hatch for child tool shapes not covered by
         * {@link #addFunctionTool(FunctionTool)} or
         * {@link #addCustomTool(OpenRouterCustomTool)}. Stored as a detached
         * copy so caller mutation after this call cannot alter the namespace
         * tool.
         *
         * @param tool the raw child tool JSON object (must not be {@code null})
         * @return this builder
         */
        public Builder addToolRaw(JSONObject tool) {
            if (tool == null) {
                throw new IllegalArgumentException("tool must not be null");
            }
            this.tools.add(new JSONObject(tool.toString()));
            return this;
        }

        /**
         * Replaces the entire {@code tools[]} child list with detached copies
         * of the given raw tool objects. Passing {@code null} or an empty list
         * clears previously added child tools (note that {@link #build()}
         * requires at least one child tool unless {@code "tools"} is supplied
         * via {@link #option(String, Object)}).
         *
         * @param tools the child tool objects (no {@code null} elements), or
         *              {@code null} / empty to clear
         * @return this builder
         */
        public Builder toolsRaw(List<JSONObject> tools) {
            this.tools.clear();
            if (tools == null || tools.isEmpty()) {
                return this;
            }
            for (JSONObject item : tools) {
                if (item == null) {
                    throw new IllegalArgumentException("tools entries must not be null");
                }
                this.tools.add(new JSONObject(item.toString()));
            }
            return this;
        }

        /**
         * Adds a top-level field verbatim - escape hatch for keys this library
         * does not type yet. Rejects {@code null}, {@code "type"} and
         * {@code "name"} loudly; stores {@link JSONObject} and
         * {@link JSONArray} values as detached copies; {@code null} values are
         * emitted as JSON {@code null}.
         *
         * @param key   the field name (must not be {@code null}, {@code "type"} or {@code "name"})
         * @param value the field value
         * @return this builder
         */
        public Builder option(String key, Object value) {
            if (key == null) {
                throw new IllegalArgumentException("option key must not be null");
            }
            if ("type".equals(key) || "name".equals(key)) {
                throw new IllegalArgumentException(
                        "The '" + key + "' field is set from the constructor/typed API and must not be set via option()");
            }
            if (value instanceof JSONObject jo) {
                this.extraOptions.put(key, new JSONObject(jo.toString()));
            } else if (value instanceof JSONArray ja) {
                this.extraOptions.put(key, new JSONArray(ja.toString()));
            } else {
                this.extraOptions.put(key, value);
            }
            return this;
        }

        /**
         * Builds the {@link OpenRouterNamespaceTool}.
         *
         * @return the built namespace tool
         * @throws IllegalStateException when {@code description} is missing or
         *                               blank, or when {@code tools} is empty
         */
        public OpenRouterNamespaceTool build() {
            if ((description == null || description.isBlank())
                    && !extraOptions.containsKey("description")) {
                throw new IllegalStateException(
                        "namespace tool requires a non-blank description (use description(...))");
            }
            if (tools.isEmpty() && !extraOptions.containsKey("tools")) {
                throw new IllegalStateException(
                        "namespace tool requires at least one child tool (use addFunctionTool(...), addCustomTool(...) or addToolRaw(...))");
            }
            return new OpenRouterNamespaceTool(this);
        }
    }
}
