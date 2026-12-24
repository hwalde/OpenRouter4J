package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Audio input content item. Send either `input_audio` or `audio_url`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class InputAudio extends JsonValue {

    private InputAudio(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputAudio of(Object raw) {
        return raw == null ? null : new InputAudio(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "input_audio") && raw != null;
    }

    /**
     * Base64 audio data URL for WAV, MP3, MP4/M4A, WebM, Ogg, or raw PCM.
     *
     * @return JSON field {@code audio_url}, {@code null} (a list or map: empty) when absent
     */
    public String audioUrl() {
        return get("audio_url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    public ResponsesInputAudioFormat format() {
        return get("format", ResponsesInputAudioFormat::of);
    }

    /**
     *
     *
     * @return JSON field {@code input_audio}, {@code null} (a list or map: empty) when absent
     */
    public InputAudioInputAudio inputAudio() {
        return get("input_audio", InputAudioInputAudio::of);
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
            json.put("type", "input_audio");
        }

        /** Sets {@code audio_url}. Base64 audio data URL for WAV, MP3, MP4/M4A, WebM, Ogg, or raw PCM. */
        public Builder audioUrl(String value) {
            Json.put(json, "audio_url", value);
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(ResponsesInputAudioFormat value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(UnaryOperator<ResponsesInputAudioFormat.Builder> spec) {
            Json.put(json, "format", spec.apply(ResponsesInputAudioFormat.builder()).build());
            return this;
        }

        /** Sets {@code input_audio}.  */
        public Builder inputAudio(InputAudioInputAudio value) {
            Json.put(json, "input_audio", value);
            return this;
        }

        /** Sets {@code input_audio}.  */
        public Builder inputAudio(UnaryOperator<InputAudioInputAudio.Builder> spec) {
            Json.put(json, "input_audio", spec.apply(InputAudioInputAudio.builder()).build());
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

        public InputAudio build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
