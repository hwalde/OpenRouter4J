package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * One billable pricing line for an image provider.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImagePricingEntry extends JsonValue {

    private ImagePricingEntry(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImagePricingEntry of(Object raw) {
        return raw == null ? null : new ImagePricingEntry(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "billable") && Json.has(raw, "cost_usd") && Json.has(raw, "unit") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code billable}, {@code null} (a list or map: empty) when absent
     */
    public String billable() {
        return get("billable", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code cost_usd}, {@code null} (a list or map: empty) when absent
     */
    public Double costUsd() {
        return get("cost_usd", Json::number);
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
     * @return JSON field {@code variant}, {@code null} (a list or map: empty) when absent
     */
    public String variant() {
        return get("variant", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code billable}.  */
        public Builder billable(String value) {
            Json.put(json, "billable", value);
            return this;
        }

        /** Sets {@code cost_usd}.  */
        public Builder costUsd(Double value) {
            Json.put(json, "cost_usd", value);
            return this;
        }

        /** Sets {@code cost_usd}.  */
        public Builder costUsd(double value) {
            Json.put(json, "cost_usd", value);
            return this;
        }

        /** Sets {@code unit}.  */
        public Builder unit(String value) {
            Json.put(json, "unit", value);
            return this;
        }

        /** Sets {@code variant}.  */
        public Builder variant(String value) {
            Json.put(json, "variant", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImagePricingEntry build() {

            Json.require(json, "billable");

            Json.require(json, "cost_usd");

            Json.require(json, "unit");

            return of(Json.copy(json));
        }
    }
}
