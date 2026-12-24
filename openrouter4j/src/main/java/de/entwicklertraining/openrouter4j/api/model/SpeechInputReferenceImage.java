package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Reference image. On its own it describes the desired voice (voice design); alongside an `input_audio` part it is a scene image describing the setting the cloned voice speaks in. At most one per request. Only routed to endpoints that support image references.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechInputReferenceImage extends JsonValue {

    private SpeechInputReferenceImage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInputReferenceImage of(Object raw) {
        return raw == null ? null : new SpeechInputReferenceImage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "image_url") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code image_url}, {@code null} (a list or map: empty) when absent
     */
    public SpeechInputReferenceImageInput imageUrl() {
        return get("image_url", SpeechInputReferenceImageInput::of);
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
            json.put("type", "image_url");
        }

        /** Sets {@code image_url}.  */
        public Builder imageUrl(SpeechInputReferenceImageInput value) {
            Json.put(json, "image_url", value);
            return this;
        }

        /** Sets {@code image_url}.  */
        public Builder imageUrl(UnaryOperator<SpeechInputReferenceImageInput.Builder> spec) {
            Json.put(json, "image_url", spec.apply(SpeechInputReferenceImageInput.builder()).build());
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

        public SpeechInputReferenceImage build() {

            Json.require(json, "image_url");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
