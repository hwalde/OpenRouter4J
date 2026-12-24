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
public final class DecisionsMultiChoiceAnswer extends JsonValue {

    private DecisionsMultiChoiceAnswer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsMultiChoiceAnswer of(Object raw) {
        return raw == null ? null : new DecisionsMultiChoiceAnswer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "multi_choice") && raw != null;
    }

    /**
     * Every selected option key; empty when no option applies.
     *
     * @return JSON field {@code choices}, {@code null} (a list or map: empty) when absent
     */
    public List<String> choices() {
        return getList("choices", Json.list(Json::string));
    }

    /**
     * The probability that `choices` is exactly the right set.
     *
     * @return JSON field {@code confidence}, {@code null} (a list or map: empty) when absent
     */
    public Double confidence() {
        return get("confidence", Json::number);
    }

    /**
     * The probability that each option applies, judged on its own; they need not sum to 1.
     *
     * @return JSON field {@code probabilities}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Double> probabilities() {
        return getMap("probabilities", Json.map(Json::number));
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
            json.put("type", "multi_choice");
        }

        /** Sets {@code choices}. Every selected option key; empty when no option applies. */
        public Builder choices(List<String> value) {
            Json.put(json, "choices", value);
            return this;
        }

        /** Sets {@code choices}. Every selected option key; empty when no option applies. */
        public Builder choices(String... values) {
            Json.put(json, "choices", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code choices}. Every selected option key; empty when no option applies. */
        public Builder addChoice(String value) {
            Json.add(json, "choices", value);
            return this;
        }

        /** Sets {@code confidence}. The probability that `choices` is exactly the right set. */
        public Builder confidence(Double value) {
            Json.put(json, "confidence", value);
            return this;
        }

        /** Sets {@code confidence}. The probability that `choices` is exactly the right set. */
        public Builder confidence(double value) {
            Json.put(json, "confidence", value);
            return this;
        }

        /** Sets {@code probabilities}. The probability that each option applies, judged on its own; they need not sum to 1. */
        public Builder probabilities(Map<String, Double> value) {
            Json.put(json, "probabilities", value);
            return this;
        }

        /** Adds one entry to {@code probabilities}. The probability that each option applies, judged on its own; they need not sum to 1. */
        public Builder addProbability(String key, Double value) {
            Json.entry(json, "probabilities", key, value);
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

        public DecisionsMultiChoiceAnswer build() {

            Json.require(json, "choices");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
