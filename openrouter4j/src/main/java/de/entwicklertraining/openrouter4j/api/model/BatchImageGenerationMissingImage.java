package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An image the provider returned that OpenRouter could not store. It is not billed.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchImageGenerationMissingImage extends JsonValue {

    private BatchImageGenerationMissingImage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchImageGenerationMissingImage of(Object raw) {
        return raw == null ? null : new BatchImageGenerationMissingImage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "index") && Json.has(raw, "message") && raw != null;
    }

    /**
     * Position of the image among the images returned for this request, from 0
     *
     * @return JSON field {@code index}, {@code null} (a list or map: empty) when absent
     */
    public Long index() {
        return get("index", Json::integer);
    }

    /**
     * Why the image is missing
     *
     * @return JSON field {@code message}, {@code null} (a list or map: empty) when absent
     */
    public String message() {
        return get("message", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code index}. Position of the image among the images returned for this request, from 0 */
        public Builder index(Long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code index}. Position of the image among the images returned for this request, from 0 */
        public Builder index(long value) {
            Json.put(json, "index", value);
            return this;
        }

        /** Sets {@code message}. Why the image is missing */
        public Builder message(String value) {
            Json.put(json, "message", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchImageGenerationMissingImage build() {

            Json.require(json, "index");

            Json.require(json, "message");

            return of(Json.copy(json));
        }
    }
}
