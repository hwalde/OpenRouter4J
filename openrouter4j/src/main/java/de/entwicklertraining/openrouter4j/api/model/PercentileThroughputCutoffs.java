package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Percentile-based throughput cutoffs. All specified cutoffs must be met for an endpoint to be preferred.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PercentileThroughputCutoffs extends JsonValue {

    private PercentileThroughputCutoffs(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PercentileThroughputCutoffs of(Object raw) {
        return raw == null ? null : new PercentileThroughputCutoffs(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Minimum p50 throughput (tokens/sec)
     *
     * @return JSON field {@code p50}, {@code null} (a list or map: empty) when absent
     */
    public Double p50() {
        return get("p50", Json::number);
    }

    /**
     * Minimum p75 throughput (tokens/sec)
     *
     * @return JSON field {@code p75}, {@code null} (a list or map: empty) when absent
     */
    public Double p75() {
        return get("p75", Json::number);
    }

    /**
     * Minimum p90 throughput (tokens/sec)
     *
     * @return JSON field {@code p90}, {@code null} (a list or map: empty) when absent
     */
    public Double p90() {
        return get("p90", Json::number);
    }

    /**
     * Minimum p99 throughput (tokens/sec)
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

        /** Sets {@code p50}. Minimum p50 throughput (tokens/sec) */
        public Builder p50(Double value) {
            Json.put(json, "p50", value);
            return this;
        }

        /** Sets {@code p50}. Minimum p50 throughput (tokens/sec) */
        public Builder p50(double value) {
            Json.put(json, "p50", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code p50}. */
        public Builder p50Null() {
            json.put("p50", JSONObject.NULL);
            return this;
        }

        /** Sets {@code p75}. Minimum p75 throughput (tokens/sec) */
        public Builder p75(Double value) {
            Json.put(json, "p75", value);
            return this;
        }

        /** Sets {@code p75}. Minimum p75 throughput (tokens/sec) */
        public Builder p75(double value) {
            Json.put(json, "p75", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code p75}. */
        public Builder p75Null() {
            json.put("p75", JSONObject.NULL);
            return this;
        }

        /** Sets {@code p90}. Minimum p90 throughput (tokens/sec) */
        public Builder p90(Double value) {
            Json.put(json, "p90", value);
            return this;
        }

        /** Sets {@code p90}. Minimum p90 throughput (tokens/sec) */
        public Builder p90(double value) {
            Json.put(json, "p90", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code p90}. */
        public Builder p90Null() {
            json.put("p90", JSONObject.NULL);
            return this;
        }

        /** Sets {@code p99}. Minimum p99 throughput (tokens/sec) */
        public Builder p99(Double value) {
            Json.put(json, "p99", value);
            return this;
        }

        /** Sets {@code p99}. Minimum p99 throughput (tokens/sec) */
        public Builder p99(double value) {
            Json.put(json, "p99", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code p99}. */
        public Builder p99Null() {
            json.put("p99", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PercentileThroughputCutoffs build() {

            return of(Json.copy(json));
        }
    }
}
