package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Audio input fetched by the provider from a URL
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class STTUrlInputAudio extends JsonValue {

    private STTUrlInputAudio(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static STTUrlInputAudio of(Object raw) {
        return raw == null ? null : new STTUrlInputAudio(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "url") && raw != null;
    }

    /**
     * Audio format of the file at the URL. Defaults to the extension of the URL path; required when the path has no extension.
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    public String format() {
        return get("format", Json::string);
    }

    /**
     * Publicly reachable http(s) URL of the audio file. The provider downloads it directly, so the inline upload size limit does not apply. Only supported by some providers.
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

        /** Sets {@code format}. Audio format of the file at the URL. Defaults to the extension of the URL path; required when the path has no extension. */
        public Builder format(String value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sets {@code url}. Publicly reachable http(s) URL of the audio file. The provider downloads it directly, so the inline upload size limit does not apply. Only supported by some providers. */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public STTUrlInputAudio build() {

            Json.require(json, "url");

            return of(Json.copy(json));
        }
    }
}
