package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The `input` text.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechInputModalityText extends JsonValue {

    private SpeechInputModalityText(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechInputModalityText of(Object raw) {
        return raw == null ? null : new SpeechInputModalityText(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "text") && raw != null;
    }

    /**
     * `optional`: `input` may also be a multi-speaker turn array, which cannot be combined with `input_references`. `required`: `input` must be a turn array with at least two distinct voices. Absent: `input` is a string.
     *
     * @return JSON field {@code turns}, {@code null} (a list or map: empty) when absent
     */
    public String turns() {
        return get("turns", Json::string);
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
            json.put("type", "text");
        }

        /** Sets {@code turns}. `optional`: `input` may also be a multi-speaker turn array, which cannot be combined with `input_references`. `required`: `input` must be a turn array with at least two distinct voices. Absent: `input` is a string. */
        public Builder turns(String value) {
            Json.put(json, "turns", value);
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

        public SpeechInputModalityText build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
