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
public final class DecisionsBoxAnswer extends JsonValue {

    private DecisionsBoxAnswer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsBoxAnswer of(Object raw) {
        return raw == null ? null : new DecisionsBoxAnswer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "box") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code box}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsBoxAnswerBox box() {
        return get("box", DecisionsBoxAnswerBox::of);
    }

    /**
     *
     *
     * @return JSON field {@code confidence}, {@code null} (a list or map: empty) when absent
     */
    public Double confidence() {
        return get("confidence", Json::number);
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
            json.put("type", "box");
        }

        /** Sets {@code box}.  */
        public Builder box(DecisionsBoxAnswerBox value) {
            Json.put(json, "box", value);
            return this;
        }

        /** Sets {@code box}.  */
        public Builder box(UnaryOperator<DecisionsBoxAnswerBox.Builder> spec) {
            Json.put(json, "box", spec.apply(DecisionsBoxAnswerBox.builder()).build());
            return this;
        }

        /** Sets {@code confidence}.  */
        public Builder confidence(Double value) {
            Json.put(json, "confidence", value);
            return this;
        }

        /** Sets {@code confidence}.  */
        public Builder confidence(double value) {
            Json.put(json, "confidence", value);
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

        public DecisionsBoxAnswer build() {

            Json.require(json, "box");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
