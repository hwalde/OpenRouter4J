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
public final class DecisionsScoreAnswer extends JsonValue {

    private DecisionsScoreAnswer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsScoreAnswer of(Object raw) {
        return raw == null ? null : new DecisionsScoreAnswer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "score") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code confidence}, or {@code null} when absent
     */
    public Double confidence() {
        return get("confidence", Json::number);
    }

    /**
     * Supporting excerpts for this answer, when available. An empty array means the provider returned no excerpts.
     *
     * @return JSON field {@code evidence}, or {@code null} when absent
     */
    public List<DecisionsEvidence> evidence() {
        return get("evidence", Json.list(DecisionsEvidence::of));
    }

    /**
     *
     *
     * @return JSON field {@code legend}, or {@code null} when absent
     */
    public Map<String, DecisionsScoreAnswerLegendValue> legend() {
        return get("legend", Json.map(DecisionsScoreAnswerLegendValue::of));
    }

    /**
     *
     *
     * @return JSON field {@code probabilities}, or {@code null} when absent
     */
    public Map<String, Double> probabilities() {
        return get("probabilities", Json.map(Json::number));
    }

    /**
     *
     *
     * @return JSON field {@code score}, or {@code null} when absent
     */
    public Double score() {
        return get("score", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code type}, or {@code null} when absent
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
            json.put("type", "score");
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

        /** Sets {@code evidence}. Supporting excerpts for this answer, when available. An empty array means the provider returned no excerpts. */
        public Builder evidence(List<DecisionsEvidence> value) {
            Json.put(json, "evidence", value);
            return this;
        }

        /** Sets {@code evidence}. Supporting excerpts for this answer, when available. An empty array means the provider returned no excerpts. */
        public Builder evidence(DecisionsEvidence... values) {
            Json.put(json, "evidence", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code legend}.  */
        public Builder legend(Map<String, DecisionsScoreAnswerLegendValue> value) {
            Json.put(json, "legend", value);
            return this;
        }

        /** Sets {@code probabilities}.  */
        public Builder probabilities(Map<String, Double> value) {
            Json.put(json, "probabilities", value);
            return this;
        }

        /** Sets {@code score}.  */
        public Builder score(Double value) {
            Json.put(json, "score", value);
            return this;
        }

        /** Sets {@code score}.  */
        public Builder score(double value) {
            Json.put(json, "score", value);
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

        public DecisionsScoreAnswer build() {

            Json.require(json, "score");

            Json.require(json, "type");

            return of(json);
        }
    }
}
