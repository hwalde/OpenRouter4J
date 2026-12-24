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
public final class DecisionsChoiceQuestion extends JsonValue {

    private DecisionsChoiceQuestion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsChoiceQuestion of(Object raw) {
        return raw == null ? null : new DecisionsChoiceQuestion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "choice") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code criteria}, or {@code null} when absent
     */
    public Map<String, DecisionsChoiceQuestionCriteriaValue> criteria() {
        return get("criteria", Json.map(DecisionsChoiceQuestionCriteriaValue::of));
    }

    /**
     *
     *
     * @return JSON field {@code instructions}, or {@code null} when absent
     */
    public DecisionsChoiceQuestionInstructions instructions() {
        return get("instructions", DecisionsChoiceQuestionInstructions::of);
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
            json.put("type", "choice");
        }

        /** Sets {@code criteria}.  */
        public Builder criteria(Map<String, DecisionsChoiceQuestionCriteriaValue> value) {
            Json.put(json, "criteria", value);
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(DecisionsChoiceQuestionInstructions value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(String value) {
            Json.put(json, "instructions", DecisionsChoiceQuestionInstructions.of(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(Map<String, Object> value) {
            Json.put(json, "instructions", DecisionsChoiceQuestionInstructions.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(List<Object> value) {
            Json.put(json, "instructions", DecisionsChoiceQuestionInstructions.ofListObject(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code instructions}. */
        public Builder instructionsNull() {
            json.put("instructions", JSONObject.NULL);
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

        public DecisionsChoiceQuestion build() {

            Json.require(json, "criteria");

            Json.require(json, "type");

            return of(json);
        }
    }
}
