package de.entwicklertraining.openrouter4j;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Typed implementation of the OpenAI-native bare {@code apply_patch} tool
 * accepted by the Responses request's {@code tools} array (schema
 * {@code ApplyPatchServerTool}).
 * <p>
 * Emitted as the bare single-key object {@code {"type": "apply_patch"}} (plus
 * any verbatim escape-hatch options configured via
 * {@link Builder#option(String, Object)}). Pass it to
 * {@code OpenRouterResponsesRequest.Builder#addTool(JSONObject)} via
 * {@link #toJson()}.
 * <p>
 * <strong>Distinct from {@link OpenRouterApplyPatchServerTool}:</strong>
 * {@link OpenRouterApplyPatchServerTool} emits OpenRouter's namespaced
 * {@code {"type": "openrouter:apply_patch", "parameters": {...}}} form; use
 * this class when you need the bare OpenAI-native
 * {@code {"type": "apply_patch"}} wire shape on Responses.
 * <p>
 * <strong>Trap: client-executed.</strong> The model answers with an
 * {@code apply_patch_call} output item carrying a V4A diff
 * ({@code create_file} / {@code update_file} / {@code delete_file}). Your code
 * must apply the patch and send back an {@code apply_patch_call_output} input
 * item ({@code status} {@code "completed"} or {@code "failed"}, optional
 * {@code output} log) with the same {@code call_id} on the next turn via
 * {@code OpenRouterInputItem.raw(...)}, because there is no typed factory.
 * Nothing is edited for you server-side.
 * <p>
 * <strong>Responses-only.</strong> The published schema declares
 * {@code ApplyPatchServerTool} on the Responses {@code tools} union only - the
 * chat-completions {@code tools} union does not accept it. Like
 * {@link OpenRouterCustomTool} and {@link OpenRouterNamespaceTool}, this class
 * deliberately does not implement {@link OpenRouterServerTool}, so it cannot be
 * sent through the chat builder's {@code serverTools(...)} by accident.
 *
 * @see OpenRouterApplyPatchServerTool
 * @see <a href="https://openrouter.ai/docs/guides/features/server-tools/apply-patch">Apply patch server tool</a>
 */
public final class OpenRouterNativeApplyPatchTool {

    /** The tool discriminator emitted as {@code tools[].type}. */
    public static final String TOOL_TYPE = "apply_patch";

    private final Map<String, Object> extraOptions;

    private OpenRouterNativeApplyPatchTool(Builder builder) {
        this.extraOptions = new LinkedHashMap<>(builder.extraOptions);
    }

    /**
     * Creates a bare {@code {"type": "apply_patch"}} tool.
     *
     * @return the native apply_patch tool
     */
    public static OpenRouterNativeApplyPatchTool of() {
        return builder().build();
    }

    /**
     * Creates a new builder for {@link OpenRouterNativeApplyPatchTool}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the tool discriminator {@code "apply_patch"}.
     *
     * @return {@link #TOOL_TYPE}
     */
    public String type() {
        return TOOL_TYPE;
    }

    /**
     * Returns the JSON object emitted into the Responses {@code tools} array:
     * {@code {"type": "apply_patch"}} plus any verbatim escape-hatch options.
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
     * Builder for {@link OpenRouterNativeApplyPatchTool}. Carries a verbatim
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
         * Builds the {@link OpenRouterNativeApplyPatchTool}.
         *
         * @return the built tool
         */
        public OpenRouterNativeApplyPatchTool build() {
            return new OpenRouterNativeApplyPatchTool(this);
        }
    }
}
