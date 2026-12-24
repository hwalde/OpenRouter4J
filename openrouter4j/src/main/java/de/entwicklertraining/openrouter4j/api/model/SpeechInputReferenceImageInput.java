package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Reference image input object
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechInputReferenceImageInput extends JsonValue {

    private SpeechInputReferenceImageInput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInputReferenceImageInput of(Object raw) {
        return raw == null ? null : new SpeechInputReferenceImageInput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "url") && raw != null;
    }

    /**
     * JPEG, PNG, or WebP reference image as a base64 data URI or a public http(s) URL. Remote images are downloaded (15 MiB max) and forwarded as bytes, never as the URL.
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code url}. JPEG, PNG, or WebP reference image as a base64 data URI or a public http(s) URL. Remote images are downloaded (15 MiB max) and forwarded as bytes, never as the URL. */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechInputReferenceImageInput build() {

            Json.require(json, "url");

            return of(Json.copy(json));
        }
    }
}
