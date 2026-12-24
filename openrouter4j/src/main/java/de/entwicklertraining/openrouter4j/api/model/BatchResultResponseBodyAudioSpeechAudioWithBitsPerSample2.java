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
public final class BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2 extends JsonValue {

    private BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2 of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2(Json.wire(raw));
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
     * @return JSON field {@code byte_length}, {@code null} (a list or map: empty) when absent
     */
    public Long byteLength() {
        return get("byte_length", Json::integer);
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

    /**
     *
     *
     * @return JSON field {@code sha256}, {@code null} (a list or map: empty) when absent
     */
    public String sha256() {
        return get("sha256", Json::string);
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

        /** Sets {@code byte_length}.  */
        public Builder byteLength(Long value) {
            Json.put(json, "byte_length", value);
            return this;
        }

        /** Sets {@code byte_length}.  */
        public Builder byteLength(long value) {
            Json.put(json, "byte_length", value);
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

        /** Sets {@code sha256}.  */
        public Builder sha256(String value) {
            Json.put(json, "sha256", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyAudioSpeechAudioWithBitsPerSample2 build() {

            Json.require(json, "bits_per_sample");

            Json.require(json, "byte_length");

            Json.require(json, "channels");

            Json.require(json, "format");

            Json.require(json, "sample_rate");

            Json.require(json, "sha256");

            return of(Json.copy(json));
        }
    }
}
