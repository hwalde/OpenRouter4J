package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Accepted width and height of each image; both sides must be in range
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ModelInputModalityV2ImageSupportedInputsSideLength extends JsonValue {

    private ModelInputModalityV2ImageSupportedInputsSideLength(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelInputModalityV2ImageSupportedInputsSideLength of(Object raw) {
        return raw == null ? null : new ModelInputModalityV2ImageSupportedInputsSideLength(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "integer") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code max}, {@code null} (a list or map: empty) when absent
     */
    public Long max() {
        return get("max", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code min}, {@code null} (a list or map: empty) when absent
     */
    public Long min() {
        return get("min", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code unit}, {@code null} (a list or map: empty) when absent
     */
    public String unit() {
        return get("unit", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "integer");
        }

        /** Sets {@code max}.  */
        public Builder max(Long value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sets {@code max}.  */
        public Builder max(long value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(Long value) {
            Json.put(json, "min", value);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(long value) {
            Json.put(json, "min", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code unit}.  */
        public Builder unit(String value) {
            Json.put(json, "unit", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelInputModalityV2ImageSupportedInputsSideLength build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
