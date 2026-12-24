package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.api.base.streaming.SSEStreamProcessor;
import de.entwicklertraining.api.base.streaming.StreamingFormat;
import de.entwicklertraining.api.base.streaming.StreamingInfo;
import de.entwicklertraining.api.base.streaming.StreamingResponseHandler;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Create an image generation job: {@code POST /images/jobs}
 *
 * <p>Submits an asynchronous image generation job and returns `202` with a job (`ImageGenerationJobResponse`) as soon as it is accepted. Poll `GET /images/jobs/{jobId}` (the returned `polling_url`) until `status` is `completed` or `failed`. Outputs are always delivered as signed download URLs (`response_format` is treated as `url`), so the request is rejected with a 400 when URLs cannot be issued for the caller: `stream: true`, zero data retention (`provider.zdr`, or any zero-data-retention setting on the account or its guardrails, even one the synchronous request would not apply), stored URLs not being available for the account, or layer decomposition, whose layer metadata a job does not return. A job fails if the outputs cannot be stored. At 15 minutes, cancellation is initiated and callers should keep polling until `status` is `completed` or `failed` (a run that already delivered while settling can still complete). Completed results stay readable until the earlier of 24 hours or `expires_at` (signed URL expiry); failed jobs stay readable for 24 hours. An identical retry within 24 hours of acceptance returns the original 202 receipt, not current job status. An in-progress submission returns 409 for up to 15 minutes; an unresolved outcome then returns 503 for the rest of the claim window (24 hours from the pending deadline). Reusing a key with a different valid request returns 422.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateImagesJobsRequest extends OpenRouterRequest<CreateImagesJobsResponse> {

    private final String url;
    private final String body;

    private CreateImagesJobsRequest(Builder b) {
        super(b);
        this.url = "/images/jobs" + b.query;
        this.body = Json.text(b.whole != null ? b.whole : b.json);
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public CreateImagesJobsResponse createResponse(String responseBody) {
        return new CreateImagesJobsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateImagesJobsRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code aspect_ratio}. Normalized aspect ratio of the generated image. Providers clamp to their supported subset. */
        public Builder aspectRatio(String value) {
            Json.put(json, "aspect_ratio", value);
            return this;
        }

        /** Sets {@code background}. Background treatment. `transparent` requires an output_format that supports alpha (png or webp). */
        public Builder background(String value) {
            Json.put(json, "background", value);
            return this;
        }

        /** Sets {@code frame_count}. Number of animation frames (2-64) when `output_format` is `gif`. Only honored by models that produce animations; each accepts its own range and rejects values outside it. Ignored otherwise. */
        public Builder frameCount(Long value) {
            Json.put(json, "frame_count", value);
            return this;
        }

        /** Sets {@code frame_count}. Number of animation frames (2-64) when `output_format` is `gif`. Only honored by models that produce animations; each accepts its own range and rejects values outside it. Ignored otherwise. */
        public Builder frameCount(long value) {
            Json.put(json, "frame_count", value);
            return this;
        }

        /** Sets {@code frame_duration_ms}. Display time of each animation frame in milliseconds (20-2000) when `output_format` is `gif`. Ignored by models that do not produce animations. */
        public Builder frameDurationMs(Long value) {
            Json.put(json, "frame_duration_ms", value);
            return this;
        }

        /** Sets {@code frame_duration_ms}. Display time of each animation frame in milliseconds (20-2000) when `output_format` is `gif`. Ignored by models that do not produce animations. */
        public Builder frameDurationMs(long value) {
            Json.put(json, "frame_duration_ms", value);
            return this;
        }

        /** Sets {@code image_edit_details}. Provider edit state from a previous image response (`data[].image_edit_details`), passed back unchanged together with that image in `input_references` to continue editing it. Forwarded only to the provider named by its `format` (OpenAI gpt-image `encrypted_edit_state`, Gemini `thoughtSignature`) and ignored by other providers. For Gemini, put that image first in `input_references`. */
        public Builder imageEditDetails(List<ImageEditDetail> value) {
            Json.put(json, "image_edit_details", value);
            return this;
        }

        /** Sets {@code image_edit_details}. Provider edit state from a previous image response (`data[].image_edit_details`), passed back unchanged together with that image in `input_references` to continue editing it. Forwarded only to the provider named by its `format` (OpenAI gpt-image `encrypted_edit_state`, Gemini `thoughtSignature`) and ignored by other providers. For Gemini, put that image first in `input_references`. */
        public Builder imageEditDetails(ImageEditDetail... values) {
            Json.put(json, "image_edit_details", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code image_edit_details}. Provider edit state from a previous image response (`data[].image_edit_details`), passed back unchanged together with that image in `input_references` to continue editing it. Forwarded only to the provider named by its `format` (OpenAI gpt-image `encrypted_edit_state`, Gemini `thoughtSignature`) and ignored by other providers. For Gemini, put that image first in `input_references`. */
        public Builder addImageEditDetail(ImageEditDetail value) {
            Json.add(json, "image_edit_details", value);
            return this;
        }

        /** Adds one entry to {@code image_edit_details}. Provider edit state from a previous image response (`data[].image_edit_details`), passed back unchanged together with that image in `input_references` to continue editing it. Forwarded only to the provider named by its `format` (OpenAI gpt-image `encrypted_edit_state`, Gemini `thoughtSignature`) and ignored by other providers. For Gemini, put that image first in `input_references`. */
        public Builder addImageEditDetail(UnaryOperator<ImageEditDetail.Builder> spec) {
            Json.add(json, "image_edit_details", spec.apply(ImageEditDetail.builder()).build());
            return this;
        }

        /** Sets {@code input_references}. Reference images to guide image-to-image generation, as base64 data URLs or HTTP(S) URLs. */
        public Builder inputReferences(List<ContentPartImage> value) {
            Json.put(json, "input_references", value);
            return this;
        }

        /** Sets {@code input_references}. Reference images to guide image-to-image generation, as base64 data URLs or HTTP(S) URLs. */
        public Builder inputReferences(ContentPartImage... values) {
            Json.put(json, "input_references", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code input_references}. Reference images to guide image-to-image generation, as base64 data URLs or HTTP(S) URLs. */
        public Builder addInputReference(ContentPartImage value) {
            Json.add(json, "input_references", value);
            return this;
        }

        /** Adds one entry to {@code input_references}. Reference images to guide image-to-image generation, as base64 data URLs or HTTP(S) URLs. */
        public Builder addInputReference(UnaryOperator<ContentPartImage.Builder> spec) {
            Json.add(json, "input_references", spec.apply(ContentPartImage.builder()).build());
            return this;
        }

        /** Sets {@code markup}.  */
        public Builder markup(ImageGenerationRequestMarkup value) {
            Json.put(json, "markup", value);
            return this;
        }

        /** Sets {@code markup}.  */
        public Builder markup(UnaryOperator<ImageGenerationRequestMarkup.Builder> spec) {
            Json.put(json, "markup", spec.apply(ImageGenerationRequestMarkup.builder()).build());
            return this;
        }

        /** Sets {@code model}. The image generation model to use */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code n}. Upper bound on the number of images to generate (1-10). Providers may return fewer images, and providers that only support single-image generation reject n &gt; 1. */
        public Builder n(Long value) {
            Json.put(json, "n", value);
            return this;
        }

        /** Sets {@code n}. Upper bound on the number of images to generate (1-10). Providers may return fewer images, and providers that only support single-image generation reject n &gt; 1. */
        public Builder n(long value) {
            Json.put(json, "n", value);
            return this;
        }

        /** Sets {@code output_compression}. Compression level (0-100) for jpeg/webp output. Ignored by providers without a compression knob; providers that honor it may reject it with other output formats (e.g. OpenAI requires output_format "jpeg" or "webp"). */
        public Builder outputCompression(Long value) {
            Json.put(json, "output_compression", value);
            return this;
        }

        /** Sets {@code output_compression}. Compression level (0-100) for jpeg/webp output. Ignored by providers without a compression knob; providers that honor it may reject it with other output formats (e.g. OpenAI requires output_format "jpeg" or "webp"). */
        public Builder outputCompression(long value) {
            Json.put(json, "output_compression", value);
            return this;
        }

        /** Sets {@code output_format}. Encoding of the returned image bytes. Most models produce raster formats (png, jpeg, webp). SVG is supported by vectorization models (e.g. Quiver) — the SVG markup is UTF-8 base64-encoded in `b64_json`. GIF produces an animation on models that support it (OpenAI gpt-image-2.6; see `frame_count`). */
        public Builder outputFormat(String value) {
            Json.put(json, "output_format", value);
            return this;
        }

        /** Sets {@code prompt}. Text description of the desired image. Required by every model except image-only tools such as background removal, which reject requests without an input image instead. */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(ImageGenerationProviderPreferences value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(UnaryOperator<ImageGenerationProviderPreferences.Builder> spec) {
            Json.put(json, "provider", spec.apply(ImageGenerationProviderPreferences.builder()).build());
            return this;
        }

        /** Sets {@code quality}. Rendering quality. Providers without a quality knob ignore this. */
        public Builder quality(String value) {
            Json.put(json, "quality", value);
            return this;
        }

        /** Sets {@code resolution}. Normalized resolution tier of the generated image. Concrete pixel dimensions are derived per-provider. */
        public Builder resolution(String value) {
            Json.put(json, "resolution", value);
            return this;
        }

        /** Sets {@code response_format}. `b64_json` (default) returns the image bytes inline. `url` stores each output in OpenRouter storage and returns a signed download URL in place of the bytes. The URL is a bearer link: anyone holding it can download the image until it expires, up to 24 hours after the image was stored (use `expires_at`); the stored copy is deleted by the storage lifecycle within the following day. The response falls back to `b64_json` when a URL cannot be issued: streaming responses, zero-data-retention requests (account settings, guardrails or `provider.zdr`) or endpoints, or storage being unavailable. */
        public Builder responseFormat(String value) {
            Json.put(json, "response_format", value);
            return this;
        }

        /** Sets {@code seed}. If specified, the generation will sample deterministically, such that repeated requests with the same seed and parameters should return the same result. Determinism is not guaranteed for all providers. */
        public Builder seed(Long value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code seed}. If specified, the generation will sample deterministically, such that repeated requests with the same seed and parameters should return the same result. Determinism is not guaranteed for all providers. */
        public Builder seed(long value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code session_id}. A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters. */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sets {@code size}. Optional. A convenience shorthand for output dimensions — pass a tier ("2K", "4K") or explicit pixels ("2048x2048"). A tier size is equivalent to setting `resolution` and combines with `aspect_ratio`. Explicit pixel sizes are provider-dependent: providers that accept them treat the value as authoritative and reject a mismatched `resolution` or `aspect_ratio` alongside it with a 400. xAI and Sourceful V2/V2.5 reject explicit pixel sizes (use `resolution` and `aspect_ratio` there); Sourceful V2.6 supports them within its dimension limits and does not allow combining them with `resolution` or `aspect_ratio`. */
        public Builder size(String value) {
            Json.put(json, "size", value);
            return this;
        }

        /** Sets {@code stream}. If true, returns Server-Sent Events (SSE) on endpoints with `supports_streaming: true`. OpenRouter requests up to 2 partial images automatically on OpenAI streams (`partial_images` is not a separate request parameter), though whether intermediate `image_generation.partial_image` events arrive depends on the upstream model—OpenAI `gpt-image-2*` models emit only the final `image_generation.completed` event with no intermediate partial images. OpenRouter sends SSE comment keepalives while the image renders. Non-streaming endpoints ignore this flag and return a buffered response. */
        public Builder stream(Boolean value) {
            Json.put(json, "stream", value);
            return this;
        }

        /** Sets {@code stream}. If true, returns Server-Sent Events (SSE) on endpoints with `supports_streaming: true`. OpenRouter requests up to 2 partial images automatically on OpenAI streams (`partial_images` is not a separate request parameter), though whether intermediate `image_generation.partial_image` events arrive depends on the upstream model—OpenAI `gpt-image-2*` models emit only the final `image_generation.completed` event with no intermediate partial images. OpenRouter sends SSE comment keepalives while the image renders. Non-streaming endpoints ignore this flag and return a buffered response. */
        public Builder stream(boolean value) {
            Json.put(json, "stream", value);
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

        /** Sets {@code user}. A stable identifier for your end-users. Used to help detect and prevent abuse. Never sent to providers verbatim: for providers whose data policy requires user IDs, it is folded into a hashed, per-account upstream user identifier. */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Header {@code Idempotency-Key}. Optional retry key scoped to the authenticated organization, workspace, data region, API key and creator. A rotated API key starts a new scope. */
        public Builder idempotencyKey(String value) {
            return header("Idempotency-Key", value == null ? null : String.valueOf(value));
        }

        /** Sets any request header; {@code null} removes it. */
        public Builder header(String name, String value) {
            if (value == null) {
                headers.remove(name);
            } else {
                headers.put(name, value);
            }
            return this;
        }

        /** Sets any query parameter, for options newer than this library. */
        public Builder queryParam(String name, Object value) {
            query.put(name, value);
            return this;
        }

        /** Sets any body field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        /** Streams the response: the handler receives the JSON text of every server-sent event. */
        @Override
        public Builder stream(StreamingResponseHandler<?> handler) {
            json.put("stream", true);
            this.streamingInfo = StreamingInfo.builder()
                    .format(StreamingFormat.SERVER_SENT_EVENTS)
                    .handler(OnceCompleteHandler.of(handler))
                    .customProcessor(new SSEStreamProcessor<>(String.class, SSEStreamProcessor.CommonExtractors.RAW_JSON))
                    .build();
            return this;
        }

        @Override
        public CreateImagesJobsRequest build() {
            if (whole == null) {

                Json.require(json, "model");

            }

            return new CreateImagesJobsRequest(this);
        }

        @Override
        public CreateImagesJobsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateImagesJobsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateImagesJobsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
