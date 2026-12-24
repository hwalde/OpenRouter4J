package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * `enum` lists the documented voices in `values`; some providers also accept voice IDs not listed there (custom or cloned voices). `unknown` means the field is accepted but no voices are listed.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechVoiceParameter extends JsonValue {

    private SpeechVoiceParameter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechVoiceParameter of(Object raw) {
        return raw == null ? null : new SpeechVoiceParameter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "enum", "unknown") && raw != null;
    }

    /**
     * `excluded`: `voice` is rejected when the request also sends a nonempty `input_references`. Absent: they can be combined.
     *
     * @return JSON field {@code references}, {@code null} (a list or map: empty) when absent
     */
    public String references() {
        return get("references", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code values}, {@code null} (a list or map: empty) when absent
     */
    public List<String> values() {
        return getList("values", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code references}. `excluded`: `voice` is rejected when the request also sends a nonempty `input_references`. Absent: they can be combined. */
        public Builder references(String value) {
            Json.put(json, "references", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code values}.  */
        public Builder values(List<String> value) {
            Json.put(json, "values", value);
            return this;
        }

        /** Sets {@code values}.  */
        public Builder values(String... values) {
            Json.put(json, "values", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code values}.  */
        public Builder addValue(String value) {
            Json.add(json, "values", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SpeechVoiceParameter build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
