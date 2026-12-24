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
public final class ThreeDGeneration extends JsonValue {

    private ThreeDGeneration(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ThreeDGeneration of(Object raw) {
        return raw == null ? null : new ThreeDGeneration(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "latency") && Json.has(raw, "request_count") && Json.has(raw, "throughput") && raw != null;
    }

    /**
     * Latency percentiles in milliseconds for this workload. Image and video report end-to-end generation time. 3D measures time from job admission to artifact storage, excluding download. Realtime reports time to first audio. Other workloads report time to first token or result.
     *
     * @return JSON field {@code latency}, {@code null} (a list or map: empty) when absent
     */
    public PercentileStats latency() {
        return get("latency", PercentileStats::of);
    }

    /**
     * Total 3D generation rows that qualify for the endpoint performance rollup in the window, not all accepted 3D jobs.
     *
     * @return JSON field {@code request_count}, {@code null} (a list or map: empty) when absent
     */
    public Long requestCount() {
        return get("request_count", Json::integer);
    }

    /**
     * Throughput percentiles in tokens per second; pN is the speed that N% of requests reached or exceeded, so p90 is lower than p50. Only meaningful for text generation; null for workloads without token throughput.
     *
     * @return JSON field {@code throughput}, {@code null} (a list or map: empty) when absent
     */
    public PercentileStats throughput() {
        return get("throughput", PercentileStats::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code latency}. Latency percentiles in milliseconds for this workload. Image and video report end-to-end generation time. 3D measures time from job admission to artifact storage, excluding download. Realtime reports time to first audio. Other workloads report time to first token or result. */
        public Builder latency(PercentileStats value) {
            Json.put(json, "latency", value);
            return this;
        }

        /** Sets {@code latency}. Latency percentiles in milliseconds for this workload. Image and video report end-to-end generation time. 3D measures time from job admission to artifact storage, excluding download. Realtime reports time to first audio. Other workloads report time to first token or result. */
        public Builder latency(UnaryOperator<PercentileStats.Builder> spec) {
            Json.put(json, "latency", spec.apply(PercentileStats.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code latency}. */
        public Builder latencyNull() {
            json.put("latency", JSONObject.NULL);
            return this;
        }

        /** Sets {@code request_count}. Total 3D generation rows that qualify for the endpoint performance rollup in the window, not all accepted 3D jobs. */
        public Builder requestCount(Long value) {
            Json.put(json, "request_count", value);
            return this;
        }

        /** Sets {@code request_count}. Total 3D generation rows that qualify for the endpoint performance rollup in the window, not all accepted 3D jobs. */
        public Builder requestCount(long value) {
            Json.put(json, "request_count", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code request_count}. */
        public Builder requestCountNull() {
            json.put("request_count", JSONObject.NULL);
            return this;
        }

        /** Sets {@code throughput}. Throughput percentiles in tokens per second; pN is the speed that N% of requests reached or exceeded, so p90 is lower than p50. Only meaningful for text generation; null for workloads without token throughput. */
        public Builder throughput(PercentileStats value) {
            Json.put(json, "throughput", value);
            return this;
        }

        /** Sets {@code throughput}. Throughput percentiles in tokens per second; pN is the speed that N% of requests reached or exceeded, so p90 is lower than p50. Only meaningful for text generation; null for workloads without token throughput. */
        public Builder throughput(UnaryOperator<PercentileStats.Builder> spec) {
            Json.put(json, "throughput", spec.apply(PercentileStats.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code throughput}. */
        public Builder throughputNull() {
            json.put("throughput", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ThreeDGeneration build() {

            Json.require(json, "latency");

            Json.require(json, "request_count");

            Json.require(json, "throughput");

            return of(Json.copy(json));
        }
    }
}
