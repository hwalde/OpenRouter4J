package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Selects every option in `criteria` that applies, possibly none, in one pass. Answered only by endpoints that serve it natively; every other endpoint rejects it with `400` before anything is sent upstream.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsMultiChoiceQuestion extends JsonValue {

    private DecisionsMultiChoiceQuestion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsMultiChoiceQuestion of(Object raw) {
        return raw == null ? null : new DecisionsMultiChoiceQuestion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "multi_choice") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code criteria}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, DecisionsMultiChoiceQuestionCriteriaValue> criteria() {
        return getMap("criteria", Json.map(DecisionsMultiChoiceQuestionCriteriaValue::of));
    }

    /**
     *
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsMultiChoiceQuestionInstructions instructions() {
        return get("instructions", DecisionsMultiChoiceQuestionInstructions::of);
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

        /** Sets {@code criteria}.  */
        public Builder criteria(Map<String, DecisionsMultiChoiceQuestionCriteriaValue> value) {
            Json.put(json, "criteria", value);
            return this;
        }

        /** Adds one entry to {@code criteria}.  */
        public Builder addCriteria(String key, DecisionsMultiChoiceQuestionCriteriaValue value) {
            Json.entry(json, "criteria", key, value);
            return this;
        }

        /** Adds one entry to {@code criteria}.  */
        public Builder addCriteria(String key, String value) {
            Json.entry(json, "criteria", key, DecisionsMultiChoiceQuestionCriteriaValue.of(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(DecisionsMultiChoiceQuestionInstructions value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(String value) {
            Json.put(json, "instructions", DecisionsMultiChoiceQuestionInstructions.of(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(Map<String, Object> value) {
            Json.put(json, "instructions", DecisionsMultiChoiceQuestionInstructions.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(List<Object> value) {
            Json.put(json, "instructions", DecisionsMultiChoiceQuestionInstructions.ofListObject(value));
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

        public DecisionsMultiChoiceQuestion build() {

            Json.require(json, "criteria");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
