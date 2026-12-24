package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Speech-to-text request input. Accepts a JSON body with input_audio containing base64-encoded audio or a URL the provider downloads.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class STTRequest extends JsonValue {

    private STTRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static STTRequest of(Object raw) {
        return raw == null ? null : new STTRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "input_audio") && Json.has(raw, "model") && raw != null;
    }

    /**
     * Label each word with the speaker who said it. Speaker labels are returned on the words array (speaker, speaker_label), so response_format must be "verbose_json" (a "json" request is rejected with a 400) and word timestamps are included even when timestamp_granularities omits "word". Only supported by some providers; the request is rejected with a 400 when the selected model cannot diarize. Providers may charge extra.
     *
     * @return JSON field {@code diarize}, {@code null} (a list or map: empty) when absent
     */
    public Boolean diarize() {
        return get("diarize", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code input_audio}, {@code null} (a list or map: empty) when absent
     */
    public STTInputAudio inputAudio() {
        return get("input_audio", STTInputAudio::of);
    }

    /**
     * Domain terms, names, or phrases to bias recognition toward. Only supported by some providers; the request is rejected with a 400 when the selected model cannot use keyterms. Providers may cap the number of terms or characters per term and may charge extra.
     *
     * @return JSON field {@code keyterms}, {@code null} (a list or map: empty) when absent
     */
    public List<String> keyterms() {
        return getList("keyterms", Json.list(Json::string));
    }

    /**
     * ISO-639-1 language code (e.g., "en", "ja"). Auto-detected if omitted.
     *
     * @return JSON field {@code language}, {@code null} (a list or map: empty) when absent
     */
    public String language() {
        return get("language", Json::string);
    }

    /**
     * STT model identifier
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * Context to guide transcription, such as domain vocabulary or a previous segment. Honored by OpenAI (except gpt-4o-transcribe-diarize), Azure OpenAI, Groq, Together, Alibaba, and AssemblyAI endpoints with prompted pricing configured. Other providers ignore it; use keyterms for supported keyword boosting. Takes precedence over provider-specific prompt options, including when empty.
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
    public STTRequestProvider provider() {
        return get("provider", STTRequestProvider::of);
    }

    /**
     * Output format. "json" (default) returns { text, usage }. "verbose_json" additionally returns task, language, duration, and segment-level timestamps; only supported by OpenAI-compatible providers.
     *
     * @return JSON field {@code response_format}, {@code null} (a list or map: empty) when absent
     */
    public String responseFormat() {
        return get("response_format", Json::string);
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
     * Sampling temperature for transcription
     *
     * @return JSON field {@code temperature}, {@code null} (a list or map: empty) when absent
     */
    public Double temperature() {
        return get("temperature", Json::number);
    }

    /**
     * Timestamp detail levels to include when response_format is "verbose_json". "segment" returns segment-level timestamps; "word" additionally returns word-level timestamps in the words array. Ignored unless response_format is "verbose_json".
     *
     * @return JSON field {@code timestamp_granularities}, {@code null} (a list or map: empty) when absent
     */
    public List<STTTimestampGranularity> timestampGranularities() {
        return getList("timestamp_granularities", Json.list(STTTimestampGranularity::of));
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public STTRequest build() {

            Json.require(json, "input_audio");

            Json.require(json, "model");

            return of(Json.copy(json));
        }
    }
}
