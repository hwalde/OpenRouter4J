package de.entwicklertraining.openrouter4j;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * Typed implementation of the OpenAI-native flat {@code image_generation} tool
 * accepted by the Responses request's {@code tools} array (schema
 * {@code ImageGenerationServerTool}).
 * <p>
 * Emitted as {@code {"type": "image_generation"}} plus only the explicitly
 * configured flat top-level fields ({@code background},
 * {@code input_fidelity}, {@code input_image_mask}, {@code model},
 * {@code moderation}, {@code output_compression}, {@code output_format},
 * {@code partial_images}, {@code quality}, {@code size}) and any verbatim
 * escape-hatch options - there is no {@code parameters} wrapper. Pass it to
 * {@code OpenRouterResponsesRequest.Builder#addTool(JSONObject)} via
 * {@link #toJson()}.
 * <p>
 * <strong>Distinct from {@link OpenRouterImageGenerationServerTool}:</strong>
 * {@link OpenRouterImageGenerationServerTool} emits OpenRouter's namespaced
 * {@code {"type": "openrouter:image_generation", "parameters": {...}}} form,
 * which works across Chat Completions and Responses and lets OpenRouter route
 * image generation across providers. Prefer
 * {@link OpenRouterImageGenerationServerTool} when you want portable
 * OpenRouter-managed routing or Chat Completions support; use this class when
 * you need OpenAI's flat {@code image_generation} wire shape on Responses. The
 * generated image arrives on the response as an {@code image_generation_call}
 * output item.
 * <p>
 * <strong>Responses-only.</strong> The published schema declares
 * {@code ImageGenerationServerTool} on the Responses {@code tools} union only -
 * the chat-completions {@code tools} union does not accept it. Like
 * {@link OpenRouterCustomTool} and {@link OpenRouterNamespaceTool}, this class
 * deliberately does not implement {@link OpenRouterServerTool}, so it cannot be
 * sent through the chat builder's {@code serverTools(...)} by accident.
 * <p>
 * <strong>Open enums and tri-state {@code input_fidelity}:</strong> every
 * enum-like string field ({@code background}, {@code input_fidelity},
 * {@code moderation}, {@code output_format}, {@code quality}) is marked
 * {@code x-speakeasy-unknown-values: allow} in the OpenAPI schema, so documented
 * and unknown spellings pass through verbatim. Because {@code input_fidelity}
 * is declared nullable ({@code string | null}), it is tri-state: unset by
 * default (omitted; {@link Builder#inputFidelity(String) inputFidelity(null)}
 * also unsets it), a string value via {@link Builder#inputFidelity(String)}, or
 * an explicit JSON {@code null} via {@link Builder#inputFidelityExplicitNull()}.
 *
 * @see OpenRouterImageGenerationServerTool
 * @see <a href="https://openrouter.ai/docs/guides/features/server-tools/image-generation">Image generation server tool</a>
 */
public final class OpenRouterNativeImageGenerationTool {

    /** The tool discriminator emitted as {@code tools[].type}. */
    public static final String TOOL_TYPE = "image_generation";

    private static final Set<String> RESERVED_OPTION_KEYS = Set.of(
            "type",
            "background",
            "input_fidelity",
            "input_image_mask",
            "model",
            "moderation",
            "output_compression",
            "output_format",
            "partial_images",
            "quality",
            "size");

    private final String background;
    private final String inputFidelity;
    private final boolean inputFidelityExplicitNull;
    private final JSONObject inputImageMask;
    private final String model;
    private final String moderation;
    private final Integer outputCompression;
    private final String outputFormat;
    private final Integer partialImages;
    private final String quality;
    private final String size;
    private final Map<String, Object> extraOptions;

    private OpenRouterNativeImageGenerationTool(Builder builder) {
        this.background = builder.background;
        this.inputFidelity = builder.inputFidelity;
        this.inputFidelityExplicitNull = builder.inputFidelityExplicitNull;
        this.inputImageMask = builder.inputImageMask == null
                ? null : new JSONObject(builder.inputImageMask.toString());
        this.model = builder.model;
        this.moderation = builder.moderation;
        this.outputCompression = builder.outputCompression;
        this.outputFormat = builder.outputFormat;
        this.partialImages = builder.partialImages;
        this.quality = builder.quality;
        this.size = builder.size;
        this.extraOptions = new LinkedHashMap<>(builder.extraOptions);
    }

    /**
     * Creates a bare {@code {"type": "image_generation"}} tool with no optional
     * fields set.
     *
     * @return the native image generation tool
     */
    public static OpenRouterNativeImageGenerationTool of() {
        return builder().build();
    }

    /**
     * Creates a new builder for {@link OpenRouterNativeImageGenerationTool}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Returns the tool discriminator {@code "image_generation"}.
     *
     * @return {@link #TOOL_TYPE}
     */
    public String type() {
        return TOOL_TYPE;
    }

    /** @return the configured {@code background} ({@code "transparent"}, {@code "opaque"}, {@code "auto"}), or {@code null} when unset */
    public String background() {
        return background;
    }

    /**
     * @return the configured {@code input_fidelity} string ({@code "high"} or
     *         {@code "low"}), or {@code null} when unset or explicitly set to
     *         JSON {@code null} (check {@link #isInputFidelityExplicitNull()})
     */
    public String inputFidelity() {
        return inputFidelity;
    }

    /**
     * @return {@code true} when {@code input_fidelity} will be emitted as an
     *         explicit JSON {@code null}, {@code false} when unset or set to a
     *         string value
     */
    public boolean isInputFidelityExplicitNull() {
        return inputFidelityExplicitNull;
    }

    /**
     * @return a detached copy of the configured {@code input_image_mask} object
     *         ({@code file_id} / {@code image_url}), or {@code null} when unset
     */
    public JSONObject inputImageMask() {
        return inputImageMask == null ? null : new JSONObject(inputImageMask.toString());
    }

    /** @return the configured {@code model}, or {@code null} when unset */
    public String model() {
        return model;
    }

    /** @return the configured {@code moderation} ({@code "auto"} or {@code "low"}), or {@code null} when unset */
    public String moderation() {
        return moderation;
    }

    /** @return the configured {@code output_compression} integer, or {@code null} when unset */
    public Integer outputCompression() {
        return outputCompression;
    }

    /** @return the configured {@code output_format} ({@code "png"}, {@code "webp"}, {@code "jpeg"}), or {@code null} when unset */
    public String outputFormat() {
        return outputFormat;
    }

    /** @return the configured {@code partial_images} integer, or {@code null} when unset */
    public Integer partialImages() {
        return partialImages;
    }

    /** @return the configured {@code quality} ({@code "low"}, {@code "medium"}, {@code "high"}, {@code "auto"}), or {@code null} when unset */
    public String quality() {
        return quality;
    }

    /** @return the configured {@code size}, or {@code null} when unset */
    public String size() {
        return size;
    }

    /**
     * Returns the JSON object emitted into the Responses {@code tools} array:
     * {@code {"type": "image_generation"}} plus only the explicitly configured
     * flat top-level fields and verbatim escape-hatch options.
     *
     * @return a fresh JSON object
     */
    public JSONObject toJson() {
        JSONObject tool = new JSONObject();
        tool.put("type", TOOL_TYPE);
        if (background != null) {
            tool.put("background", background);
        }
        if (inputFidelityExplicitNull) {
            tool.put("input_fidelity", JSONObject.NULL);
        } else if (inputFidelity != null) {
            tool.put("input_fidelity", inputFidelity);
        }
        if (inputImageMask != null) {
            tool.put("input_image_mask", new JSONObject(inputImageMask.toString()));
        }
        if (model != null) {
            tool.put("model", model);
        }
        if (moderation != null) {
            tool.put("moderation", moderation);
        }
        if (outputCompression != null) {
            tool.put("output_compression", outputCompression);
        }
        if (outputFormat != null) {
            tool.put("output_format", outputFormat);
        }
        if (partialImages != null) {
            tool.put("partial_images", partialImages);
        }
        if (quality != null) {
            tool.put("quality", quality);
        }
        if (size != null) {
            tool.put("size", size);
        }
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
     * Builder for {@link OpenRouterNativeImageGenerationTool}. Only explicitly
     * configured fields are emitted; passing {@code null} to any setter unsets
     * that field.
     */
    public static final class Builder {

        private String background;
        private String inputFidelity;
        private boolean inputFidelityExplicitNull;
        private JSONObject inputImageMask;
        private String model;
        private String moderation;
        private Integer outputCompression;
        private String outputFormat;
        private Integer partialImages;
        private String quality;
        private String size;
        private final Map<String, Object> extraOptions = new LinkedHashMap<>();

        private Builder() {
        }

        /**
         * Sets the flat JSON field {@code background}. Documented values:
         * {@code "transparent"}, {@code "opaque"}, {@code "auto"} (unknown
         * spellings pass through verbatim). Passing {@code null} unsets and
         * omits the key.
         *
         * @param background the background setting, or {@code null} to unset
         * @return this builder
         */
        public Builder background(String background) {
            this.background = background;
            return this;
        }

        /**
         * Sets the flat JSON field {@code input_fidelity} to a string value, or
         * unsets (omits) it when {@code null}. Documented values:
         * {@code "high"}, {@code "low"} (unknown spellings pass through
         * verbatim). Clears any prior {@link #inputFidelityExplicitNull()}.
         *
         * @param inputFidelity the fidelity setting, or {@code null} to unset
         * @return this builder
         */
        public Builder inputFidelity(String inputFidelity) {
            this.inputFidelity = inputFidelity;
            this.inputFidelityExplicitNull = false;
            return this;
        }

        /**
         * Sets the flat JSON field {@code input_fidelity} to an explicit JSON
         * {@code null} (distinct from leaving the field unset/omitted). Calling
         * {@link #inputFidelity(String) inputFidelity(null)} unsets it again.
         *
         * @return this builder
         */
        public Builder inputFidelityExplicitNull() {
            this.inputFidelity = null;
            this.inputFidelityExplicitNull = true;
            return this;
        }

        /**
         * Sets the flat JSON field {@code input_image_mask} verbatim (schema
         * properties {@code file_id} and {@code image_url}). Stored as a
         * detached copy so later caller mutation does not alter the built tool.
         * Passing {@code null} unsets and omits the key.
         *
         * @param inputImageMask the mask object, or {@code null} to unset
         * @return this builder
         */
        public Builder inputImageMask(JSONObject inputImageMask) {
            this.inputImageMask = inputImageMask == null
                    ? null : new JSONObject(inputImageMask.toString());
            return this;
        }

        /**
         * Sets the flat JSON field {@code model}. Passing {@code null} unsets
         * and omits the key.
         *
         * @param model the image generation model, or {@code null} to unset
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * Sets the flat JSON field {@code moderation}. Documented values:
         * {@code "auto"}, {@code "low"} (unknown spellings pass through
         * verbatim). Passing {@code null} unsets and omits the key.
         *
         * @param moderation the moderation level, or {@code null} to unset
         * @return this builder
         */
        public Builder moderation(String moderation) {
            this.moderation = moderation;
            return this;
        }

        /**
         * Sets the flat JSON field {@code output_compression} (integer
         * compression level). Passing {@code null} unsets and omits the key.
         *
         * @param outputCompression the compression level, or {@code null} to unset
         * @return this builder
         */
        public Builder outputCompression(Integer outputCompression) {
            this.outputCompression = outputCompression;
            return this;
        }

        /**
         * Sets the flat JSON field {@code output_format}. Documented values:
         * {@code "png"}, {@code "webp"}, {@code "jpeg"} (unknown spellings pass
         * through verbatim). Passing {@code null} unsets and omits the key.
         *
         * @param outputFormat the output format, or {@code null} to unset
         * @return this builder
         */
        public Builder outputFormat(String outputFormat) {
            this.outputFormat = outputFormat;
            return this;
        }

        /**
         * Sets the flat JSON field {@code partial_images} (number of partial
         * images to stream). Passing {@code null} unsets and omits the key.
         *
         * @param partialImages the partial image count, or {@code null} to unset
         * @return this builder
         */
        public Builder partialImages(Integer partialImages) {
            this.partialImages = partialImages;
            return this;
        }

        /**
         * Sets the flat JSON field {@code quality}. Documented values:
         * {@code "low"}, {@code "medium"}, {@code "high"}, {@code "auto"}
         * (unknown spellings pass through verbatim). Passing {@code null}
         * unsets and omits the key.
         *
         * @param quality the image quality, or {@code null} to unset
         * @return this builder
         */
        public Builder quality(String quality) {
            this.quality = quality;
            return this;
        }

        /**
         * Sets the flat JSON field {@code size} (e.g. {@code "1024x1024"},
         * {@code "auto"}). Passing {@code null} unsets and omits the key.
         *
         * @param size the image size, or {@code null} to unset
         * @return this builder
         */
        public Builder size(String size) {
            this.size = size;
            return this;
        }

        /**
         * Adds a top-level entry verbatim - escape hatch for future keys not
         * covered by the typed setters. Rejects {@code null}, blank keys,
         * {@code "type"} and every typed key ({@code background},
         * {@code input_fidelity}, {@code input_image_mask}, {@code model},
         * {@code moderation}, {@code output_compression},
         * {@code output_format}, {@code partial_images}, {@code quality},
         * {@code size}). {@link JSONObject} and {@link JSONArray} values are
         * stored as detached copies; {@code null} values are emitted as JSON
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
            if (RESERVED_OPTION_KEYS.contains(key)) {
                throw new IllegalArgumentException(
                        "option key \"" + key + "\" is reserved; use the typed builder method");
            }
            extraOptions.put(key, value == null ? null : copyValue(value));
            return this;
        }

        /**
         * Builds the {@link OpenRouterNativeImageGenerationTool}.
         *
         * @return the built tool
         */
        public OpenRouterNativeImageGenerationTool build() {
            return new OpenRouterNativeImageGenerationTool(this);
        }
    }
}
