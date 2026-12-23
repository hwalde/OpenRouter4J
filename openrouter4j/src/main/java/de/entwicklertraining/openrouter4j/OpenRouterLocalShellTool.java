package de.entwicklertraining.openrouter4j;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Typed implementation of the OpenAI Codex {@code local_shell} tool accepted by
 * the Responses request's {@code tools} array (schema
 * {@code CodexLocalShellTool}).
 * <p>
 * Emitted as the bare single-key object {@code {"type": "local_shell"}} (plus
 * any verbatim escape-hatch options configured via
 * {@link Builder#option(String, Object)}). Pass it to
 * {@code OpenRouterResponsesRequest.Builder#addTool(JSONObject)} via
 * {@link #toJson()}.
 * <p>
 * <strong>Responses-only.</strong> The published schema declares
 * {@code CodexLocalShellTool} on the Responses {@code tools} union only - the
 * chat-completions {@code tools} union does not accept it. Like
 * {@link OpenRouterCustomTool} and {@link OpenRouterNamespaceTool}, this class
 * deliberately does not implement {@link OpenRouterServerTool}, so it cannot be
 * sent through the chat builder's {@code serverTools(...)} by accident.
 * <p>
 * <strong>Hosted execution (legacy Codex shape):</strong> per OpenRouter's
 * shell server-tool documentation, {@code {"type": "local_shell"}} is the
 * legacy Codex shell shape alongside {@link OpenRouterNativeShellTool}
 * ({@code "shell"}). On OpenAI models it runs on OpenAI's hosted shell, and on
 * other models OpenRouter routes it to its sandbox automatically, emitting
 * {@code shell_call} items; OpenRouter's shell tool has no client-side
 * execution mode. For explicit sandbox configuration ({@code engine},
 * {@code environment}, {@code file_ids}) or Anthropic Messages support, prefer
 * {@link OpenRouterShellServerTool} ({@code "openrouter:shell"}).
 *
 * @see OpenRouterNativeShellTool
 * @see OpenRouterShellServerTool
 * @see <a href="https://openrouter.ai/docs/guides/features/server-tools/shell">Shell server tool</a>
 */
public final class OpenRouterLocalShellTool {

    /** The tool discriminator emitted as {@code tools[].type}. */
    public static final String TOOL_TYPE = "local_shell";

    private final Map<String, Object> extraOptions;

    private OpenRouterLocalShellTool(Builder builder) {
        this.extraOptions = new LinkedHashMap<>(builder.extraOptions);
    }

    /**
     * Creates a bare {@code {"type": "local_shell"}} tool.
     *
     * @return the local shell tool
     */
    public static OpenRouterLocalShellTool of() {
        return builder().build();
    }

    /**
     * Creates a new builder for {@link OpenRouterLocalShellTool}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the tool discriminator {@code "local_shell"}.
     *
     * @return {@link #TOOL_TYPE}
     */
    public String type() {
        return TOOL_TYPE;
    }

    /**
     * Returns the JSON object emitted into the Responses {@code tools} array:
     * {@code {"type": "local_shell"}} plus any verbatim escape-hatch options.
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
     * Builder for {@link OpenRouterLocalShellTool}. Carries a verbatim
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
         * Builds the {@link OpenRouterLocalShellTool}.
         *
         * @return the built tool
         */
        public OpenRouterLocalShellTool build() {
            return new OpenRouterLocalShellTool(this);
        }
    }
}
