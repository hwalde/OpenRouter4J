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
public final class RouterParams extends JsonValue {

    private RouterParams(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static RouterParams of(Object raw) {
        return raw == null ? null : new RouterParams(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code quality_floor}, {@code null} (a list or map: empty) when absent
     */
    public Double qualityFloor() {
        return get("quality_floor", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code throughput_floor}, {@code null} (a list or map: empty) when absent
     */
    public Double throughputFloor() {
        return get("throughput_floor", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code version_group}, {@code null} (a list or map: empty) when absent
     */
    public String versionGroup() {
        return get("version_group", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code quality_floor}.  */
        public Builder qualityFloor(Double value) {
            Json.put(json, "quality_floor", value);
            return this;
        }

        /** Sets {@code quality_floor}.  */
        public Builder qualityFloor(double value) {
            Json.put(json, "quality_floor", value);
            return this;
        }

        /** Sets {@code throughput_floor}.  */
        public Builder throughputFloor(Double value) {
            Json.put(json, "throughput_floor", value);
            return this;
        }

        /** Sets {@code throughput_floor}.  */
        public Builder throughputFloor(double value) {
            Json.put(json, "throughput_floor", value);
            return this;
        }

        /** Sets {@code version_group}.  */
        public Builder versionGroup(String value) {
            Json.put(json, "version_group", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public RouterParams build() {

            return of(Json.copy(json));
        }
    }
}
