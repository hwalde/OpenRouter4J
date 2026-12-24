package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Usage and cost information for the video generation. Available once the job has completed.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VideoGenerationUsage extends JsonValue {

    private VideoGenerationUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoGenerationUsage of(Object raw) {
        return raw == null ? null : new VideoGenerationUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * The cost of the video generation in USD.
     *
     * @return JSON field {@code cost}, {@code null} (a list or map: empty) when absent
     */
    public Double cost() {
        return get("cost", Json::number);
    }

    /**
     * Whether the request was made using a Bring Your Own Key configuration.
     *
     * @return JSON field {@code is_byok}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isByok() {
        return get("is_byok", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code cost}. The cost of the video generation in USD. */
        public Builder cost(Double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sets {@code cost}. The cost of the video generation in USD. */
        public Builder cost(double value) {
            Json.put(json, "cost", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code cost}. */
        public Builder costNull() {
            json.put("cost", JSONObject.NULL);
            return this;
        }

        /** Sets {@code is_byok}. Whether the request was made using a Bring Your Own Key configuration. */
        public Builder isByok(Boolean value) {
            Json.put(json, "is_byok", value);
            return this;
        }

        /** Sets {@code is_byok}. Whether the request was made using a Bring Your Own Key configuration. */
        public Builder isByok(boolean value) {
            Json.put(json, "is_byok", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoGenerationUsage build() {

            return of(Json.copy(json));
        }
    }
}
