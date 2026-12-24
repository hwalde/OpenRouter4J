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
public final class DecisionsNoulQuestion extends JsonValue {

    private DecisionsNoulQuestion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsNoulQuestion of(Object raw) {
        return raw == null ? null : new DecisionsNoulQuestion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "noul") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code criteria}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsNoulQuestionCriteria criteria() {
        return get("criteria", DecisionsNoulQuestionCriteria::of);
    }

    /**
     *
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsNoulQuestionInstructions instructions() {
        return get("instructions", DecisionsNoulQuestionInstructions::of);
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

        /** Sets {@code criteria}.  */
        public Builder criteria(DecisionsNoulQuestionCriteria value) {
            Json.put(json, "criteria", value);
            return this;
        }

        /** Sets {@code criteria}.  */
        public Builder criteria(UnaryOperator<DecisionsNoulQuestionCriteria.Builder> spec) {
            Json.put(json, "criteria", spec.apply(DecisionsNoulQuestionCriteria.builder()).build());
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(DecisionsNoulQuestionInstructions value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(String value) {
            Json.put(json, "instructions", DecisionsNoulQuestionInstructions.of(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(Map<String, Object> value) {
            Json.put(json, "instructions", DecisionsNoulQuestionInstructions.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(List<Object> value) {
            Json.put(json, "instructions", DecisionsNoulQuestionInstructions.ofListObject(value));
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

        public DecisionsNoulQuestion build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
