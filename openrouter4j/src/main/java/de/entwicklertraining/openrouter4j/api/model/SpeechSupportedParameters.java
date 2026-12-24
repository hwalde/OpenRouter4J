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
public final class SpeechSupportedParameters extends JsonValue {

    private SpeechSupportedParameters(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechSupportedParameters of(Object raw) {
        return raw == null ? null : new SpeechSupportedParameters(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public SpeechUnknownParameter instructions() {
        return get("instructions", SpeechUnknownParameter::of);
    }

    /**
     *
     *
     * @return JSON field {@code response_format}, {@code null} (a list or map: empty) when absent
     */
    public SpeechEnumParameter responseFormat() {
        return get("response_format", SpeechEnumParameter::of);
    }

    /**
     * Present when the endpoint accepts `separate_tracks` (split one audio clip into speech, sound effect and music tracks). Absent: track separation is not supported.
     *
     * @return JSON field {@code separate_tracks}, {@code null} (a list or map: empty) when absent
     */
    public SpeechUnknownParameter separateTracks() {
        return get("separate_tracks", SpeechUnknownParameter::of);
    }

    /**
     *
     *
     * @return JSON field {@code speed}, {@code null} (a list or map: empty) when absent
     */
    public SpeechRangeParameter speed() {
        return get("speed", SpeechRangeParameter::of);
    }

    /**
     * The `stream_format` values the endpoint supports (`audio`, `sse`).
     *
     * @return JSON field {@code stream_format}, {@code null} (a list or map: empty) when absent
     */
    public SpeechEnumParameter streamFormat() {
        return get("stream_format", SpeechEnumParameter::of);
    }

    /**
     * The `timestamp_granularities` values the endpoint can return (`word`, `character`). Absent: timings are not supported.
     *
     * @return JSON field {@code timestamp_granularities}, {@code null} (a list or map: empty) when absent
     */
    public SpeechEnumParameter timestampGranularities() {
        return get("timestamp_granularities", SpeechEnumParameter::of);
    }

    /**
     *
     *
     * @return JSON field {@code voice}, {@code null} (a list or map: empty) when absent
     */
    public SpeechVoiceParameter voice() {
        return get("voice", SpeechVoiceParameter::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(SpeechUnknownParameter value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(UnaryOperator<SpeechUnknownParameter.Builder> spec) {
            Json.put(json, "instructions", spec.apply(SpeechUnknownParameter.builder()).build());
            return this;
        }

        /** Sets {@code response_format}.  */
        public Builder responseFormat(SpeechEnumParameter value) {
            Json.put(json, "response_format", value);
            return this;
        }

        /** Sets {@code response_format}.  */
        public Builder responseFormat(UnaryOperator<SpeechEnumParameter.Builder> spec) {
            Json.put(json, "response_format", spec.apply(SpeechEnumParameter.builder()).build());
            return this;
        }

        /** Sets {@code separate_tracks}. Present when the endpoint accepts `separate_tracks` (split one audio clip into speech, sound effect and music tracks). Absent: track separation is not supported. */
        public Builder separateTracks(SpeechUnknownParameter value) {
            Json.put(json, "separate_tracks", value);
            return this;
        }

        /** Sets {@code separate_tracks}. Present when the endpoint accepts `separate_tracks` (split one audio clip into speech, sound effect and music tracks). Absent: track separation is not supported. */
        public Builder separateTracks(UnaryOperator<SpeechUnknownParameter.Builder> spec) {
            Json.put(json, "separate_tracks", spec.apply(SpeechUnknownParameter.builder()).build());
            return this;
        }

        /** Sets {@code speed}.  */
        public Builder speed(SpeechRangeParameter value) {
            Json.put(json, "speed", value);
            return this;
        }

        /** Sets {@code speed}.  */
        public Builder speed(UnaryOperator<SpeechRangeParameter.Builder> spec) {
            Json.put(json, "speed", spec.apply(SpeechRangeParameter.builder()).build());
            return this;
        }

        /** Sets {@code stream_format}. The `stream_format` values the endpoint supports (`audio`, `sse`). */
        public Builder streamFormat(SpeechEnumParameter value) {
            Json.put(json, "stream_format", value);
            return this;
        }

        /** Sets {@code stream_format}. The `stream_format` values the endpoint supports (`audio`, `sse`). */
        public Builder streamFormat(UnaryOperator<SpeechEnumParameter.Builder> spec) {
            Json.put(json, "stream_format", spec.apply(SpeechEnumParameter.builder()).build());
            return this;
        }

        /** Sets {@code timestamp_granularities}. The `timestamp_granularities` values the endpoint can return (`word`, `character`). Absent: timings are not supported. */
        public Builder timestampGranularities(SpeechEnumParameter value) {
            Json.put(json, "timestamp_granularities", value);
            return this;
        }

        /** Sets {@code timestamp_granularities}. The `timestamp_granularities` values the endpoint can return (`word`, `character`). Absent: timings are not supported. */
        public Builder timestampGranularities(UnaryOperator<SpeechEnumParameter.Builder> spec) {
            Json.put(json, "timestamp_granularities", spec.apply(SpeechEnumParameter.builder()).build());
            return this;
        }

        /** Sets {@code voice}.  */
        public Builder voice(SpeechVoiceParameter value) {
            Json.put(json, "voice", value);
            return this;
        }

        /** Sets {@code voice}.  */
        public Builder voice(UnaryOperator<SpeechVoiceParameter.Builder> spec) {
            Json.put(json, "voice", spec.apply(SpeechVoiceParameter.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechSupportedParameters build() {

            return of(Json.copy(json));
        }
    }
}
