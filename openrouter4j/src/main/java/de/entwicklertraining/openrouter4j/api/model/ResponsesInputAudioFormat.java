package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Raw PCM requires the source sample rate in Hz. Encoded containers carry their own sample rate.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ResponsesInputAudioFormat extends JsonValue {

    private ResponsesInputAudioFormat(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ResponsesInputAudioFormat of(Object raw) {
        return raw == null ? null : new ResponsesInputAudioFormat(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "audio/wav", "audio/mpeg", "audio/mp4", "audio/webm", "audio/ogg", "audio/pcm") && raw != null;
    }

    /**
     * Sample rate in Hz. Required only for raw PCM.
     *
     * @return JSON field {@code sample_rate}, {@code null} (a list or map: empty) when absent
     */
    public Long sampleRate() {
        return get("sample_rate", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code sample_rate}. Sample rate in Hz. Required only for raw PCM. */
        public Builder sampleRate(Long value) {
            Json.put(json, "sample_rate", value);
            return this;
        }

        /** Sets {@code sample_rate}. Sample rate in Hz. Required only for raw PCM. */
        public Builder sampleRate(long value) {
            Json.put(json, "sample_rate", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ResponsesInputAudioFormat build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
