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
public final class VideoModel extends JsonValue {

    private VideoModel(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoModel of(Object raw) {
        return raw == null ? null : new VideoModel(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * List of parameters that are allowed to be passed through to the provider
     *
     * @return JSON field {@code allowed_passthrough_parameters}, or {@code null} when absent
     */
    public List<String> allowedPassthroughParameters() {
        return get("allowed_passthrough_parameters", Json.list(Json::string));
    }

    /**
     * Canonical slug for the model
     *
     * @return JSON field {@code canonical_slug}, or {@code null} when absent
     */
    public String canonicalSlug() {
        return get("canonical_slug", Json::string);
    }

    /**
     * Unix timestamp of when the model was created
     *
     * @return JSON field {@code created}, or {@code null} when absent
     */
    public Long created() {
        return get("created", Json::integer);
    }

    /**
     * Supported creativity levels for video upscaling models
     *
     * @return JSON field {@code creativity}, or {@code null} when absent
     */
    public List<Long> creativity() {
        return get("creativity", Json.list(Json::integer));
    }

    /**
     * Resolution the model renders and bills at when the request omits resolution. Omitted when the model does not publish one.
     *
     * @return JSON field {@code default_resolution}, or {@code null} when absent
     */
    public String defaultResolution() {
        return get("default_resolution", Json::string);
    }

    /**
     * Description of the model
     *
     * @return JSON field {@code description}, or {@code null} when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     * Whether the model generates audio alongside video by default (models with always-on audio report true here and omit generate_audio from output_modalities supported_parameters)
     *
     * @return JSON field {@code generate_audio}, or {@code null} when absent
     */
    public Boolean generateAudio() {
        return get("generate_audio", Json::bool);
    }

    /**
     * Hugging Face model identifier, if applicable
     *
     * @return JSON field {@code hugging_face_id}, or {@code null} when absent
     */
    public String huggingFaceId() {
        return get("hugging_face_id", Json::string);
    }

    /**
     * Unique identifier for the model
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Typed inputs the model accepts, following the Models API V2 document. An image input lists the frame roles it may take.
     *
     * @return JSON field {@code input_modalities}, or {@code null} when absent
     */
    public List<ModelInputModalityV2> inputModalities() {
        return get("input_modalities", Json.list(ModelInputModalityV2::of));
    }

    /**
     * Display name of the model
     *
     * @return JSON field {@code name}, or {@code null} when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Typed outputs with the request fields each accepts, following the Models API V2 document. Pricing stays in `pricing_skus`.
     *
     * @return JSON field {@code output_modalities}, or {@code null} when absent
     */
    public List<ModelOutputModalityV2> outputModalities() {
        return get("output_modalities", Json.list(ModelOutputModalityV2::of));
    }

    /**
     * Pricing SKUs with provider prefix stripped, values as strings
     *
     * @return JSON field {@code pricing_skus}, or {@code null} when absent
     */
    public Map<String, String> pricingSkus() {
        return get("pricing_skus", Json.map(Json::string));
    }

    /**
     * Baseline input modalities required for requests to the model (union of model-declared and adapter-enforced requirements). Empty when none are required. Some models allow a provider passthrough option to substitute for a required modality at request time (for example, HeyGen Avatar IV accepts an allowed provider.options.heygen.voice_id in place of an audio reference).
     *
     * @return JSON field {@code required_input_modalities}, or {@code null} when absent
     */
    public List<String> requiredInputModalities() {
        return get("required_input_modalities", Json.list(Json::string));
    }

    /**
     * Whether the model supports deterministic generation via seed parameter
     *
     * @return JSON field {@code seed}, or {@code null} when absent
     */
    public Boolean seed() {
        return get("seed", Json::bool);
    }

    /**
     * Supported output aspect ratios
     *
     * @return JSON field {@code supported_aspect_ratios}, or {@code null} when absent
     */
    public List<String> supportedAspectRatios() {
        return get("supported_aspect_ratios", Json.list(Json::string));
    }

    /**
     * Supported video durations in seconds. -1 means the model accepts duration -1 and chooses the length itself.
     *
     * @return JSON field {@code supported_durations}, or {@code null} when absent
     */
    public List<Long> supportedDurations() {
        return get("supported_durations", Json.list(Json::integer));
    }

    /**
     * Supported frame image types (e.g. first_frame, last_frame)
     *
     * @return JSON field {@code supported_frame_images}, or {@code null} when absent
     */
    public List<String> supportedFrameImages() {
        return get("supported_frame_images", Json.list(Json::string));
    }

    /**
     * Supported rendering quality tiers (e.g. low, high)
     *
     * @return JSON field {@code supported_qualities}, or {@code null} when absent
     */
    public List<String> supportedQualities() {
        return get("supported_qualities", Json.list(Json::string));
    }

    /**
     * Supported output resolutions
     *
     * @return JSON field {@code supported_resolutions}, or {@code null} when absent
     */
    public List<String> supportedResolutions() {
        return get("supported_resolutions", Json.list(Json::string));
    }

    /**
     * Supported output sizes (width x height)
     *
     * @return JSON field {@code supported_sizes}, or {@code null} when absent
     */
    public List<String> supportedSizes() {
        return get("supported_sizes", Json.list(Json::string));
    }

    /**
     * Request task values the model accepts (generate, edit, extend). Null means generate only.
     *
     * @return JSON field {@code supported_tasks}, or {@code null} when absent
     */
    public List<String> supportedTasks() {
        return get("supported_tasks", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code upscale_factor}, or {@code null} when absent
     */
    public VideoModelUpscaleFactor upscaleFactor() {
        return get("upscale_factor", VideoModelUpscaleFactor::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code allowed_passthrough_parameters}. List of parameters that are allowed to be passed through to the provider */
        public Builder allowedPassthroughParameters(List<String> value) {
            Json.put(json, "allowed_passthrough_parameters", value);
            return this;
        }

        /** Sets {@code allowed_passthrough_parameters}. List of parameters that are allowed to be passed through to the provider */
        public Builder allowedPassthroughParameters(String... values) {
            Json.put(json, "allowed_passthrough_parameters", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code canonical_slug}. Canonical slug for the model */
        public Builder canonicalSlug(String value) {
            Json.put(json, "canonical_slug", value);
            return this;
        }

        /** Sets {@code created}. Unix timestamp of when the model was created */
        public Builder created(Long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code created}. Unix timestamp of when the model was created */
        public Builder created(long value) {
            Json.put(json, "created", value);
            return this;
        }

        /** Sets {@code creativity}. Supported creativity levels for video upscaling models */
        public Builder creativity(List<Long> value) {
            Json.put(json, "creativity", value);
            return this;
        }

        /** Sets {@code creativity}. Supported creativity levels for video upscaling models */
        public Builder creativity(Long... values) {
            Json.put(json, "creativity", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code creativity}. */
        public Builder creativityNull() {
            json.put("creativity", JSONObject.NULL);
            return this;
        }

        /** Sets {@code default_resolution}. Resolution the model renders and bills at when the request omits resolution. Omitted when the model does not publish one. */
        public Builder defaultResolution(String value) {
            Json.put(json, "default_resolution", value);
            return this;
        }

        /** Sets {@code description}. Description of the model */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code generate_audio}. Whether the model generates audio alongside video by default (models with always-on audio report true here and omit generate_audio from output_modalities supported_parameters) */
        public Builder generateAudio(Boolean value) {
            Json.put(json, "generate_audio", value);
            return this;
        }

        /** Sets {@code generate_audio}. Whether the model generates audio alongside video by default (models with always-on audio report true here and omit generate_audio from output_modalities supported_parameters) */
        public Builder generateAudio(boolean value) {
            Json.put(json, "generate_audio", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code generate_audio}. */
        public Builder generateAudioNull() {
            json.put("generate_audio", JSONObject.NULL);
            return this;
        }

        /** Sets {@code hugging_face_id}. Hugging Face model identifier, if applicable */
        public Builder huggingFaceId(String value) {
            Json.put(json, "hugging_face_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code hugging_face_id}. */
        public Builder huggingFaceIdNull() {
            json.put("hugging_face_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}. Unique identifier for the model */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. An image input lists the frame roles it may take. */
        public Builder inputModalities(List<ModelInputModalityV2> value) {
            Json.put(json, "input_modalities", value);
            return this;
        }

        /** Sets {@code input_modalities}. Typed inputs the model accepts, following the Models API V2 document. An image input lists the frame roles it may take. */
        public Builder inputModalities(ModelInputModalityV2... values) {
            Json.put(json, "input_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code name}. Display name of the model */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. Pricing stays in `pricing_skus`. */
        public Builder outputModalities(List<ModelOutputModalityV2> value) {
            Json.put(json, "output_modalities", value);
            return this;
        }

        /** Sets {@code output_modalities}. Typed outputs with the request fields each accepts, following the Models API V2 document. Pricing stays in `pricing_skus`. */
        public Builder outputModalities(ModelOutputModalityV2... values) {
            Json.put(json, "output_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code pricing_skus}. Pricing SKUs with provider prefix stripped, values as strings */
        public Builder pricingSkus(Map<String, String> value) {
            Json.put(json, "pricing_skus", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code pricing_skus}. */
        public Builder pricingSkusNull() {
            json.put("pricing_skus", JSONObject.NULL);
            return this;
        }

        /** Sets {@code required_input_modalities}. Baseline input modalities required for requests to the model (union of model-declared and adapter-enforced requirements). Empty when none are required. Some models allow a provider passthrough option to substitute for a required modality at request time (for example, HeyGen Avatar IV accepts an allowed provider.options.heygen.voice_id in place of an audio reference). */
        public Builder requiredInputModalities(List<String> value) {
            Json.put(json, "required_input_modalities", value);
            return this;
        }

        /** Sets {@code required_input_modalities}. Baseline input modalities required for requests to the model (union of model-declared and adapter-enforced requirements). Empty when none are required. Some models allow a provider passthrough option to substitute for a required modality at request time (for example, HeyGen Avatar IV accepts an allowed provider.options.heygen.voice_id in place of an audio reference). */
        public Builder requiredInputModalities(String... values) {
            Json.put(json, "required_input_modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code seed}. Whether the model supports deterministic generation via seed parameter */
        public Builder seed(Boolean value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code seed}. Whether the model supports deterministic generation via seed parameter */
        public Builder seed(boolean value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code seed}. */
        public Builder seedNull() {
            json.put("seed", JSONObject.NULL);
            return this;
        }

        /** Sets {@code supported_aspect_ratios}. Supported output aspect ratios */
        public Builder supportedAspectRatios(List<String> value) {
            Json.put(json, "supported_aspect_ratios", value);
            return this;
        }

        /** Sets {@code supported_aspect_ratios}. Supported output aspect ratios */
        public Builder supportedAspectRatios(String... values) {
            Json.put(json, "supported_aspect_ratios", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code supported_aspect_ratios}. */
        public Builder supportedAspectRatiosNull() {
            json.put("supported_aspect_ratios", JSONObject.NULL);
            return this;
        }

        /** Sets {@code supported_durations}. Supported video durations in seconds. -1 means the model accepts duration -1 and chooses the length itself. */
        public Builder supportedDurations(List<Long> value) {
            Json.put(json, "supported_durations", value);
            return this;
        }

        /** Sets {@code supported_durations}. Supported video durations in seconds. -1 means the model accepts duration -1 and chooses the length itself. */
        public Builder supportedDurations(Long... values) {
            Json.put(json, "supported_durations", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code supported_durations}. */
        public Builder supportedDurationsNull() {
            json.put("supported_durations", JSONObject.NULL);
            return this;
        }

        /** Sets {@code supported_frame_images}. Supported frame image types (e.g. first_frame, last_frame) */
        public Builder supportedFrameImages(List<String> value) {
            Json.put(json, "supported_frame_images", value);
            return this;
        }

        /** Sets {@code supported_frame_images}. Supported frame image types (e.g. first_frame, last_frame) */
        public Builder supportedFrameImages(String... values) {
            Json.put(json, "supported_frame_images", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code supported_frame_images}. */
        public Builder supportedFrameImagesNull() {
            json.put("supported_frame_images", JSONObject.NULL);
            return this;
        }

        /** Sets {@code supported_qualities}. Supported rendering quality tiers (e.g. low, high) */
        public Builder supportedQualities(List<String> value) {
            Json.put(json, "supported_qualities", value);
            return this;
        }

        /** Sets {@code supported_qualities}. Supported rendering quality tiers (e.g. low, high) */
        public Builder supportedQualities(String... values) {
            Json.put(json, "supported_qualities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code supported_qualities}. */
        public Builder supportedQualitiesNull() {
            json.put("supported_qualities", JSONObject.NULL);
            return this;
        }

        /** Sets {@code supported_resolutions}. Supported output resolutions */
        public Builder supportedResolutions(List<String> value) {
            Json.put(json, "supported_resolutions", value);
            return this;
        }

        /** Sets {@code supported_resolutions}. Supported output resolutions */
        public Builder supportedResolutions(String... values) {
            Json.put(json, "supported_resolutions", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code supported_resolutions}. */
        public Builder supportedResolutionsNull() {
            json.put("supported_resolutions", JSONObject.NULL);
            return this;
        }

        /** Sets {@code supported_sizes}. Supported output sizes (width x height) */
        public Builder supportedSizes(List<String> value) {
            Json.put(json, "supported_sizes", value);
            return this;
        }

        /** Sets {@code supported_sizes}. Supported output sizes (width x height) */
        public Builder supportedSizes(String... values) {
            Json.put(json, "supported_sizes", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code supported_sizes}. */
        public Builder supportedSizesNull() {
            json.put("supported_sizes", JSONObject.NULL);
            return this;
        }

        /** Sets {@code supported_tasks}. Request task values the model accepts (generate, edit, extend). Null means generate only. */
        public Builder supportedTasks(List<String> value) {
            Json.put(json, "supported_tasks", value);
            return this;
        }

        /** Sets {@code supported_tasks}. Request task values the model accepts (generate, edit, extend). Null means generate only. */
        public Builder supportedTasks(String... values) {
            Json.put(json, "supported_tasks", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code supported_tasks}. */
        public Builder supportedTasksNull() {
            json.put("supported_tasks", JSONObject.NULL);
            return this;
        }

        /** Sets {@code upscale_factor}.  */
        public Builder upscaleFactor(VideoModelUpscaleFactor value) {
            Json.put(json, "upscale_factor", value);
            return this;
        }

        /** Sets {@code upscale_factor}.  */
        public Builder upscaleFactor(UnaryOperator<VideoModelUpscaleFactor.Builder> spec) {
            Json.put(json, "upscale_factor", spec.apply(VideoModelUpscaleFactor.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code upscale_factor}. */
        public Builder upscaleFactorNull() {
            json.put("upscale_factor", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoModel build() {

            Json.require(json, "allowed_passthrough_parameters");

            Json.require(json, "canonical_slug");

            Json.require(json, "created");

            Json.require(json, "creativity");

            Json.require(json, "generate_audio");

            Json.require(json, "id");

            Json.require(json, "name");

            Json.require(json, "required_input_modalities");

            Json.require(json, "seed");

            Json.require(json, "supported_aspect_ratios");

            Json.require(json, "supported_durations");

            Json.require(json, "supported_frame_images");

            Json.require(json, "supported_qualities");

            Json.require(json, "supported_resolutions");

            Json.require(json, "supported_sizes");

            Json.require(json, "supported_tasks");

            Json.require(json, "upscale_factor");

            return of(json);
        }
    }
}
