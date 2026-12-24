package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * `references` is how many `video_url` parts a request may send. A video may come with `input_audio` clips, never with an image, but only on an endpoint that accepts both itself: the model lists each modality from any endpoint, so check the endpoint's own `audio` modality for its clip limit; and the request bills at the endpoint's video rate.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechInputModalityVideoSupportedInputs extends JsonValue {

    private SpeechInputModalityVideoSupportedInputs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInputModalityVideoSupportedInputs of(Object raw) {
        return raw == null ? null : new SpeechInputModalityVideoSupportedInputs(Json.wire(raw));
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

        public SpeechInputModalityVideoSupportedInputs build() {

            Json.require(json, "references");

            return of(Json.copy(json));
        }
    }
}
