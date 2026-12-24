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
public final class DecisionsScoreQuestion extends JsonValue {

    private DecisionsScoreQuestion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsScoreQuestion of(Object raw) {
        return raw == null ? null : new DecisionsScoreQuestion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "score") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code criteria}, {@code null} (a list or map: empty) when absent
     */
    public List<DecisionsScoreQuestionCriteriaItem> criteria() {
        return getList("criteria", Json.list(DecisionsScoreQuestionCriteriaItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsScoreQuestionInstructions instructions() {
        return get("instructions", DecisionsScoreQuestionInstructions::of);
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
            json.put("type", "score");
        }

        /** Sets {@code criteria}.  */
        public Builder criteria(List<DecisionsScoreQuestionCriteriaItem> value) {
            Json.put(json, "criteria", value);
            return this;
        }

        /** Sets {@code criteria}.  */
        public Builder criteria(DecisionsScoreQuestionCriteriaItem... values) {
            Json.put(json, "criteria", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code criteria}.  */
        public Builder criteria(String... values) {
            Json.put(json, "criteria", java.util.Arrays.stream(values).map(DecisionsScoreQuestionCriteriaItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code criteria}.  */
        public Builder addCriteria(DecisionsScoreQuestionCriteriaItem value) {
            Json.add(json, "criteria", value);
            return this;
        }

        /** Adds one entry to {@code criteria}.  */
        public Builder addCriteria(String value) {
            Json.add(json, "criteria", DecisionsScoreQuestionCriteriaItem.of(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(DecisionsScoreQuestionInstructions value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(String value) {
            Json.put(json, "instructions", DecisionsScoreQuestionInstructions.of(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(Map<String, Object> value) {
            Json.put(json, "instructions", DecisionsScoreQuestionInstructions.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(List<Object> value) {
            Json.put(json, "instructions", DecisionsScoreQuestionInstructions.ofListObject(value));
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

        public DecisionsScoreQuestion build() {

            Json.require(json, "criteria");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
