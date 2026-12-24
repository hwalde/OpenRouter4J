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
public final class BatchResultResponseBodyAudioSpeech extends JsonValue {

    private BatchResultResponseBodyAudioSpeech(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyAudioSpeech of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyAudioSpeech(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "object", "audio.speech") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code audio}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyAudioSpeechAudio audio() {
        return get("audio", BatchResultResponseBodyAudioSpeechAudio::of);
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
     *
     *
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return get("object", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public BatchResultResponseBodyAudioSpeechUsage usage() {
        return get("usage", BatchResultResponseBodyAudioSpeechUsage::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("object", "audio.speech");
        }

        /** Sets {@code audio}.  */
        public Builder audio(BatchResultResponseBodyAudioSpeechAudio value) {
            Json.put(json, "audio", value);
            return this;
        }

        /** Sets {@code audio}.  */
        public Builder audio(BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample value) {
            Json.put(json, "audio", BatchResultResponseBodyAudioSpeechAudio.of(value));
            return this;
        }

        /** Sets {@code audio}.  */
        public Builder audio(BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2 value) {
            Json.put(json, "audio", BatchResultResponseBodyAudioSpeechAudio.of(value));
            return this;
        }

        /** Sets {@code model}.  */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code object}.  */
        public Builder object(String value) {
            Json.put(json, "object", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(BatchResultResponseBodyAudioSpeechUsage value) {
            Json.put(json, "usage", value);
            return this;
        }

        /** Sets {@code usage}.  */
        public Builder usage(UnaryOperator<BatchResultResponseBodyAudioSpeechUsage.Builder> spec) {
            Json.put(json, "usage", spec.apply(BatchResultResponseBodyAudioSpeechUsage.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyAudioSpeech build() {

            Json.require(json, "audio");

            Json.require(json, "model");

            Json.require(json, "object");

            Json.require(json, "usage");

            return of(Json.copy(json));
        }
    }
}
