package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Largest accepted combined size of all decoded images in one request
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ModelInputModalityV2ImageSupportedInputsMaxTotalContentSizeBytes extends JsonValue {

    private ModelInputModalityV2ImageSupportedInputsMaxTotalContentSizeBytes(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ModelInputModalityV2ImageSupportedInputsMaxTotalContentSizeBytes of(Object raw) {
        return raw == null ? null : new ModelInputModalityV2ImageSupportedInputsMaxTotalContentSizeBytes(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "value") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code unit}, {@code null} (a list or map: empty) when absent
     */
    public String unit() {
        return get("unit", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public Long value() {
        return get("value", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code unit}.  */
        public Builder unit(String value) {
            Json.put(json, "unit", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(Long value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(long value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ModelInputModalityV2ImageSupportedInputsMaxTotalContentSizeBytes build() {

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}
