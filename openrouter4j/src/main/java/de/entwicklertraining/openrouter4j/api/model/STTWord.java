package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A timestamped word, returned when the provider includes word-level timestamps
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class STTWord extends JsonValue {

    private STTWord(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static STTWord of(Object raw) {
        return raw == null ? null : new STTWord(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "end") && Json.has(raw, "start") && Json.has(raw, "word") && raw != null;
    }

    /**
     * Zero-based audio channel index for the word, present when the provider transcribes channels separately
     *
     * @return JSON field {@code channel}, {@code null} (a list or map: empty) when absent
     */
    public Long channel() {
        return get("channel", Json::integer);
    }

    /**
     * Provider confidence for the word from 0 to 1, present when the provider returns per-word confidence
     *
     * @return JSON field {@code confidence}, {@code null} (a list or map: empty) when absent
     */
    public Double confidence() {
        return get("confidence", Json::number);
    }

    /**
     * Word end time in seconds
     *
     * @return JSON field {@code end}, {@code null} (a list or map: empty) when absent
     */
    public Double end() {
        return get("end", Json::number);
    }

    /**
     * Speaker index for the word, present when the provider returns diarization data
     *
     * @return JSON field {@code speaker}, {@code null} (a list or map: empty) when absent
     */
    public Long speaker() {
        return get("speaker", Json::integer);
    }

    /**
     * Provider speaker label for the word, present when the provider labels speakers with a string
     *
     * @return JSON field {@code speaker_label}, {@code null} (a list or map: empty) when absent
     */
    public String speakerLabel() {
        return get("speaker_label", Json::string);
    }

    /**
     * Word start time in seconds
     *
     * @return JSON field {@code start}, {@code null} (a list or map: empty) when absent
     */
    public Double start() {
        return get("start", Json::number);
    }

    /**
     * Kind of entry; omitted or "word" for spoken words, "audio_event" for non-speech sounds the provider tags with timestamps
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     * The transcribed word, or the event tag such as "(laughter)" when type is audio_event
     *
     * @return JSON field {@code word}, {@code null} (a list or map: empty) when absent
     */
    public String word() {
        return get("word", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code channel}. Zero-based audio channel index for the word, present when the provider transcribes channels separately */
        public Builder channel(Long value) {
            Json.put(json, "channel", value);
            return this;
        }

        /** Sets {@code channel}. Zero-based audio channel index for the word, present when the provider transcribes channels separately */
        public Builder channel(long value) {
            Json.put(json, "channel", value);
            return this;
        }

        /** Sets {@code confidence}. Provider confidence for the word from 0 to 1, present when the provider returns per-word confidence */
        public Builder confidence(Double value) {
            Json.put(json, "confidence", value);
            return this;
        }

        /** Sets {@code confidence}. Provider confidence for the word from 0 to 1, present when the provider returns per-word confidence */
        public Builder confidence(double value) {
            Json.put(json, "confidence", value);
            return this;
        }

        /** Sets {@code end}. Word end time in seconds */
        public Builder end(Double value) {
            Json.put(json, "end", value);
            return this;
        }

        /** Sets {@code end}. Word end time in seconds */
        public Builder end(double value) {
            Json.put(json, "end", value);
            return this;
        }

        /** Sets {@code speaker}. Speaker index for the word, present when the provider returns diarization data */
        public Builder speaker(Long value) {
            Json.put(json, "speaker", value);
            return this;
        }

        /** Sets {@code speaker}. Speaker index for the word, present when the provider returns diarization data */
        public Builder speaker(long value) {
            Json.put(json, "speaker", value);
            return this;
        }

        /** Sets {@code speaker_label}. Provider speaker label for the word, present when the provider labels speakers with a string */
        public Builder speakerLabel(String value) {
            Json.put(json, "speaker_label", value);
            return this;
        }

        /** Sets {@code start}. Word start time in seconds */
        public Builder start(Double value) {
            Json.put(json, "start", value);
            return this;
        }

        /** Sets {@code start}. Word start time in seconds */
        public Builder start(double value) {
            Json.put(json, "start", value);
            return this;
        }

        /** Sets {@code type}. Kind of entry; omitted or "word" for spoken words, "audio_event" for non-speech sounds the provider tags with timestamps */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code word}. The transcribed word, or the event tag such as "(laughter)" when type is audio_event */
        public Builder word(String value) {
            Json.put(json, "word", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public STTWord build() {

            Json.require(json, "end");

            Json.require(json, "start");

            Json.require(json, "word");

            return of(Json.copy(json));
        }
    }
}
