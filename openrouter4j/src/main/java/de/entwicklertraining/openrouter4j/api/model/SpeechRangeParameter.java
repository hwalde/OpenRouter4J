package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The accepted `speed` range. Absent: the provider documents no range; some providers still forward `speed`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SpeechRangeParameter extends JsonValue {

    private SpeechRangeParameter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SpeechRangeParameter of(Object raw) {
        return raw == null ? null : new SpeechRangeParameter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "range") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code max}, {@code null} (a list or map: empty) when absent
     */
    public Double max() {
        return get("max", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code min}, {@code null} (a list or map: empty) when absent
     */
    public Double min() {
        return get("min", Json::number);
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
            json.put("type", "range");
        }

        /** Sets {@code max}.  */
        public Builder max(Double value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sets {@code max}.  */
        public Builder max(double value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(Double value) {
            Json.put(json, "min", value);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(double value) {
            Json.put(json, "min", value);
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

        public SpeechRangeParameter build() {

            Json.require(json, "max");

            Json.require(json, "min");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
