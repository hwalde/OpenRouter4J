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
public final class ThreeDGenerationJobMetadataBounds extends JsonValue {

    private ThreeDGenerationJobMetadataBounds(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ThreeDGenerationJobMetadataBounds of(Object raw) {
        return raw == null ? null : new ThreeDGenerationJobMetadataBounds(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code min}, {@code null} (a list or map: empty) when absent
     */
    public List<Double> min() {
        return getList("min", Json.list(Json::number));
    }

    /**
     *
     *
     * @return JSON field {@code max}, {@code null} (a list or map: empty) when absent
     */
    public List<Double> max() {
        return getList("max", Json.list(Json::number));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code min}.  */
        public Builder min(List<Double> value) {
            Json.put(json, "min", value);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(Double... values) {
            Json.put(json, "min", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code min}.  */
        public Builder addMin(Double value) {
            Json.add(json, "min", value);
            return this;
        }

        /** Sets {@code max}.  */
        public Builder max(List<Double> value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sets {@code max}.  */
        public Builder max(Double... values) {
            Json.put(json, "max", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code max}.  */
        public Builder addMax(Double value) {
            Json.add(json, "max", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ThreeDGenerationJobMetadataBounds build() {

            return of(Json.copy(json));
        }
    }
}
