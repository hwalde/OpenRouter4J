package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A parameter that accepts any value within an inclusive numeric range.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class RangeCapability extends JsonValue {

    private RangeCapability(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static RangeCapability of(Object raw) {
        return raw == null ? null : new RangeCapability(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "range") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code max}, {@code null} (a list or map: empty) when absent
     */
    public Double max() {
        return get("max", Json::number);
    }

    /**
     * `input_references` only: largest accepted longer side of each reference image, in pixels. Absent when none is declared.
     *
     * @return JSON field {@code max_edge}, {@code null} (a list or map: empty) when absent
     */
    public Long maxEdge() {
        return get("max_edge", Json::integer);
    }

    /**
     * `input_references` only: largest accepted pixel count (width x height) of each reference image. Absent when none is declared.
     *
     * @return JSON field {@code max_pixels}, {@code null} (a list or map: empty) when absent
     */
    public Long maxPixels() {
        return get("max_pixels", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code min}, {@code null} (a list or map: empty) when absent
     */
    public Double min() {
        return get("min", Json::number);
    }

    /**
     * `input_references` only: smallest accepted shorter side of each reference image, in pixels. Absent when none is declared.
     *
     * @return JSON field {@code min_edge}, {@code null} (a list or map: empty) when absent
     */
    public Long minEdge() {
        return get("min_edge", Json::integer);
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
            json.put("type", "range");
        }

        /** Sets {@code max}.  */
        public Builder max(Double value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sets {@code max}.  */
        public Builder max(double value) {
            Json.put(json, "max", value);
            return this;
        }

        /** Sets {@code max_edge}. `input_references` only: largest accepted longer side of each reference image, in pixels. Absent when none is declared. */
        public Builder maxEdge(Long value) {
            Json.put(json, "max_edge", value);
            return this;
        }

        /** Sets {@code max_edge}. `input_references` only: largest accepted longer side of each reference image, in pixels. Absent when none is declared. */
        public Builder maxEdge(long value) {
            Json.put(json, "max_edge", value);
            return this;
        }

        /** Sets {@code max_pixels}. `input_references` only: largest accepted pixel count (width x height) of each reference image. Absent when none is declared. */
        public Builder maxPixels(Long value) {
            Json.put(json, "max_pixels", value);
            return this;
        }

        /** Sets {@code max_pixels}. `input_references` only: largest accepted pixel count (width x height) of each reference image. Absent when none is declared. */
        public Builder maxPixels(long value) {
            Json.put(json, "max_pixels", value);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(Double value) {
            Json.put(json, "min", value);
            return this;
        }

        /** Sets {@code min}.  */
        public Builder min(double value) {
            Json.put(json, "min", value);
            return this;
        }

        /** Sets {@code min_edge}. `input_references` only: smallest accepted shorter side of each reference image, in pixels. Absent when none is declared. */
        public Builder minEdge(Long value) {
            Json.put(json, "min_edge", value);
            return this;
        }

        /** Sets {@code min_edge}. `input_references` only: smallest accepted shorter side of each reference image, in pixels. Absent when none is declared. */
        public Builder minEdge(long value) {
            Json.put(json, "min_edge", value);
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

        public RangeCapability build() {

            Json.require(json, "max");

            Json.require(json, "min");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
