package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Another name for a `noul` question. It is answered exactly as `noul` and its answer has type `noul`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsV1PredicateQuestion extends JsonValue {

    private DecisionsV1PredicateQuestion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1PredicateQuestion of(Object raw) {
        return raw == null ? null : new DecisionsV1PredicateQuestion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "predicate") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code criteria}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsV1PredicateQuestionCriteria criteria() {
        return get("criteria", DecisionsV1PredicateQuestionCriteria::of);
    }

    /**
     *
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsV1PredicateQuestionInstructions instructions() {
        return get("instructions", DecisionsV1PredicateQuestionInstructions::of);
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
            json.put("type", "predicate");
        }

        /** Sets {@code criteria}.  */
        public Builder criteria(DecisionsV1PredicateQuestionCriteria value) {
            Json.put(json, "criteria", value);
            return this;
        }

        /** Sets {@code criteria}.  */
        public Builder criteria(UnaryOperator<DecisionsV1PredicateQuestionCriteria.Builder> spec) {
            Json.put(json, "criteria", spec.apply(DecisionsV1PredicateQuestionCriteria.builder()).build());
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(DecisionsV1PredicateQuestionInstructions value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(String value) {
            Json.put(json, "instructions", DecisionsV1PredicateQuestionInstructions.of(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(Map<String, Object> value) {
            Json.put(json, "instructions", DecisionsV1PredicateQuestionInstructions.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(List<Object> value) {
            Json.put(json, "instructions", DecisionsV1PredicateQuestionInstructions.ofListObject(value));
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

        public DecisionsV1PredicateQuestion build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
