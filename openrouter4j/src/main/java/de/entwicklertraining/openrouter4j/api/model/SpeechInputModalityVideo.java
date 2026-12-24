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
public final class SpeechInputModalityVideo extends JsonValue {

    private SpeechInputModalityVideo(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInputModalityVideo of(Object raw) {
        return raw == null ? null : new SpeechInputModalityVideo(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "video") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code supported_inputs}, {@code null} (a list or map: empty) when absent
     */
    public SpeechInputModalityVideoSupportedInputs supportedInputs() {
        return get("supported_inputs", SpeechInputModalityVideoSupportedInputs::of);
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
            json.put("type", "video");
        }

        /** Sets {@code supported_inputs}.  */
        public Builder supportedInputs(SpeechInputModalityVideoSupportedInputs value) {
            Json.put(json, "supported_inputs", value);
            return this;
        }

        /** Sets {@code supported_inputs}.  */
        public Builder supportedInputs(UnaryOperator<SpeechInputModalityVideoSupportedInputs.Builder> spec) {
            Json.put(json, "supported_inputs", spec.apply(SpeechInputModalityVideoSupportedInputs.builder()).build());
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

        public SpeechInputModalityVideo build() {

            Json.require(json, "supported_inputs");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
