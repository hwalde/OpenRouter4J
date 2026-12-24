package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The full per-endpoint records for an image model.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ImageModelEndpointsResponse extends JsonValue {

    private ImageModelEndpointsResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ImageModelEndpointsResponse of(Object raw) {
        return raw == null ? null : new ImageModelEndpointsResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "endpoints") && Json.has(raw, "id") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code endpoints}, {@code null} (a list or map: empty) when absent
     */
    public List<ImageEndpoint> endpoints() {
        return getList("endpoints", Json.list(ImageEndpoint::of));
    }

    /**
     * Model slug
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code endpoints}.  */
        public Builder endpoints(List<ImageEndpoint> value) {
            Json.put(json, "endpoints", value);
            return this;
        }

        /** Sets {@code endpoints}.  */
        public Builder endpoints(ImageEndpoint... values) {
            Json.put(json, "endpoints", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code endpoints}.  */
        public Builder addEndpoint(ImageEndpoint value) {
            Json.add(json, "endpoints", value);
            return this;
        }

        /** Adds one entry to {@code endpoints}.  */
        public Builder addEndpoint(UnaryOperator<ImageEndpoint.Builder> spec) {
            Json.add(json, "endpoints", spec.apply(ImageEndpoint.builder()).build());
            return this;
        }

        /** Sets {@code id}. Model slug */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ImageModelEndpointsResponse build() {

            Json.require(json, "endpoints");

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}
