package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Latency percentiles in milliseconds over the last 30 minutes. Latency measures time to first token. Only visible when authenticated with an API key or cookie; returns null for unauthenticated requests.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PercentileStats extends JsonValue {

    private PercentileStats(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PercentileStats of(Object raw) {
        return raw == null ? null : new PercentileStats(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "p50") && Json.has(raw, "p75") && Json.has(raw, "p90") && Json.has(raw, "p99") && raw != null;
    }

    /**
     * Median (50th percentile)
     *
     * @return JSON field {@code p50}, {@code null} (a list or map: empty) when absent
     */
    public Double p50() {
        return get("p50", Json::number);
    }

    /**
     * 75th percentile
     *
     * @return JSON field {@code p75}, {@code null} (a list or map: empty) when absent
     */
    public Double p75() {
        return get("p75", Json::number);
    }

    /**
     * 90th percentile
     *
     * @return JSON field {@code p90}, {@code null} (a list or map: empty) when absent
     */
    public Double p90() {
        return get("p90", Json::number);
    }

    /**
     * 99th percentile
     *
     * @return JSON field {@code p99}, {@code null} (a list or map: empty) when absent
     */
    public Double p99() {
        return get("p99", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code p50}. Median (50th percentile) */
        public Builder p50(Double value) {
            Json.put(json, "p50", value);
            return this;
        }

        /** Sets {@code p50}. Median (50th percentile) */
        public Builder p50(double value) {
            Json.put(json, "p50", value);
            return this;
        }

        /** Sets {@code p75}. 75th percentile */
        public Builder p75(Double value) {
            Json.put(json, "p75", value);
            return this;
        }

        /** Sets {@code p75}. 75th percentile */
        public Builder p75(double value) {
            Json.put(json, "p75", value);
            return this;
        }

        /** Sets {@code p90}. 90th percentile */
        public Builder p90(Double value) {
            Json.put(json, "p90", value);
            return this;
        }

        /** Sets {@code p90}. 90th percentile */
        public Builder p90(double value) {
            Json.put(json, "p90", value);
            return this;
        }

        /** Sets {@code p99}. 99th percentile */
        public Builder p99(Double value) {
            Json.put(json, "p99", value);
            return this;
        }

        /** Sets {@code p99}. 99th percentile */
        public Builder p99(double value) {
            Json.put(json, "p99", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PercentileStats build() {

            Json.require(json, "p50");

            Json.require(json, "p75");

            Json.require(json, "p90");

            Json.require(json, "p99");

            return of(Json.copy(json));
        }
    }
}
