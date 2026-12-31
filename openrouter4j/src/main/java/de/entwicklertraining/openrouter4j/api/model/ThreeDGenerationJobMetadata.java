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
public final class ThreeDGenerationJobMetadata extends JsonValue {

    private ThreeDGenerationJobMetadata(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ThreeDGenerationJobMetadata of(Object raw) {
        return raw == null ? null : new ThreeDGenerationJobMetadata(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code size_bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long sizeBytes() {
        return get("size_bytes", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code triangle_count}, {@code null} (a list or map: empty) when absent
     */
    public Long triangleCount() {
        return get("triangle_count", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code bounds}, {@code null} (a list or map: empty) when absent
     */
    public ThreeDGenerationJobMetadataBounds bounds() {
        return get("bounds", ThreeDGenerationJobMetadataBounds::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code size_bytes}.  */
        public Builder sizeBytes(Long value) {
            Json.put(json, "size_bytes", value);
            return this;
        }

        /** Sets {@code size_bytes}.  */
        public Builder sizeBytes(long value) {
            Json.put(json, "size_bytes", value);
            return this;
        }

        /** Sets {@code triangle_count}.  */
        public Builder triangleCount(Long value) {
            Json.put(json, "triangle_count", value);
            return this;
        }

        /** Sets {@code triangle_count}.  */
        public Builder triangleCount(long value) {
            Json.put(json, "triangle_count", value);
            return this;
        }

        /** Sets {@code bounds}.  */
        public Builder bounds(ThreeDGenerationJobMetadataBounds value) {
            Json.put(json, "bounds", value);
            return this;
        }

        /** Sets {@code bounds}.  */
        public Builder bounds(UnaryOperator<ThreeDGenerationJobMetadataBounds.Builder> spec) {
            Json.put(json, "bounds", spec.apply(ThreeDGenerationJobMetadataBounds.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ThreeDGenerationJobMetadata build() {

            return of(Json.copy(json));
        }
    }
}
