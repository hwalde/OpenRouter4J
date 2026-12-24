package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Static predicted output content. Supported models can use this to reduce latency when much of the response is known in advance.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class Prediction extends JsonValue {

    private Prediction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Prediction of(Object raw) {
        return raw == null ? null : new Prediction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "content") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public PredictionContent content() {
        return get("content", PredictionContent::of);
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
            json.put("type", "content");
        }

        /** Sets {@code content}.  */
        public Builder content(PredictionContent value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(String value) {
            Json.put(json, "content", PredictionContent.of(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(List<PredictionContentText> value) {
            Json.put(json, "content", PredictionContent.ofListPredictionContentText(value));
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(PredictionContentText... values) {
            Json.put(json, "content", PredictionContent.ofListPredictionContentText(java.util.Arrays.asList(values)));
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

        public Prediction build() {

            Json.require(json, "content");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
