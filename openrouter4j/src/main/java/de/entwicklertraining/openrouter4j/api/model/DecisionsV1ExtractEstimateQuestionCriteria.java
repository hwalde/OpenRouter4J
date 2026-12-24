package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Settings for this value type. `type` and `instructions` stay on the question, and `multi_extract_*` criteria take no `items`: the question type sets the item type.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsV1ExtractEstimateQuestionCriteria extends JsonValue {

    private DecisionsV1ExtractEstimateQuestionCriteria(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1ExtractEstimateQuestionCriteria of(Object raw) {
        return raw == null ? null : new DecisionsV1ExtractEstimateQuestionCriteria(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "max") && Json.has(raw, "min") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code max}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsV1ExtractEstimateQuestionCriteriaMax max() {
        return get("max", DecisionsV1ExtractEstimateQuestionCriteriaMax::of);
    }

    /**
     *
     *
     * @return JSON field {@code min}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsV1ExtractEstimateQuestionCriteriaMin min() {
        return get("min", DecisionsV1ExtractEstimateQuestionCriteriaMin::of);
    }

    /**
     * Not read on this field type: no model takes a null threshold here, and a request that sets it fails with a 400.
     *
     * @return JSON field {@code null_threshold}, {@code null} (a list or map: empty) when absent
     */
    public Double nullThreshold() {
        return get("null_threshold", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code scale}, {@code null} (a list or map: empty) when absent
     */
    public String scale() {
        return get("scale", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code step}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsV1ExtractEstimateQuestionCriteriaStep step() {
        return get("step", DecisionsV1ExtractEstimateQuestionCriteriaStep::of);
    }

    /**
     * Unit label for the value.
     *
     * @return JSON field {@code unit}, {@code null} (a list or map: empty) when absent
     */
    public String unit() {
        return get("unit", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code max}.  */
        public Builder max(DecisionsV1ExtractEstimateQuestionCriteriaMax value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sets {@code max}.  */
        public Builder max(Double value) {
            Json.put(json, "max", DecisionsV1ExtractEstimateQuestionCriteriaMax.of(value));
            return this;
        }

        /** Sets {@code max}.  */
        public Builder max(double value) {
            Json.put(json, "max", DecisionsV1ExtractEstimateQuestionCriteriaMax.of((Double) value));
            return this;
        }

        /** Sets {@code max}.  */
        public Builder max(String value) {
            Json.put(json, "max", DecisionsV1ExtractEstimateQuestionCriteriaMax.of(value));
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(DecisionsV1ExtractEstimateQuestionCriteriaMin value) {
            Json.put(json, "min", value);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(Double value) {
            Json.put(json, "min", DecisionsV1ExtractEstimateQuestionCriteriaMin.of(value));
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(double value) {
            Json.put(json, "min", DecisionsV1ExtractEstimateQuestionCriteriaMin.of((Double) value));
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(String value) {
            Json.put(json, "min", DecisionsV1ExtractEstimateQuestionCriteriaMin.of(value));
            return this;
        }

        /** Sets {@code null_threshold}. Not read on this field type: no model takes a null threshold here, and a request that sets it fails with a 400. */
        public Builder nullThreshold(Double value) {
            Json.put(json, "null_threshold", value);
            return this;
        }

        /** Sets {@code null_threshold}. Not read on this field type: no model takes a null threshold here, and a request that sets it fails with a 400. */
        public Builder nullThreshold(double value) {
            Json.put(json, "null_threshold", value);
            return this;
        }

        /** Sets {@code scale}.  */
        public Builder scale(String value) {
            Json.put(json, "scale", value);
            return this;
        }

        /** Sets {@code step}.  */
        public Builder step(DecisionsV1ExtractEstimateQuestionCriteriaStep value) {
            Json.put(json, "step", value);
            return this;
        }

        /** Sets {@code step}.  */
        public Builder step(Double value) {
            Json.put(json, "step", DecisionsV1ExtractEstimateQuestionCriteriaStep.of(value));
            return this;
        }

        /** Sets {@code step}.  */
        public Builder step(double value) {
            Json.put(json, "step", DecisionsV1ExtractEstimateQuestionCriteriaStep.of((Double) value));
            return this;
        }

        /** Sets {@code step}.  */
        public Builder step(String value) {
            Json.put(json, "step", DecisionsV1ExtractEstimateQuestionCriteriaStep.of(value));
            return this;
        }

        /** Sets {@code unit}. Unit label for the value. */
        public Builder unit(String value) {
            Json.put(json, "unit", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsV1ExtractEstimateQuestionCriteria build() {

            Json.require(json, "max");

            Json.require(json, "min");

            return of(Json.copy(json));
        }
    }
}
