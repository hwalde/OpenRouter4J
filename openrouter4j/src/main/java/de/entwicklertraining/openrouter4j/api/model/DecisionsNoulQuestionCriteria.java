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
public final class DecisionsNoulQuestionCriteria extends JsonValue {

    private DecisionsNoulQuestionCriteria(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsNoulQuestionCriteria of(Object raw) {
        return raw == null ? null : new DecisionsNoulQuestionCriteria(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code false}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsNoulQuestionCriteriaFalse false_() {
        return get("false", DecisionsNoulQuestionCriteriaFalse::of);
    }

    /**
     *
     *
     * @return JSON field {@code true}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsNoulQuestionCriteriaTrue true_() {
        return get("true", DecisionsNoulQuestionCriteriaTrue::of);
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
        public Builder false_(DecisionsNoulQuestionCriteriaFalse value) {
            Json.put(json, "false", value);
            return this;
        }

        /** Sets {@code false}.  */
        public Builder false_(String value) {
            Json.put(json, "false", DecisionsNoulQuestionCriteriaFalse.of(value));
            return this;
        }

        /** Sets {@code false}.  */
        public Builder false_(Map<String, Object> value) {
            Json.put(json, "false", DecisionsNoulQuestionCriteriaFalse.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code false}.  */
        public Builder false_(List<Object> value) {
            Json.put(json, "false", DecisionsNoulQuestionCriteriaFalse.ofListObject(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code false}. */
        public Builder false_Null() {
            json.put("false", JSONObject.NULL);
            return this;
        }

        /** Sets {@code true}.  */
        public Builder true_(DecisionsNoulQuestionCriteriaTrue value) {
            Json.put(json, "true", value);
            return this;
        }

        /** Sets {@code true}.  */
        public Builder true_(String value) {
            Json.put(json, "true", DecisionsNoulQuestionCriteriaTrue.of(value));
            return this;
        }

        /** Sets {@code true}.  */
        public Builder true_(Map<String, Object> value) {
            Json.put(json, "true", DecisionsNoulQuestionCriteriaTrue.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code true}.  */
        public Builder true_(List<Object> value) {
            Json.put(json, "true", DecisionsNoulQuestionCriteriaTrue.ofListObject(value));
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

        public DecisionsNoulQuestionCriteria build() {

            return of(Json.copy(json));
        }
    }
}
