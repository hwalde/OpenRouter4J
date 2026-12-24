package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A timestamped transcript segment, returned when response_format is verbose_json
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class STTSegment extends JsonValue {

    private STTSegment(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static STTSegment of(Object raw) {
        return raw == null ? null : new STTSegment(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "end") && Json.has(raw, "id") && Json.has(raw, "start") && Json.has(raw, "text") && raw != null;
    }

    /**
     * Average log probability of the segment
     *
     * @return JSON field {@code avg_logprob}, {@code null} (a list or map: empty) when absent
     */
    public Double avgLogprob() {
        return get("avg_logprob", Json::number);
    }

    /**
     * Zero-based audio channel index for the segment, present when the provider transcribes channels separately
     *
     * @return JSON field {@code channel}, {@code null} (a list or map: empty) when absent
     */
    public Long channel() {
        return get("channel", Json::integer);
    }

    /**
     * Compression ratio of the segment
     *
     * @return JSON field {@code compression_ratio}, {@code null} (a list or map: empty) when absent
     */
    public Double compressionRatio() {
        return get("compression_ratio", Json::number);
    }

    /**
     * Segment end time in seconds
     *
     * @return JSON field {@code end}, {@code null} (a list or map: empty) when absent
     */
    public Double end() {
        return get("end", Json::number);
    }

    /**
     * Segment index within the transcript
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public Long id() {
        return get("id", Json::integer);
    }

    /**
     * Probability the segment contains no speech
     *
     * @return JSON field {@code no_speech_prob}, {@code null} (a list or map: empty) when absent
     */
    public Double noSpeechProb() {
        return get("no_speech_prob", Json::number);
    }

    /**
     * Seek offset of the segment
     *
     * @return JSON field {@code seek}, {@code null} (a list or map: empty) when absent
     */
    public Long seek() {
        return get("seek", Json::integer);
    }

    /**
     * Speaker index for the segment, present when the provider returns diarization data
     *
     * @return JSON field {@code speaker}, {@code null} (a list or map: empty) when absent
     */
    public Long speaker() {
        return get("speaker", Json::integer);
    }

    /**
     * Provider speaker label for the segment, present when the provider labels speakers with a string
     *
     * @return JSON field {@code speaker_label}, {@code null} (a list or map: empty) when absent
     */
    public String speakerLabel() {
        return get("speaker_label", Json::string);
    }

    /**
     * Segment start time in seconds
     *
     * @return JSON field {@code start}, {@code null} (a list or map: empty) when absent
     */
    public Double start() {
        return get("start", Json::number);
    }

    /**
     * Temperature used for the segment
     *
     * @return JSON field {@code temperature}, {@code null} (a list or map: empty) when absent
     */
    public Double temperature() {
        return get("temperature", Json::number);
    }

    /**
     * Transcribed text of the segment
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
    }

    /**
     * Token IDs of the segment
     *
     * @return JSON field {@code tokens}, {@code null} (a list or map: empty) when absent
     */
    public List<Long> tokens() {
        return getList("tokens", Json.list(Json::integer));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code avg_logprob}. Average log probability of the segment */
        public Builder avgLogprob(Double value) {
            Json.put(json, "avg_logprob", value);
            return this;
        }

        /** Sets {@code avg_logprob}. Average log probability of the segment */
        public Builder avgLogprob(double value) {
            Json.put(json, "avg_logprob", value);
            return this;
        }

        /** Sets {@code channel}. Zero-based audio channel index for the segment, present when the provider transcribes channels separately */
        public Builder channel(Long value) {
            Json.put(json, "channel", value);
            return this;
        }

        /** Sets {@code channel}. Zero-based audio channel index for the segment, present when the provider transcribes channels separately */
        public Builder channel(long value) {
            Json.put(json, "channel", value);
            return this;
        }

        /** Sets {@code compression_ratio}. Compression ratio of the segment */
        public Builder compressionRatio(Double value) {
            Json.put(json, "compression_ratio", value);
            return this;
        }

        /** Sets {@code compression_ratio}. Compression ratio of the segment */
        public Builder compressionRatio(double value) {
            Json.put(json, "compression_ratio", value);
            return this;
        }

        /** Sets {@code end}. Segment end time in seconds */
        public Builder end(Double value) {
            Json.put(json, "end", value);
            return this;
        }

        /** Sets {@code end}. Segment end time in seconds */
        public Builder end(double value) {
            Json.put(json, "end", value);
            return this;
        }

        /** Sets {@code id}. Segment index within the transcript */
        public Builder id(Long value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code id}. Segment index within the transcript */
        public Builder id(long value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code no_speech_prob}. Probability the segment contains no speech */
        public Builder noSpeechProb(Double value) {
            Json.put(json, "no_speech_prob", value);
            return this;
        }

        /** Sets {@code no_speech_prob}. Probability the segment contains no speech */
        public Builder noSpeechProb(double value) {
            Json.put(json, "no_speech_prob", value);
            return this;
        }

        /** Sets {@code seek}. Seek offset of the segment */
        public Builder seek(Long value) {
            Json.put(json, "seek", value);
            return this;
        }

        /** Sets {@code seek}. Seek offset of the segment */
        public Builder seek(long value) {
            Json.put(json, "seek", value);
            return this;
        }

        /** Sets {@code speaker}. Speaker index for the segment, present when the provider returns diarization data */
        public Builder speaker(Long value) {
            Json.put(json, "speaker", value);
            return this;
        }

        /** Sets {@code speaker}. Speaker index for the segment, present when the provider returns diarization data */
        public Builder speaker(long value) {
            Json.put(json, "speaker", value);
            return this;
        }

        /** Sets {@code speaker_label}. Provider speaker label for the segment, present when the provider labels speakers with a string */
        public Builder speakerLabel(String value) {
            Json.put(json, "speaker_label", value);
            return this;
        }

        /** Sets {@code start}. Segment start time in seconds */
        public Builder start(Double value) {
            Json.put(json, "start", value);
            return this;
        }

        /** Sets {@code start}. Segment start time in seconds */
        public Builder start(double value) {
            Json.put(json, "start", value);
            return this;
        }

        /** Sets {@code temperature}. Temperature used for the segment */
        public Builder temperature(Double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code temperature}. Temperature used for the segment */
        public Builder temperature(double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code text}. Transcribed text of the segment */
        public Builder text(String value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets {@code tokens}. Token IDs of the segment */
        public Builder tokens(List<Long> value) {
            Json.put(json, "tokens", value);
            return this;
        }

        /** Sets {@code tokens}. Token IDs of the segment */
        public Builder tokens(Long... values) {
            Json.put(json, "tokens", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tokens}. Token IDs of the segment */
        public Builder addToken(Long value) {
            Json.add(json, "tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public STTSegment build() {

            Json.require(json, "end");

            Json.require(json, "id");

            Json.require(json, "start");

            Json.require(json, "text");

            return of(Json.copy(json));
        }
    }
}
