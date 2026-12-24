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
public final class UnifiedBenchmarksORItem extends JsonValue {

    private UnifiedBenchmarksORItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UnifiedBenchmarksORItem of(Object raw) {
        return raw == null ? null : new UnifiedBenchmarksORItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "source", "openrouter") && Json.is(raw, "benchmark_type", "gpqa_diamond", "tau_bench_verified_airline") && raw != null;
    }

    /**
     * Aggregate accuracy score from 0 to 1. Higher is better.
     *
     * @return JSON field {@code accuracy}, {@code null} (a list or map: empty) when absent
     */
    public Double accuracy() {
        return get("accuracy", Json::number);
    }

    /**
     * Standard deviation of run accuracy, or null for a single run.
     *
     * @return JSON field {@code accuracy_stddev}, {@code null} (a list or map: empty) when absent
     */
    public Double accuracyStddev() {
        return get("accuracy_stddev", Json::number);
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
     * OpenRouter benchmark evaluation type.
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
     * Timestamp of the most recent public benchmark run.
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
     * Benchmark source discriminator.
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public String source() {
        return get("source", Json::string);
    }

    /**
     * Total benchmark tasks across runs.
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

        /** Sets {@code accuracy}. Aggregate accuracy score from 0 to 1. Higher is better. */
        public Builder accuracy(Double value) {
            Json.put(json, "accuracy", value);
            return this;
        }

        /** Sets {@code accuracy}. Aggregate accuracy score from 0 to 1. Higher is better. */
        public Builder accuracy(double value) {
            Json.put(json, "accuracy", value);
            return this;
        }

        /** Sets {@code accuracy_stddev}. Standard deviation of run accuracy, or null for a single run. */
        public Builder accuracyStddev(Double value) {
            Json.put(json, "accuracy_stddev", value);
            return this;
        }

        /** Sets {@code accuracy_stddev}. Standard deviation of run accuracy, or null for a single run. */
        public Builder accuracyStddev(double value) {
            Json.put(json, "accuracy_stddev", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code accuracy_stddev}. */
        public Builder accuracyStddevNull() {
            json.put("accuracy_stddev", JSONObject.NULL);
            return this;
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

        /** Sets {@code benchmark_type}. OpenRouter benchmark evaluation type. */
        public Builder benchmarkType(String value) {
            Json.put(json, "benchmark_type", value);
            return this;
        }

        /** Sets {@code display_name}. Human-readable model name. */
        public Builder displayName(String value) {
            Json.put(json, "display_name", value);
            return this;
        }

        /** Sets {@code last_run_timestamp}. Timestamp of the most recent public benchmark run. */
        public Builder lastRunTimestamp(String value) {
            Json.put(json, "last_run_timestamp", value);
            return this;
        }

        /** Sets {@code model_permaslug}. Stable OpenRouter model identifier. */
        public Builder modelPermaslug(String value) {
            Json.put(json, "model_permaslug", value);
            return this;
        }

        /** Sets {@code source}. Benchmark source discriminator. */
        public Builder source(String value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sets {@code total_tasks}. Total benchmark tasks across runs. */
        public Builder totalTasks(Long value) {
            Json.put(json, "total_tasks", value);
            return this;
        }

        /** Sets {@code total_tasks}. Total benchmark tasks across runs. */
        public Builder totalTasks(long value) {
            Json.put(json, "total_tasks", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UnifiedBenchmarksORItem build() {

            Json.require(json, "accuracy");

            Json.require(json, "accuracy_stddev");

            Json.require(json, "avg_cost_per_task");

            Json.require(json, "benchmark_type");

            Json.require(json, "display_name");

            Json.require(json, "last_run_timestamp");

            Json.require(json, "model_permaslug");

            Json.require(json, "source");

            Json.require(json, "total_tasks");

            return of(Json.copy(json));
        }
    }
}
