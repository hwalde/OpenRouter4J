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
public final class SpeechInputModalityImageSupportedInputs extends JsonValue {

    private SpeechInputModalityImageSupportedInputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInputModalityImageSupportedInputs of(Object raw) {
        return raw == null ? null : new SpeechInputModalityImageSupportedInputs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "references") && raw != null;
    }

    /**
     * `required`: an image reference is accepted only together with an audio reference. `excluded`: only without one. Absent: either.
     *
     * @return JSON field {@code audio}, {@code null} (a list or map: empty) when absent
     */
    public String audio() {
        return get("audio", Json::string);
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

        /** Sets {@code audio}. `required`: an image reference is accepted only together with an audio reference. `excluded`: only without one. Absent: either. */
        public Builder audio(String value) {
            Json.put(json, "audio", value);
            return this;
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

        public SpeechInputModalityImageSupportedInputs build() {

            Json.require(json, "references");

            return of(Json.copy(json));
        }
    }
}
