package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Finds one target in an image in `state` and answers with one bounding box (`top`, `bottom`, `left`, `right` as fractions of the image). Served by TypeSafe Jev endpoints only; every other provider rejects a box question with `400` before anything is sent upstream.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DecisionsBoxQuestion extends JsonValue {

    private DecisionsBoxQuestion(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsBoxQuestion of(Object raw) {
        return raw == null ? null : new DecisionsBoxQuestion(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "box") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public DecisionsBoxQuestionInstructions instructions() {
        return get("instructions", DecisionsBoxQuestionInstructions::of);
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
            json.put("type", "box");
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(DecisionsBoxQuestionInstructions value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(String value) {
            Json.put(json, "instructions", DecisionsBoxQuestionInstructions.of(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(Map<String, Object> value) {
            Json.put(json, "instructions", DecisionsBoxQuestionInstructions.ofMapStringObject(value));
            return this;
        }

        /** Sets {@code instructions}.  */
        public Builder instructions(List<Object> value) {
            Json.put(json, "instructions", DecisionsBoxQuestionInstructions.ofListObject(value));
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

        public DecisionsBoxQuestion build() {

            Json.require(json, "instructions");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
