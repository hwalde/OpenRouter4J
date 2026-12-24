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
public final class BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample extends JsonValue {

    private BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "format", "pcm") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code bits_per_sample}, {@code null} (a list or map: empty) when absent
     */
    public Double bitsPerSample() {
        return get("bits_per_sample", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code channels}, {@code null} (a list or map: empty) when absent
     */
    public Long channels() {
        return get("channels", Json::integer);
    }

    /**
     * Base64-encoded PCM16 audio in the format the sibling fields give.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public String data() {
        return get("data", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    public String format() {
        return get("format", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code sample_rate}, {@code null} (a list or map: empty) when absent
     */
    public Long sampleRate() {
        return get("sample_rate", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("format", "pcm");
        }

        /** Sets {@code bits_per_sample}.  */
        public Builder bitsPerSample(Double value) {
            Json.put(json, "bits_per_sample", value);
            return this;
        }

        /** Sets {@code bits_per_sample}.  */
        public Builder bitsPerSample(double value) {
            Json.put(json, "bits_per_sample", value);
            return this;
        }

        /** Sets {@code channels}.  */
        public Builder channels(Long value) {
            Json.put(json, "channels", value);
            return this;
        }

        /** Sets {@code channels}.  */
        public Builder channels(long value) {
            Json.put(json, "channels", value);
            return this;
        }

        /** Sets {@code data}. Base64-encoded PCM16 audio in the format the sibling fields give. */
        public Builder data(String value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(String value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sets {@code sample_rate}.  */
        public Builder sampleRate(Long value) {
            Json.put(json, "sample_rate", value);
            return this;
        }

        /** Sets {@code sample_rate}.  */
        public Builder sampleRate(long value) {
            Json.put(json, "sample_rate", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample build() {

            Json.require(json, "bits_per_sample");

            Json.require(json, "channels");

            Json.require(json, "data");

            Json.require(json, "format");

            Json.require(json, "sample_rate");

            return of(Json.copy(json));
        }
    }
}
