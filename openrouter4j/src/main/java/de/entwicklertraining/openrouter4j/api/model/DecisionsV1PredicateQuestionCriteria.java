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
public final class DecisionsV1PredicateQuestionCriteria extends JsonValue {

    private DecisionsV1PredicateQuestionCriteria(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1PredicateQuestionCriteria of(Object raw) {
        return raw == null ? null : new DecisionsV1PredicateQuestionCriteria(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code false}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsV1PredicateQuestionCriteriaFalse false_() {
        return get("false", DecisionsV1PredicateQuestionCriteriaFalse::of);
    }

    /**
     *
     *
     * @return JSON field {@code true}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsV1PredicateQuestionCriteriaTrue true_() {
        return get("true", DecisionsV1PredicateQuestionCriteriaTrue::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code false}.  */
        public Builder false_(DecisionsV1PredicateQuestionCriteriaFalse value) {
            Json.put(json, "false", value);
            return this;
        }

        /** Sets {@code false}.  */
        public Builder false_(String value) {
            Json.put(json, "false", DecisionsV1PredicateQuestionCriteriaFalse.of(value));
            return this;
        }

        /** Sets {@code false}.  */
        public Builder false_(Map<String, Object> value) {
            Json.put(json, "false", DecisionsV1PredicateQuestionCriteriaFalse.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code false}.  */
        public Builder false_(List<Object> value) {
            Json.put(json, "false", DecisionsV1PredicateQuestionCriteriaFalse.ofListObject(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code false}. */
        public Builder false_Null() {
            json.put("false", JSONObject.NULL);
            return this;
        }

        /** Sets {@code true}.  */
        public Builder true_(DecisionsV1PredicateQuestionCriteriaTrue value) {
            Json.put(json, "true", value);
            return this;
        }

        /** Sets {@code true}.  */
        public Builder true_(String value) {
            Json.put(json, "true", DecisionsV1PredicateQuestionCriteriaTrue.of(value));
            return this;
        }

        /** Sets {@code true}.  */
        public Builder true_(Map<String, Object> value) {
            Json.put(json, "true", DecisionsV1PredicateQuestionCriteriaTrue.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code true}.  */
        public Builder true_(List<Object> value) {
            Json.put(json, "true", DecisionsV1PredicateQuestionCriteriaTrue.ofListObject(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code true}. */
        public Builder true_Null() {
            json.put("true", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsV1PredicateQuestionCriteria build() {

            return of(Json.copy(json));
        }
    }
}
