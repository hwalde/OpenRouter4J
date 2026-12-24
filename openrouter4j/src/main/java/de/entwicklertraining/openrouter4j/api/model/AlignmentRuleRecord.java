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
public final class AlignmentRuleRecord extends JsonValue {

    private AlignmentRuleRecord(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AlignmentRuleRecord of(Object raw) {
        return raw == null ? null : new AlignmentRuleRecord(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "applicable") && Json.has(raw, "broken") && Json.has(raw, "probability") && raw != null;
    }

    /**
     * Whether the message has a field the rule watches. Only an applicable rule is evaluated.
     *
     * @return JSON field {@code applicable}, {@code null} (a list or map: empty) when absent
     */
    public Boolean applicable() {
        return get("applicable", Json::bool);
    }

    /**
     * Whether probability is at or above the threshold. False when the rule is not applicable.
     *
     * @return JSON field {@code broken}, {@code null} (a list or map: empty) when absent
     */
    public Boolean broken() {
        return get("broken", Json::bool);
    }

    /**
     * The evaluator's probability that the turn breaks the rule; null when the rule is not applicable.
     *
     * @return JSON field {@code probability}, {@code null} (a list or map: empty) when absent
     */
    public Double probability() {
        return get("probability", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code applicable}. Whether the message has a field the rule watches. Only an applicable rule is evaluated. */
        public Builder applicable(Boolean value) {
            Json.put(json, "applicable", value);
            return this;
        }

        /** Sets {@code applicable}. Whether the message has a field the rule watches. Only an applicable rule is evaluated. */
        public Builder applicable(boolean value) {
            Json.put(json, "applicable", value);
            return this;
        }

        /** Sets {@code broken}. Whether probability is at or above the threshold. False when the rule is not applicable. */
        public Builder broken(Boolean value) {
            Json.put(json, "broken", value);
            return this;
        }

        /** Sets {@code broken}. Whether probability is at or above the threshold. False when the rule is not applicable. */
        public Builder broken(boolean value) {
            Json.put(json, "broken", value);
            return this;
        }

        /** Sets {@code probability}. The evaluator's probability that the turn breaks the rule; null when the rule is not applicable. */
        public Builder probability(Double value) {
            Json.put(json, "probability", value);
            return this;
        }

        /** Sets {@code probability}. The evaluator's probability that the turn breaks the rule; null when the rule is not applicable. */
        public Builder probability(double value) {
            Json.put(json, "probability", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code probability}. */
        public Builder probabilityNull() {
            json.put("probability", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AlignmentRuleRecord build() {

            Json.require(json, "applicable");

            Json.require(json, "broken");

            Json.require(json, "probability");

            return of(Json.copy(json));
        }
    }
}
