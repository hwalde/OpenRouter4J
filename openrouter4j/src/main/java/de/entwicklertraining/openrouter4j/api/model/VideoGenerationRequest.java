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
public final class VideoGenerationRequest extends JsonValue {

    private VideoGenerationRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoGenerationRequest of(Object raw) {
        return raw == null ? null : new VideoGenerationRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "model") && raw != null;
    }

    /**
     * Aspect ratio of the generated video. Omit it to use the model default, which on models with adaptive aspect ratio (e.g. BytePlus Seedance) follows the input image or video.
     *
     * @return JSON field {@code aspect_ratio}, {@code null} (a list or map: empty) when absent
     */
    public String aspectRatio() {
        return get("aspect_ratio", Json::string);
    }

    /**
     * URL to receive a webhook notification when the video generation job completes. Overrides the workspace-level default callback URL if set. Must be HTTPS.
     *
     * @return JSON field {@code callback_url}, {@code null} (a list or map: empty) when absent
     */
    public String callbackUrl() {
        return get("callback_url", Json::string);
    }

    /**
     * Creativity level for video upscaling models only. This parameter is not supported by video generation models.
     *
     * @return JSON field {@code creativity}, {@code null} (a list or map: empty) when absent
     */
    public Long creativity() {
        return get("creativity", Json::integer);
    }

    /**
     * Duration of the generated video in seconds, or -1 to let the provider choose the length (e.g. following an input video). -1 is only accepted by models that list it in supported_durations.
     *
     * @return JSON field {@code duration}, {@code null} (a list or map: empty) when absent
     */
    public Long duration() {
        return get("duration", Json::integer);
    }

    /**
     * Images to use as the first and/or last frame of the generated video. Each image must specify a frame_type of first_frame or last_frame, and each frame_type may appear at most once. Combining frame_images with input_references is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors).
     *
     * @return JSON field {@code frame_images}, {@code null} (a list or map: empty) when absent
     */
    public List<FrameImage> frameImages() {
        return getList("frame_images", Json.list(FrameImage::of));
    }

    /**
     * Whether to generate audio alongside the video. For endpoints where audio is optional, omitting this field uses the endpoint's declared default. If none is declared, audio defaults to off unless the provider applies its own default, as xAI does. Set false to request a silent video; this excludes endpoints that always generate audio. Set true to request audio; this excludes endpoints that explicitly disable audio generation. POST /videos returns 400 if no otherwise eligible endpoint accepts the requested value.
     *
     * @return JSON field {@code generate_audio}, {@code null} (a list or map: empty) when absent
     */
    public Boolean generateAudio() {
        return get("generate_audio", Json::bool);
    }

    /**
     * Reference assets to guide video generation. Accepts image, audio, and video references. POST /videos rejects the request with a 400 when the model or its provider integration does not support a supplied reference modality. Combining input_references with frame_images is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors).
     *
     * @return JSON field {@code input_references}, {@code null} (a list or map: empty) when absent
     */
    public List<InputReference> inputReferences() {
        return getList("input_references", Json.list(InputReference::of));
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * ID of a completed video job to edit or extend, as returned by the submit response. The new job runs on the same model and endpoint that produced the previous one. Only models that support continuation accept this field.
     *
     * @return JSON field {@code previous_job_id}, {@code null} (a list or map: empty) when absent
     */
    public String previousJobId() {
        return get("previous_job_id", Json::string);
    }

    /**
     * Text prompt describing the video to generate. Optional for models that support generating a video from image input alone; required by all other models.
     *
     * @return JSON field {@code prompt}, {@code null} (a list or map: empty) when absent
     */
    public String prompt() {
        return get("prompt", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public VideoGenerationRequestProvider provider() {
        return get("provider", VideoGenerationRequestProvider::of);
    }

    /**
     * Rendering quality tier for models that support speed vs. quality modes (e.g. low = fast, high = quality). Only accepted by models that advertise supported_qualities.
     *
     * @return JSON field {@code quality}, {@code null} (a list or map: empty) when absent
     */
    public String quality() {
        return get("quality", Json::string);
    }

    /**
     * Resolution of the generated video
     *
     * @return JSON field {@code resolution}, {@code null} (a list or map: empty) when absent
     */
    public String resolution() {
        return get("resolution", Json::string);
    }

    /**
     * If specified, the generation will sample deterministically, such that repeated requests with the same seed and parameters should return the same result. Determinism is not guaranteed for all providers. POST /videos returns 400 if every otherwise eligible endpoint explicitly declares seed unsupported.
     *
     * @return JSON field {@code seed}, {@code null} (a list or map: empty) when absent
     */
    public Long seed() {
        return get("seed", Json::integer);
    }

    /**
     * A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters.
     *
     * @return JSON field {@code session_id}, {@code null} (a list or map: empty) when absent
     */
    public String sessionId() {
        return get("session_id", Json::string);
    }

    /**
     * Exact pixel dimensions of the generated video in "WIDTHxHEIGHT" format (e.g. "1280x720"). Interchangeable with resolution + aspect_ratio.
     *
     * @return JSON field {@code size}, {@code null} (a list or map: empty) when absent
     */
    public String size() {
        return get("size", Json::string);
    }

    /**
     * What to do with the request. `generate` makes a new video, and treats any `video_url` input reference as a reference; omit `task` to keep each model's earlier behavior, where some models (such as Gemini Omni) treat a lone `video_url` as the source to edit; `edit` transforms the source video passed as a `video_url` input reference; `extend` continues it (or the `previous_job_id` video, on models that support continuation), and `duration` sets the length of the added segment. Only models that list the value in supported_tasks accept `edit` or `extend`.
     *
     * @return JSON field {@code task}, {@code null} (a list or map: empty) when absent
     */
    public String task() {
        return get("task", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code trace}, {@code null} (a list or map: empty) when absent
     */
    public TraceConfig trace() {
        return get("trace", TraceConfig::of);
    }

    /**
     * Upscale factor for video upscaling models only. This parameter is not supported by video generation models.
     *
     * @return JSON field {@code upscale_factor}, {@code null} (a list or map: empty) when absent
     */
    public Double upscaleFactor() {
        return get("upscale_factor", Json::number);
    }

    /**
     * A unique identifier representing your end-user. Forwarded to Broadcast and private logging as the end-user id; never sent to the provider.
     *
     * @return JSON field {@code user}, {@code null} (a list or map: empty) when absent
     */
    public String user() {
        return get("user", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code aspect_ratio}. Aspect ratio of the generated video. Omit it to use the model default, which on models with adaptive aspect ratio (e.g. BytePlus Seedance) follows the input image or video. */
        public Builder aspectRatio(String value) {
            Json.put(json, "aspect_ratio", value);
            return this;
        }

        /** Sets {@code callback_url}. URL to receive a webhook notification when the video generation job completes. Overrides the workspace-level default callback URL if set. Must be HTTPS. */
        public Builder callbackUrl(String value) {
            Json.put(json, "callback_url", value);
            return this;
        }

        /** Sets {@code creativity}. Creativity level for video upscaling models only. This parameter is not supported by video generation models. */
        public Builder creativity(Long value) {
            Json.put(json, "creativity", value);
            return this;
        }

        /** Sets {@code creativity}. Creativity level for video upscaling models only. This parameter is not supported by video generation models. */
        public Builder creativity(long value) {
            Json.put(json, "creativity", value);
            return this;
        }

        /** Sets {@code duration}. Duration of the generated video in seconds, or -1 to let the provider choose the length (e.g. following an input video). -1 is only accepted by models that list it in supported_durations. */
        public Builder duration(Long value) {
            Json.put(json, "duration", value);
            return this;
        }

        /** Sets {@code duration}. Duration of the generated video in seconds, or -1 to let the provider choose the length (e.g. following an input video). -1 is only accepted by models that list it in supported_durations. */
        public Builder duration(long value) {
            Json.put(json, "duration", value);
            return this;
        }

        /** Sets {@code frame_images}. Images to use as the first and/or last frame of the generated video. Each image must specify a frame_type of first_frame or last_frame, and each frame_type may appear at most once. Combining frame_images with input_references is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors). */
        public Builder frameImages(List<FrameImage> value) {
            Json.put(json, "frame_images", value);
            return this;
        }

        /** Sets {@code frame_images}. Images to use as the first and/or last frame of the generated video. Each image must specify a frame_type of first_frame or last_frame, and each frame_type may appear at most once. Combining frame_images with input_references is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors). */
        public Builder frameImages(FrameImage... values) {
            Json.put(json, "frame_images", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code frame_images}. Images to use as the first and/or last frame of the generated video. Each image must specify a frame_type of first_frame or last_frame, and each frame_type may appear at most once. Combining frame_images with input_references is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors). */
        public Builder addFrameImage(FrameImage value) {
            Json.add(json, "frame_images", value);
            return this;
        }

        /** Adds one entry to {@code frame_images}. Images to use as the first and/or last frame of the generated video. Each image must specify a frame_type of first_frame or last_frame, and each frame_type may appear at most once. Combining frame_images with input_references is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors). */
        public Builder addFrameImage(UnaryOperator<FrameImage.Builder> spec) {
            Json.add(json, "frame_images", spec.apply(FrameImage.builder()).build());
            return this;
        }

        /** Sets {@code generate_audio}. Whether to generate audio alongside the video. For endpoints where audio is optional, omitting this field uses the endpoint's declared default. If none is declared, audio defaults to off unless the provider applies its own default, as xAI does. Set false to request a silent video; this excludes endpoints that always generate audio. Set true to request audio; this excludes endpoints that explicitly disable audio generation. POST /videos returns 400 if no otherwise eligible endpoint accepts the requested value. */
        public Builder generateAudio(Boolean value) {
            Json.put(json, "generate_audio", value);
            return this;
        }

        /** Sets {@code generate_audio}. Whether to generate audio alongside the video. For endpoints where audio is optional, omitting this field uses the endpoint's declared default. If none is declared, audio defaults to off unless the provider applies its own default, as xAI does. Set false to request a silent video; this excludes endpoints that always generate audio. Set true to request audio; this excludes endpoints that explicitly disable audio generation. POST /videos returns 400 if no otherwise eligible endpoint accepts the requested value. */
        public Builder generateAudio(boolean value) {
            Json.put(json, "generate_audio", value);
            return this;
        }

        /** Sets {@code input_references}. Reference assets to guide video generation. Accepts image, audio, and video references. POST /videos rejects the request with a 400 when the model or its provider integration does not support a supplied reference modality. Combining input_references with frame_images is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors). */
        public Builder inputReferences(List<InputReference> value) {
            Json.put(json, "input_references", value);
            return this;
        }

        /** Sets {@code input_references}. Reference assets to guide video generation. Accepts image, audio, and video references. POST /videos rejects the request with a 400 when the model or its provider integration does not support a supplied reference modality. Combining input_references with frame_images is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors). */
        public Builder inputReferences(InputReference... values) {
            Json.put(json, "input_references", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code input_references}. Reference assets to guide video generation. Accepts image, audio, and video references. POST /videos rejects the request with a 400 when the model or its provider integration does not support a supplied reference modality. Combining input_references with frame_images is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors). */
        public Builder addInputReference(InputReference value) {
            Json.add(json, "input_references", value);
            return this;
        }

        /** Adds one entry to {@code input_references}. Reference assets to guide video generation. Accepts image, audio, and video references. POST /videos rejects the request with a 400 when the model or its provider integration does not support a supplied reference modality. Combining input_references with frame_images is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors). */
        public Builder addInputReference(ContentPartImage value) {
            Json.add(json, "input_references", InputReference.of(value));
            return this;
        }

        /** Adds one entry to {@code input_references}. Reference assets to guide video generation. Accepts image, audio, and video references. POST /videos rejects the request with a 400 when the model or its provider integration does not support a supplied reference modality. Combining input_references with frame_images is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors). */
        public Builder addInputReference(ContentPartAudio value) {
            Json.add(json, "input_references", InputReference.of(value));
            return this;
        }

        /** Adds one entry to {@code input_references}. Reference assets to guide video generation. Accepts image, audio, and video references. POST /videos rejects the request with a 400 when the model or its provider integration does not support a supplied reference modality. Combining input_references with frame_images is provider-specific: some models reject the combination (as a 400 on submit or as a failed job), some use the frame images alone, and some use both (e.g. Runway applies image references as style/guidance alongside the frame anchors). */
        public Builder addInputReference(ContentPartVideo value) {
            Json.add(json, "input_references", InputReference.of(value));
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code previous_job_id}. ID of a completed video job to edit or extend, as returned by the submit response. The new job runs on the same model and endpoint that produced the previous one. Only models that support continuation accept this field. */
        public Builder previousJobId(String value) {
            Json.put(json, "previous_job_id", value);
            return this;
        }

        /** Sets {@code prompt}. Text prompt describing the video to generate. Optional for models that support generating a video from image input alone; required by all other models. */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(VideoGenerationRequestProvider value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(UnaryOperator<VideoGenerationRequestProvider.Builder> spec) {
            Json.put(json, "provider", spec.apply(VideoGenerationRequestProvider.builder()).build());
            return this;
        }

        /** Sets {@code quality}. Rendering quality tier for models that support speed vs. quality modes (e.g. low = fast, high = quality). Only accepted by models that advertise supported_qualities. */
        public Builder quality(String value) {
            Json.put(json, "quality", value);
            return this;
        }

        /** Sets {@code resolution}. Resolution of the generated video */
        public Builder resolution(String value) {
            Json.put(json, "resolution", value);
            return this;
        }

        /** Sets {@code seed}. If specified, the generation will sample deterministically, such that repeated requests with the same seed and parameters should return the same result. Determinism is not guaranteed for all providers. POST /videos returns 400 if every otherwise eligible endpoint explicitly declares seed unsupported. */
        public Builder seed(Long value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code seed}. If specified, the generation will sample deterministically, such that repeated requests with the same seed and parameters should return the same result. Determinism is not guaranteed for all providers. POST /videos returns 400 if every otherwise eligible endpoint explicitly declares seed unsupported. */
        public Builder seed(long value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code session_id}. A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters. */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sets {@code size}. Exact pixel dimensions of the generated video in "WIDTHxHEIGHT" format (e.g. "1280x720"). Interchangeable with resolution + aspect_ratio. */
        public Builder size(String value) {
            Json.put(json, "size", value);
            return this;
        }

        /** Sets {@code task}. What to do with the request. `generate` makes a new video, and treats any `video_url` input reference as a reference; omit `task` to keep each model's earlier behavior, where some models (such as Gemini Omni) treat a lone `video_url` as the source to edit; `edit` transforms the source video passed as a `video_url` input reference; `extend` continues it (or the `previous_job_id` video, on models that support continuation), and `duration` sets the length of the added segment. Only models that list the value in supported_tasks accept `edit` or `extend`. */
        public Builder task(String value) {
            Json.put(json, "task", value);
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(TraceConfig value) {
            Json.put(json, "trace", value);
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(UnaryOperator<TraceConfig.Builder> spec) {
            Json.put(json, "trace", spec.apply(TraceConfig.builder()).build());
            return this;
        }

        /** Sets {@code upscale_factor}. Upscale factor for video upscaling models only. This parameter is not supported by video generation models. */
        public Builder upscaleFactor(Double value) {
            Json.put(json, "upscale_factor", value);
            return this;
        }

        /** Sets {@code upscale_factor}. Upscale factor for video upscaling models only. This parameter is not supported by video generation models. */
        public Builder upscaleFactor(double value) {
            Json.put(json, "upscale_factor", value);
            return this;
        }

        /** Sets {@code user}. A unique identifier representing your end-user. Forwarded to Broadcast and private logging as the end-user id; never sent to the provider. */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoGenerationRequest build() {

            Json.require(json, "model");

            return of(Json.copy(json));
        }
    }
}
