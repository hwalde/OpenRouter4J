package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * STT response containing transcribed text and optional usage statistics
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class STTResponse extends JsonValue {

    private STTResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static STTResponse of(Object raw) {
        return raw == null ? null : new STTResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "text") && raw != null;
    }

    /**
     * Provider confidence for the whole transcript from 0 to 1, present when response_format is verbose_json and the provider scores the full transcript
     *
     * @return JSON field {@code confidence}, {@code null} (a list or map: empty) when absent
     */
    public Double confidence() {
        return get("confidence", Json::number);
    }

    /**
     * Duration of the input audio in seconds, present when response_format is verbose_json
     *
     * @return JSON field {@code duration}, {@code null} (a list or map: empty) when absent
     */
    public Double duration() {
        return get("duration", Json::number);
    }

    /**
     * Detected entities with character offsets into text, present when the provider runs entity detection
     *
     * @return JSON field {@code entities}, {@code null} (a list or map: empty) when absent
     */
    public List<STTEntity> entities() {
        return getList("entities", Json.list(STTEntity::of));
    }

    /**
     * Detected or forced language, present when response_format is verbose_json
     *
     * @return JSON field {@code language}, {@code null} (a list or map: empty) when absent
     */
    public String language() {
        return get("language", Json::string);
    }

    /**
     * Provider confidence in the detected language from 0 to 1, present when response_format is verbose_json and the provider scores language detection
     *
     * @return JSON field {@code language_confidence}, {@code null} (a list or map: empty) when absent
     */
    public Double languageConfidence() {
        return get("language_confidence", Json::number);
    }

    /**
     * Timestamped transcript segments, present when response_format is verbose_json
     *
     * @return JSON field {@code segments}, {@code null} (a list or map: empty) when absent
     */
    public List<STTSegment> segments() {
        return getList("segments", Json.list(STTSegment::of));
    }

    /**
     * The task performed, present when response_format is verbose_json
     *
     * @return JSON field {@code task}, {@code null} (a list or map: empty) when absent
     */
    public String task() {
        return get("task", Json::string);
    }

    /**
     * The transcribed text
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public STTUsage usage() {
        return get("usage", STTUsage::of);
    }

    /**
     * Timestamped words, present when the provider returns word-level timestamps
     *
     * @return JSON field {@code words}, {@code null} (a list or map: empty) when absent
     */
    public List<STTWord> words() {
        return getList("words", Json.list(STTWord::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code confidence}. Provider confidence for the whole transcript from 0 to 1, present when response_format is verbose_json and the provider scores the full transcript */
        public Builder confidence(Double value) {
            Json.put(json, "confidence", value);
            return this;
        }

        /** Sets {@code confidence}. Provider confidence for the whole transcript from 0 to 1, present when response_format is verbose_json and the provider scores the full transcript */
        public Builder confidence(double value) {
            Json.put(json, "confidence", value);
            return this;
        }

        /** Sets {@code duration}. Duration of the input audio in seconds, present when response_format is verbose_json */
        public Builder duration(Double value) {
            Json.put(json, "duration", value);
            return this;
        }

        /** Sets {@code duration}. Duration of the input audio in seconds, present when response_format is verbose_json */
        public Builder duration(double value) {
            Json.put(json, "duration", value);
            return this;
        }

        /** Sets {@code entities}. Detected entities with character offsets into text, present when the provider runs entity detection */
        public Builder entities(List<STTEntity> value) {
            Json.put(json, "entities", value);
            return this;
        }

        /** Sets {@code entities}. Detected entities with character offsets into text, present when the provider runs entity detection */
        public Builder entities(STTEntity... values) {
            Json.put(json, "entities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code entities}. Detected entities with character offsets into text, present when the provider runs entity detection */
        public Builder addEntity(STTEntity value) {
            Json.add(json, "entities", value);
            return this;
        }

        /** Adds one entry to {@code entities}. Detected entities with character offsets into text, present when the provider runs entity detection */
        public Builder addEntity(UnaryOperator<STTEntity.Builder> spec) {
            Json.add(json, "entities", spec.apply(STTEntity.builder()).build());
            return this;
        }

        /** Sets {@code language}. Detected or forced language, present when response_format is verbose_json */
        public Builder language(String value) {
            Json.put(json, "language", value);
            return this;
        }

        /** Sets {@code language_confidence}. Provider confidence in the detected language from 0 to 1, present when response_format is verbose_json and the provider scores language detection */
        public Builder languageConfidence(Double value) {
            Json.put(json, "language_confidence", value);
            return this;
        }

        /** Sets {@code language_confidence}. Provider confidence in the detected language from 0 to 1, present when response_format is verbose_json and the provider scores language detection */
        public Builder languageConfidence(double value) {
            Json.put(json, "language_confidence", value);
            return this;
        }

        /** Sets {@code segments}. Timestamped transcript segments, present when response_format is verbose_json */
        public Builder segments(List<STTSegment> value) {
            Json.put(json, "segments", value);
            return this;
        }

        /** Sets {@code segments}. Timestamped transcript segments, present when response_format is verbose_json */
        public Builder segments(STTSegment... values) {
            Json.put(json, "segments", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code segments}. Timestamped transcript segments, present when response_format is verbose_json */
        public Builder addSegment(STTSegment value) {
            Json.add(json, "segments", value);
            return this;
        }

        /** Adds one entry to {@code segments}. Timestamped transcript segments, present when response_format is verbose_json */
        public Builder addSegment(UnaryOperator<STTSegment.Builder> spec) {
            Json.add(json, "segments", spec.apply(STTSegment.builder()).build());
            return this;
        }

        /** Sets {@code task}. The task performed, present when response_format is verbose_json */
        public Builder task(String value) {
            Json.put(json, "task", value);
            return this;
        }

        /** Sets {@code text}. The transcribed text */
        public Builder text(String value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(STTUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<STTUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(STTUsage.builder()).build());
            return this;
        }

        /** Sets {@code words}. Timestamped words, present when the provider returns word-level timestamps */
        public Builder words(List<STTWord> value) {
            Json.put(json, "words", value);
            return this;
        }

        /** Sets {@code words}. Timestamped words, present when the provider returns word-level timestamps */
        public Builder words(STTWord... values) {
            Json.put(json, "words", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code words}. Timestamped words, present when the provider returns word-level timestamps */
        public Builder addWord(STTWord value) {
            Json.add(json, "words", value);
            return this;
        }

        /** Adds one entry to {@code words}. Timestamped words, present when the provider returns word-level timestamps */
        public Builder addWord(UnaryOperator<STTWord.Builder> spec) {
            Json.add(json, "words", spec.apply(STTWord.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public STTResponse build() {

            Json.require(json, "text");

            return of(Json.copy(json));
        }
    }
}
