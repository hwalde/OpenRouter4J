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
public final class DecisionsChoiceAnswer extends JsonValue {

    private DecisionsChoiceAnswer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsChoiceAnswer of(Object raw) {
        return raw == null ? null : new DecisionsChoiceAnswer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "choice") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code choice}, {@code null} (a list or map: empty) when absent
     */
    public String choice() {
        return get("choice", Json::string);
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
     * Supporting excerpts for this answer, when available. An empty array means the provider returned no excerpts.
     *
     * @return JSON field {@code evidence}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsEvidence> evidence() {
        return getList("evidence", Json.list(DecisionsEvidence::of));
    }

    /**
     *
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
            json.put("type", "choice");
        }

        /** Sets {@code choice}.  */
        public Builder choice(String value) {
            Json.put(json, "choice", value);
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

        /** Adds one entry to {@code evidence}. Supporting excerpts for this answer, when available. An empty array means the provider returned no excerpts. */
        public Builder addEvidence(DecisionsEvidence value) {
            Json.add(json, "evidence", value);
            return this;
        }

        /** Adds one entry to {@code evidence}. Supporting excerpts for this answer, when available. An empty array means the provider returned no excerpts. */
        public Builder addEvidence(UnaryOperator<DecisionsEvidence.Builder> spec) {
            Json.add(json, "evidence", spec.apply(DecisionsEvidence.builder()).build());
            return this;
        }

        /** Sets {@code probabilities}.  */
        public Builder probabilities(Map<String, Double> value) {
            Json.put(json, "probabilities", value);
            return this;
        }

        /** Adds one entry to {@code probabilities}.  */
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

        public DecisionsChoiceAnswer build() {

            Json.require(json, "choice");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
