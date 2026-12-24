package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A list of numbers. No current provider reads `criteria.null_threshold` on a list; setting it returns 400.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsV1MultiExtractNumberQuestion extends JsonValue {

    private DecisionsV1MultiExtractNumberQuestion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsV1MultiExtractNumberQuestion of(Object raw) {
        return raw == null ? null : new DecisionsV1MultiExtractNumberQuestion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "multi_extract_number") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code criteria}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsV1MultiExtractNumberQuestionCriteria criteria() {
        return get("criteria", DecisionsV1MultiExtractNumberQuestionCriteria::of);
    }

    /**
     * What the answer should contain.
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public String instructions() {
        return get("instructions", Json::string);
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
            json.put("type", "multi_extract_number");
        }

        /** Sets {@code criteria}.  */
        public Builder criteria(DecisionsV1MultiExtractNumberQuestionCriteria value) {
            Json.put(json, "criteria", value);
            return this;
        }

        /** Sets {@code criteria}.  */
        public Builder criteria(UnaryOperator<DecisionsV1MultiExtractNumberQuestionCriteria.Builder> spec) {
            Json.put(json, "criteria", spec.apply(DecisionsV1MultiExtractNumberQuestionCriteria.builder()).build());
            return this;
        }

        /** Sets {@code instructions}. What the answer should contain. */
        public Builder instructions(String value) {
            Json.put(json, "instructions", value);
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

        public DecisionsV1MultiExtractNumberQuestion build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
