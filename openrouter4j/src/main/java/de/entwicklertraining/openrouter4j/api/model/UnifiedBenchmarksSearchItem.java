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
public final class UnifiedBenchmarksSearchItem extends JsonValue {

    private UnifiedBenchmarksSearchItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UnifiedBenchmarksSearchItem of(Object raw) {
        return raw == null ? null : new UnifiedBenchmarksSearchItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "source", "openrouter") && Json.is(raw, "benchmark_type", "search_browsecomp", "search_hle", "search_dsqa", "search_widesearch") && raw != null;
    }

    /**
     * Average cost per task in USD, or null if unavailable.
     *
     * @return JSON field {@code avg_cost_per_task}, {@code null} (a list or map: empty) when absent
     */
    public Double avgCostPerTask() {
        return get("avg_cost_per_task", Json::number);
    }

    /**
     * Average wall-clock latency per task in milliseconds, or null if unavailable.
     *
     * @return JSON field {@code avg_latency_per_task_ms}, {@code null} (a list or map: empty) when absent
     */
    public Double avgLatencyPerTaskMs() {
        return get("avg_latency_per_task_ms", Json::number);
    }

    /**
     * OpenRouter search benchmark.
     *
     * @return JSON field {@code benchmark_type}, {@code null} (a list or map: empty) when absent
     */
    public String benchmarkType() {
        return get("benchmark_type", Json::string);
    }

    /**
     * Human-readable model name.
     *
     * @return JSON field {@code display_name}, {@code null} (a list or map: empty) when absent
     */
    public String displayName() {
        return get("display_name", Json::string);
    }

    /**
     * Timestamp of the newest qualifying run in the published configuration's lane.
     *
     * @return JSON field {@code last_run_timestamp}, {@code null} (a list or map: empty) when absent
     */
    public String lastRunTimestamp() {
        return get("last_run_timestamp", Json::string);
    }

    /**
     * Stable OpenRouter model identifier.
     *
     * @return JSON field {@code model_permaslug}, {@code null} (a list or map: empty) when absent
     */
    public String modelPermaslug() {
        return get("model_permaslug", Json::string);
    }

    /**
     * Identifies the meaning of `primary_score`: `f1_by_item` for WideSearch, `accuracy` for all other search benchmarks.
     *
     * @return JSON field {@code primary_metric}, {@code null} (a list or map: empty) when absent
     */
    public String primaryMetric() {
        return get("primary_metric", Json::string);
    }

    /**
     * The benchmark's headline score from 0 to 1. Its meaning is identified by `primary_metric`: item-weighted F1 for WideSearch or strict accuracy for the other search benchmarks. Higher is better.
     *
     * @return JSON field {@code primary_score}, {@code null} (a list or map: empty) when absent
     */
    public Double primaryScore() {
        return get("primary_score", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code run_config}, {@code null} (a list or map: empty) when absent
     */
    public UnifiedBenchmarksSearchRunConfig runConfig() {
        return get("run_config", UnifiedBenchmarksSearchRunConfig::of);
    }

    /**
     * Search engine the published configuration used.
     *
     * @return JSON field {@code search_engine}, {@code null} (a list or map: empty) when absent
     */
    public String searchEngine() {
        return get("search_engine", Json::string);
    }

    /**
     * Request surface the published configuration went through.
     *
     * @return JSON field {@code search_surface}, {@code null} (a list or map: empty) when absent
     */
    public String searchSurface() {
        return get("search_surface", Json::string);
    }

    /**
     * Benchmark source discriminator.
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public String source() {
        return get("source", Json::string);
    }

    /**
     * Tasks evaluated across the published configuration's runs.
     *
     * @return JSON field {@code total_tasks}, {@code null} (a list or map: empty) when absent
     */
    public Long totalTasks() {
        return get("total_tasks", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("source", "openrouter");
        }

        /** Sets {@code avg_cost_per_task}. Average cost per task in USD, or null if unavailable. */
        public Builder avgCostPerTask(Double value) {
            Json.put(json, "avg_cost_per_task", value);
            return this;
        }

        /** Sets {@code avg_cost_per_task}. Average cost per task in USD, or null if unavailable. */
        public Builder avgCostPerTask(double value) {
            Json.put(json, "avg_cost_per_task", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code avg_cost_per_task}. */
        public Builder avgCostPerTaskNull() {
            json.put("avg_cost_per_task", JSONObject.NULL);
            return this;
        }

        /** Sets {@code avg_latency_per_task_ms}. Average wall-clock latency per task in milliseconds, or null if unavailable. */
        public Builder avgLatencyPerTaskMs(Double value) {
            Json.put(json, "avg_latency_per_task_ms", value);
            return this;
        }

        /** Sets {@code avg_latency_per_task_ms}. Average wall-clock latency per task in milliseconds, or null if unavailable. */
        public Builder avgLatencyPerTaskMs(double value) {
            Json.put(json, "avg_latency_per_task_ms", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code avg_latency_per_task_ms}. */
        public Builder avgLatencyPerTaskMsNull() {
            json.put("avg_latency_per_task_ms", JSONObject.NULL);
            return this;
        }

        /** Sets {@code benchmark_type}. OpenRouter search benchmark. */
        public Builder benchmarkType(String value) {
            Json.put(json, "benchmark_type", value);
            return this;
        }

        /** Sets {@code display_name}. Human-readable model name. */
        public Builder displayName(String value) {
            Json.put(json, "display_name", value);
            return this;
        }

        /** Sets {@code last_run_timestamp}. Timestamp of the newest qualifying run in the published configuration's lane. */
        public Builder lastRunTimestamp(String value) {
            Json.put(json, "last_run_timestamp", value);
            return this;
        }

        /** Sets {@code model_permaslug}. Stable OpenRouter model identifier. */
        public Builder modelPermaslug(String value) {
            Json.put(json, "model_permaslug", value);
            return this;
        }

        /** Sets {@code primary_metric}. Identifies the meaning of `primary_score`: `f1_by_item` for WideSearch, `accuracy` for all other search benchmarks. */
        public Builder primaryMetric(String value) {
            Json.put(json, "primary_metric", value);
            return this;
        }

        /** Sets {@code primary_score}. The benchmark's headline score from 0 to 1. Its meaning is identified by `primary_metric`: item-weighted F1 for WideSearch or strict accuracy for the other search benchmarks. Higher is better. */
        public Builder primaryScore(Double value) {
            Json.put(json, "primary_score", value);
            return this;
        }

        /** Sets {@code primary_score}. The benchmark's headline score from 0 to 1. Its meaning is identified by `primary_metric`: item-weighted F1 for WideSearch or strict accuracy for the other search benchmarks. Higher is better. */
        public Builder primaryScore(double value) {
            Json.put(json, "primary_score", value);
            return this;
        }

        /** Sets {@code run_config}.  */
        public Builder runConfig(UnifiedBenchmarksSearchRunConfig value) {
            Json.put(json, "run_config", value);
            return this;
        }

        /** Sets {@code run_config}.  */
        public Builder runConfig(UnaryOperator<UnifiedBenchmarksSearchRunConfig.Builder> spec) {
            Json.put(json, "run_config", spec.apply(UnifiedBenchmarksSearchRunConfig.builder()).build());
            return this;
        }

        /** Sets {@code search_engine}. Search engine the published configuration used. */
        public Builder searchEngine(String value) {
            Json.put(json, "search_engine", value);
            return this;
        }

        /** Sets {@code search_surface}. Request surface the published configuration went through. */
        public Builder searchSurface(String value) {
            Json.put(json, "search_surface", value);
            return this;
        }

        /** Sets {@code source}. Benchmark source discriminator. */
        public Builder source(String value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sets {@code total_tasks}. Tasks evaluated across the published configuration's runs. */
        public Builder totalTasks(Long value) {
            Json.put(json, "total_tasks", value);
            return this;
        }

        /** Sets {@code total_tasks}. Tasks evaluated across the published configuration's runs. */
        public Builder totalTasks(long value) {
            Json.put(json, "total_tasks", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UnifiedBenchmarksSearchItem build() {

            Json.require(json, "avg_cost_per_task");

            Json.require(json, "avg_latency_per_task_ms");

            Json.require(json, "benchmark_type");

            Json.require(json, "display_name");

            Json.require(json, "last_run_timestamp");

            Json.require(json, "model_permaslug");

            Json.require(json, "primary_metric");

            Json.require(json, "primary_score");

            Json.require(json, "search_engine");

            Json.require(json, "search_surface");

            Json.require(json, "source");

            Json.require(json, "total_tasks");

            return of(Json.copy(json));
        }
    }
}
