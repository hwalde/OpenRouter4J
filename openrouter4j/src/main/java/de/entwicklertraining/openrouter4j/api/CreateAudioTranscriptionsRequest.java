package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Create transcription: {@code POST /audio/transcriptions}
 *
 * <p>Transcribes audio into text. Accepts base64-encoded audio input as JSON, an OpenAI-style multipart/form-data file upload, or a URL the provider downloads directly, and returns the transcribed text.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateAudioTranscriptionsRequest extends OpenRouterRequest<CreateAudioTranscriptionsResponse> {

    private final String url;
    private final String body;

    private CreateAudioTranscriptionsRequest(Builder b) {
        super(b);
        this.url = "/audio/transcriptions" + b.query;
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
    public CreateAudioTranscriptionsResponse createResponse(String responseBody) {
        return new CreateAudioTranscriptionsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateAudioTranscriptionsRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code diarize}. Label each word with the speaker who said it. Speaker labels are returned on the words array (speaker, speaker_label), so response_format must be "verbose_json" (a "json" request is rejected with a 400) and word timestamps are included even when timestamp_granularities omits "word". Only supported by some providers; the request is rejected with a 400 when the selected model cannot diarize. Providers may charge extra. */
        public Builder diarize(Boolean value) {
            Json.put(json, "diarize", value);
            return this;
        }

        /** Sets {@code diarize}. Label each word with the speaker who said it. Speaker labels are returned on the words array (speaker, speaker_label), so response_format must be "verbose_json" (a "json" request is rejected with a 400) and word timestamps are included even when timestamp_granularities omits "word". Only supported by some providers; the request is rejected with a 400 when the selected model cannot diarize. Providers may charge extra. */
        public Builder diarize(boolean value) {
            Json.put(json, "diarize", value);
            return this;
        }

        /** Sets {@code input_audio}.  */
        public Builder inputAudio(STTInputAudio value) {
            Json.put(json, "input_audio", value);
            return this;
        }

        /** Sets {@code input_audio}.  */
        public Builder inputAudio(STTInlineInputAudio value) {
            Json.put(json, "input_audio", STTInputAudio.of(value));
            return this;
        }

        /** Sets {@code input_audio}.  */
        public Builder inputAudio(STTUrlInputAudio value) {
            Json.put(json, "input_audio", STTInputAudio.of(value));
            return this;
        }

        /** Sets {@code keyterms}. Domain terms, names, or phrases to bias recognition toward. Only supported by some providers; the request is rejected with a 400 when the selected model cannot use keyterms. Providers may cap the number of terms or characters per term and may charge extra. */
        public Builder keyterms(List<String> value) {
            Json.put(json, "keyterms", value);
            return this;
        }

        /** Sets {@code keyterms}. Domain terms, names, or phrases to bias recognition toward. Only supported by some providers; the request is rejected with a 400 when the selected model cannot use keyterms. Providers may cap the number of terms or characters per term and may charge extra. */
        public Builder keyterms(String... values) {
            Json.put(json, "keyterms", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code keyterms}. Domain terms, names, or phrases to bias recognition toward. Only supported by some providers; the request is rejected with a 400 when the selected model cannot use keyterms. Providers may cap the number of terms or characters per term and may charge extra. */
        public Builder addKeyterm(String value) {
            Json.add(json, "keyterms", value);
            return this;
        }

        /** Sets {@code language}. ISO-639-1 language code (e.g., "en", "ja"). Auto-detected if omitted. */
        public Builder language(String value) {
            Json.put(json, "language", value);
            return this;
        }

        /** Sets {@code model}. STT model identifier */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code prompt}. Context to guide transcription, such as domain vocabulary or a previous segment. Honored by OpenAI (except gpt-4o-transcribe-diarize), Azure OpenAI, Groq, Together, Alibaba, and AssemblyAI endpoints with prompted pricing configured. Other providers ignore it; use keyterms for supported keyword boosting. Takes precedence over provider-specific prompt options, including when empty. */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(STTRequestProvider value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(UnaryOperator<STTRequestProvider.Builder> spec) {
            Json.put(json, "provider", spec.apply(STTRequestProvider.builder()).build());
            return this;
        }

        /** Sets {@code response_format}. Output format. "json" (default) returns { text, usage }. "verbose_json" additionally returns task, language, duration, and segment-level timestamps; only supported by OpenAI-compatible providers. */
        public Builder responseFormat(String value) {
            Json.put(json, "response_format", value);
            return this;
        }

        /** Sets {@code session_id}. A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters. */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature for transcription */
        public Builder temperature(Double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature for transcription */
        public Builder temperature(double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code timestamp_granularities}. Timestamp detail levels to include when response_format is "verbose_json". "segment" returns segment-level timestamps; "word" additionally returns word-level timestamps in the words array. Ignored unless response_format is "verbose_json". */
        public Builder timestampGranularities(List<STTTimestampGranularity> value) {
            Json.put(json, "timestamp_granularities", value);
            return this;
        }

        /** Sets {@code timestamp_granularities}. Timestamp detail levels to include when response_format is "verbose_json". "segment" returns segment-level timestamps; "word" additionally returns word-level timestamps in the words array. Ignored unless response_format is "verbose_json". */
        public Builder timestampGranularities(STTTimestampGranularity... values) {
            Json.put(json, "timestamp_granularities", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code timestamp_granularities}. Timestamp detail levels to include when response_format is "verbose_json". "segment" returns segment-level timestamps; "word" additionally returns word-level timestamps in the words array. Ignored unless response_format is "verbose_json". */
        public Builder timestampGranularities(String... values) {
            Json.put(json, "timestamp_granularities", java.util.Arrays.stream(values).map(STTTimestampGranularity::of).toList());
            return this;
        }

        /** Adds one entry to {@code timestamp_granularities}. Timestamp detail levels to include when response_format is "verbose_json". "segment" returns segment-level timestamps; "word" additionally returns word-level timestamps in the words array. Ignored unless response_format is "verbose_json". */
        public Builder addTimestampGranularity(STTTimestampGranularity value) {
            Json.add(json, "timestamp_granularities", value);
            return this;
        }

        /** Adds one entry to {@code timestamp_granularities}. Timestamp detail levels to include when response_format is "verbose_json". "segment" returns segment-level timestamps; "word" additionally returns word-level timestamps in the words array. Ignored unless response_format is "verbose_json". */
        public Builder addTimestampGranularity(String value) {
            Json.add(json, "timestamp_granularities", STTTimestampGranularity.of(value));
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

        /** Sets {@code user}. A unique identifier representing your end-user. Forwarded to Broadcast and private logging as the end-user id; never sent to the provider. */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Header {@code Idempotency-Key}. Optional key that stops a retry from being billed twice. For 24 hours, repeating it without a cache hit returns a 409 if the first request is still running, was billed, or may have been billed, and a 422 if the request body is different (a 409 with zero data retention). If the first request clearly failed without being billed, the repeat runs. The key is scoped to the organization, workspace, data region, API key and creator. It has no effect in HIPAA workspaces. */
        public Builder idempotencyKey(String value) {
            return header("Idempotency-Key", value == null ? null : String.valueOf(value));
        }

        /** Header {@code x-session-id}. Groups related requests into one session, at most 256 characters. Use this header here rather than sessionId(...): OpenRouter's prompt-caching guide says this endpoint does not accept session_id in the body. Grouping only, no sticky routing. */
        public Builder xSessionId(String value) {
            return header("x-session-id", value == null ? null : String.valueOf(value));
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

        @Override
        public CreateAudioTranscriptionsRequest build() {
            if (whole == null) {

                Json.require(json, "input_audio");

                Json.require(json, "model");

            }

            return new CreateAudioTranscriptionsRequest(this);
        }

        @Override
        public CreateAudioTranscriptionsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateAudioTranscriptionsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateAudioTranscriptionsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
