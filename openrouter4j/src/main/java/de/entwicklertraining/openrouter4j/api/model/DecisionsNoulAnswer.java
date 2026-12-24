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
public final class DecisionsNoulAnswer extends JsonValue {

    private DecisionsNoulAnswer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsNoulAnswer of(Object raw) {
        return raw == null ? null : new DecisionsNoulAnswer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "noul") && raw != null;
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
     * @return JSON field {@code noul}, {@code null} (a list or map: empty) when absent
     */
    public Double noul() {
        return get("noul", Json::number);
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
            json.put("type", "noul");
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

        /** Sets {@code noul}.  */
        public Builder noul(Double value) {
            Json.put(json, "noul", value);
            return this;
        }

        /** Sets {@code noul}.  */
        public Builder noul(double value) {
            Json.put(json, "noul", value);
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

        public DecisionsNoulAnswer build() {

            Json.require(json, "noul");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
