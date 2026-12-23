package de.entwicklertraining.openrouter4j;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Typed implementation of the OpenAI-native bare {@code shell} tool accepted by
 * the Responses request's {@code tools} array (schema {@code ShellServerTool}).
 * <p>
 * Emitted as the bare single-key object {@code {"type": "shell"}} (plus any
 * verbatim escape-hatch options configured via
 * {@link Builder#option(String, Object)}). Pass it to
 * {@code OpenRouterResponsesRequest.Builder#addTool(JSONObject)} via
 * {@link #toJson()}.
 * <p>
 * <strong>Distinct from {@link OpenRouterShellServerTool}:</strong>
 * {@link OpenRouterShellServerTool} emits OpenRouter's namespaced
 * {@code {"type": "openrouter:shell", "parameters": {...}}} form with sandbox
 * {@code engine}, {@code environment} and {@code file_ids} configuration and
 * works across the Responses and Anthropic Messages APIs (requesting it on
 * Chat Completions returns HTTP 400). Prefer
 * {@link OpenRouterShellServerTool} when you need sandbox configuration or
 * Messages API support; use this class when you need the bare OpenAI-native
 * {@code {"type": "shell"}} wire shape on Responses. Commands run server-side
 * in a hosted shell (OpenAI's hosted shell on OpenAI models, or OpenRouter's
 * sandbox on other models) and emit {@code shell_call} /
 * {@code shell_call_output} items; there is no client-side execution mode.
 * <p>
 * <strong>Responses-only.</strong> The published schema declares
 * {@code ShellServerTool} on the Responses {@code tools} union only - the
 * chat-completions {@code tools} union does not accept it. Like
 * {@link OpenRouterCustomTool} and {@link OpenRouterNamespaceTool}, this class
 * deliberately does not implement {@link OpenRouterServerTool}, so it cannot be
 * sent through the chat builder's {@code serverTools(...)} by accident.
 *
 * @see OpenRouterShellServerTool
 * @see OpenRouterLocalShellTool
 * @see <a href="https://openrouter.ai/docs/guides/features/server-tools/shell">Shell server tool</a>
 */
public final class OpenRouterNativeShellTool {

    /** The tool discriminator emitted as {@code tools[].type}. */
    public static final String TOOL_TYPE = "shell";

    private final Map<String, Object> extraOptions;

    private OpenRouterNativeShellTool(Builder builder) {
        this.extraOptions = new LinkedHashMap<>(builder.extraOptions);
    }

    /**
     * Creates a bare {@code {"type": "shell"}} tool.
     *
     * @return the native shell tool
     */
    public static OpenRouterNativeShellTool of() {
        return builder().build();
    }

    /**
     * Creates a new builder for {@link OpenRouterNativeShellTool}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the tool discriminator {@code "shell"}.
     *
     * @return {@link #TOOL_TYPE}
     */
    public String type() {
        return TOOL_TYPE;
    }

    /**
     * Returns the JSON object emitted into the Responses {@code tools} array:
     * {@code {"type": "shell"}} plus any verbatim escape-hatch options.
     *
     * @return a fresh JSON object
     */
    public JSONObject toJson() {
        JSONObject tool = new JSONObject();
        tool.put("type", TOOL_TYPE);
        for (Map.Entry<String, Object> entry : extraOptions.entrySet()) {
            tool.put(entry.getKey(), copyValue(entry.getValue()));
        }
        return tool;
    }

    private static Object copyValue(Object value) {
        if (value == null) {
            return JSONObject.NULL;
        }
        if (value instanceof JSONObject obj) {
            return new JSONObject(obj.toString());
        }
        if (value instanceof JSONArray arr) {
            return new JSONArray(arr.toString());
        }
        return value;
    }

    /**
     * Builder for {@link OpenRouterNativeShellTool}. Carries a verbatim
     * {@link #option(String, Object)} escape hatch for future keys.
     */
    public static final class Builder {

        private final Map<String, Object> extraOptions = new LinkedHashMap<>();

        private Builder() {
        }

        /**
         * Adds a top-level entry verbatim - escape hatch for future keys.
         * Rejects {@code null}, blank keys and {@code "type"}.
         * {@link JSONObject} and {@link JSONArray} values are stored as
         * detached copies; {@code null} values are emitted as JSON
         * {@code null}.
         *
         * @param key   the top-level JSON key
         * @param value the value to emit
         * @return this builder
         */
        public Builder option(String key, Object value) {
            if (key == null || key.isBlank()) {
                throw new IllegalArgumentException("option key must not be null or blank");
            }
            if ("type".equals(key)) {
                throw new IllegalArgumentException("option key \"type\" is reserved");
            }
            extraOptions.put(key, value == null ? null : copyValue(value));
            return this;
        }

        /**
         * Builds the {@link OpenRouterNativeShellTool}.
         *
         * @return the built tool
         */
        public OpenRouterNativeShellTool build() {
            return new OpenRouterNativeShellTool(this);
        }
    }
}
