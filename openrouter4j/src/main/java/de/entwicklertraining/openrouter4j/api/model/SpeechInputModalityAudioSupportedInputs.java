package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * `references` is how many audio clips a request may send. With more than one, some providers require the text to address every clip with an `&#64;AudioN` placeholder. An endpoint may accept a clip only for voice cloning, only for `separate_tracks`, or both: check `supported_parameters` for `separate_tracks` and `voice` before cloning a voice.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechInputModalityAudioSupportedInputs extends JsonValue {

    private SpeechInputModalityAudioSupportedInputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInputModalityAudioSupportedInputs of(Object raw) {
        return raw == null ? null : new SpeechInputModalityAudioSupportedInputs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "references") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code references}, {@code null} (a list or map: empty) when absent
     */
    public SpeechReferenceCount references() {
        return get("references", SpeechReferenceCount::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code references}.  */
        public Builder references(SpeechReferenceCount value) {
            Json.put(json, "references", value);
            return this;
        }

        /** Sets {@code references}.  */
        public Builder references(UnaryOperator<SpeechReferenceCount.Builder> spec) {
            Json.put(json, "references", spec.apply(SpeechReferenceCount.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechInputModalityAudioSupportedInputs build() {

            Json.require(json, "references");

            return of(Json.copy(json));
        }
    }
}
