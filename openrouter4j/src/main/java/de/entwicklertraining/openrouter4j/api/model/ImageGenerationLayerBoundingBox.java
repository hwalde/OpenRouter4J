package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Where a layer sits on the base image
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageGenerationLayerBoundingBox extends JsonValue {

    private ImageGenerationLayerBoundingBox(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageGenerationLayerBoundingBox of(Object raw) {
        return raw == null ? null : new ImageGenerationLayerBoundingBox(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "absolute") && Json.has(raw, "normalized") && raw != null;
    }

    /**
     * Layer box in pixels of the base image, as `[x_min, y_min, x_max, y_max]`
     *
     * @return JSON field {@code absolute}, {@code null} (a list or map: empty) when absent
     */
    public List<Long> absolute() {
        return getList("absolute", Json.list(Json::integer));
    }

    /**
     * Layer box scaled to 0-1000 on each axis, as `[x_min, y_min, x_max, y_max]`
     *
     * @return JSON field {@code normalized}, {@code null} (a list or map: empty) when absent
     */
    public List<Long> normalized() {
        return getList("normalized", Json.list(Json::integer));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code absolute}. Layer box in pixels of the base image, as `[x_min, y_min, x_max, y_max]` */
        public Builder absolute(List<Long> value) {
            Json.put(json, "absolute", value);
            return this;
        }

        /** Sets {@code absolute}. Layer box in pixels of the base image, as `[x_min, y_min, x_max, y_max]` */
        public Builder absolute(Long... values) {
            Json.put(json, "absolute", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code absolute}. Layer box in pixels of the base image, as `[x_min, y_min, x_max, y_max]` */
        public Builder addAbsolute(Long value) {
            Json.add(json, "absolute", value);
            return this;
        }

        /** Sets {@code normalized}. Layer box scaled to 0-1000 on each axis, as `[x_min, y_min, x_max, y_max]` */
        public Builder normalized(List<Long> value) {
            Json.put(json, "normalized", value);
            return this;
        }

        /** Sets {@code normalized}. Layer box scaled to 0-1000 on each axis, as `[x_min, y_min, x_max, y_max]` */
        public Builder normalized(Long... values) {
            Json.put(json, "normalized", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code normalized}. Layer box scaled to 0-1000 on each axis, as `[x_min, y_min, x_max, y_max]` */
        public Builder addNormalized(Long value) {
            Json.add(json, "normalized", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageGenerationLayerBoundingBox build() {

            Json.require(json, "absolute");

            Json.require(json, "normalized");

            return of(Json.copy(json));
        }
    }
}
