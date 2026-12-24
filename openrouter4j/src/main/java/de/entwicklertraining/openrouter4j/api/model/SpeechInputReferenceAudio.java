package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Reference audio input for stateless voice cloning. Up to three parts per request; the Nth audio part is addressable from `input` as `&#64;AudioN` on providers that support multiple references.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechInputReferenceAudio extends JsonValue {

    private SpeechInputReferenceAudio(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInputReferenceAudio of(Object raw) {
        return raw == null ? null : new SpeechInputReferenceAudio(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "input_audio") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code input_audio}, {@code null} (a list or map: empty) when absent
     */
    public SpeechInputReferenceAudioInput inputAudio() {
        return get("input_audio", SpeechInputReferenceAudioInput::of);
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

        /** Sets {@code input_audio}.  */
        public Builder inputAudio(SpeechInputReferenceAudioInput value) {
            Json.put(json, "input_audio", value);
            return this;
        }

        /** Sets {@code input_audio}.  */
        public Builder inputAudio(UnaryOperator<SpeechInputReferenceAudioInput.Builder> spec) {
            Json.put(json, "input_audio", spec.apply(SpeechInputReferenceAudioInput.builder()).build());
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

        public SpeechInputReferenceAudio build() {

            Json.require(json, "input_audio");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
