package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Reference video input object
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechInputReferenceVideoInput extends JsonValue {

    private SpeechInputReferenceVideoInput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInputReferenceVideoInput of(Object raw) {
        return raw == null ? null : new SpeechInputReferenceVideoInput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "url") && raw != null;
    }

    /**
     * Public http(s) URL of the reference video. The provider downloads it; OpenRouter does not fetch it, and data URIs are rejected.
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

        /** Sets {@code url}. Public http(s) URL of the reference video. The provider downloads it; OpenRouter does not fetch it, and data URIs are rejected. */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechInputReferenceVideoInput build() {

            Json.require(json, "url");

            return of(Json.copy(json));
        }
    }
}
