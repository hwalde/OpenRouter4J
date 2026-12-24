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
public final class SpeechTimestamp extends JsonValue {

    private SpeechTimestamp(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechTimestamp of(Object raw) {
        return raw == null ? null : new SpeechTimestamp(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "end") && Json.has(raw, "start") && Json.has(raw, "text") && raw != null;
    }

    /**
     * End time in seconds from the beginning of the audio
     *
     * @return JSON field {@code end}, {@code null} (a list or map: empty) when absent
     */
    public Double end() {
        return get("end", Json::number);
    }

    /**
     * Start time in seconds from the beginning of the audio
     *
     * @return JSON field {@code start}, {@code null} (a list or map: empty) when absent
     */
    public Double start() {
        return get("start", Json::number);
    }

    /**
     * The aligned input word or character (follows the input text, not normalized spoken text)
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code end}. End time in seconds from the beginning of the audio */
        public Builder end(Double value) {
            Json.put(json, "end", value);
            return this;
        }

        /** Sets {@code end}. End time in seconds from the beginning of the audio */
        public Builder end(double value) {
            Json.put(json, "end", value);
            return this;
        }

        /** Sets {@code start}. Start time in seconds from the beginning of the audio */
        public Builder start(Double value) {
            Json.put(json, "start", value);
            return this;
        }

        /** Sets {@code start}. Start time in seconds from the beginning of the audio */
        public Builder start(double value) {
            Json.put(json, "start", value);
            return this;
        }

        /** Sets {@code text}. The aligned input word or character (follows the input text, not normalized spoken text) */
        public Builder text(String value) {
            Json.put(json, "text", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechTimestamp build() {

            Json.require(json, "end");

            Json.require(json, "start");

            Json.require(json, "text");

            return of(Json.copy(json));
        }
    }
}
