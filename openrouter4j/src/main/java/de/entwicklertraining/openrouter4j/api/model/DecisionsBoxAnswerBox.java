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
public final class DecisionsBoxAnswerBox extends JsonValue {

    private DecisionsBoxAnswerBox(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DecisionsBoxAnswerBox of(Object raw) {
        return raw == null ? null : new DecisionsBoxAnswerBox(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "bottom") && Json.has(raw, "left") && Json.has(raw, "right") && Json.has(raw, "top") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code bottom}, {@code null} (a list or map: empty) when absent
     */
    public Double bottom() {
        return get("bottom", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code left}, {@code null} (a list or map: empty) when absent
     */
    public Double left() {
        return get("left", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code right}, {@code null} (a list or map: empty) when absent
     */
    public Double right() {
        return get("right", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code top}, {@code null} (a list or map: empty) when absent
     */
    public Double top() {
        return get("top", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code bottom}.  */
        public Builder bottom(Double value) {
            Json.put(json, "bottom", value);
            return this;
        }

        /** Sets {@code bottom}.  */
        public Builder bottom(double value) {
            Json.put(json, "bottom", value);
            return this;
        }

        /** Sets {@code left}.  */
        public Builder left(Double value) {
            Json.put(json, "left", value);
            return this;
        }

        /** Sets {@code left}.  */
        public Builder left(double value) {
            Json.put(json, "left", value);
            return this;
        }

        /** Sets {@code right}.  */
        public Builder right(Double value) {
            Json.put(json, "right", value);
            return this;
        }

        /** Sets {@code right}.  */
        public Builder right(double value) {
            Json.put(json, "right", value);
            return this;
        }

        /** Sets {@code top}.  */
        public Builder top(Double value) {
            Json.put(json, "top", value);
            return this;
        }

        /** Sets {@code top}.  */
        public Builder top(double value) {
            Json.put(json, "top", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DecisionsBoxAnswerBox build() {

            Json.require(json, "bottom");

            Json.require(json, "left");

            Json.require(json, "right");

            Json.require(json, "top");

            return of(Json.copy(json));
        }
    }
}
