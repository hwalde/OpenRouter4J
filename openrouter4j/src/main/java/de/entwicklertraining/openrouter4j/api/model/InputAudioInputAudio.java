package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Base64 audio with its container format or raw PCM sample rate.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class InputAudioInputAudio extends JsonValue {

    private InputAudioInputAudio(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputAudioInputAudio of(Object raw) {
        return raw == null ? null : new InputAudioInputAudio(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "data") && Json.has(raw, "format") && raw != null;
    }

    /**
     *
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
     * Sample rate in Hz. Required only for raw PCM.
     *
     * @return JSON field {@code sample_rate}, {@code null} (a list or map: empty) when absent
     */
    public Object sampleRate() {
        return get("sample_rate", Json::any);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code data}.  */
        public Builder data(String value) {
            Json.put(json, "data", value);
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(String value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sets {@code sample_rate}. Sample rate in Hz. Required only for raw PCM. */
        public Builder sampleRate(Object value) {
            Json.put(json, "sample_rate", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code sample_rate}. */
        public Builder sampleRateNull() {
            json.put("sample_rate", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public InputAudioInputAudio build() {

            Json.require(json, "data");

            Json.require(json, "format");

            return of(Json.copy(json));
        }
    }
}
