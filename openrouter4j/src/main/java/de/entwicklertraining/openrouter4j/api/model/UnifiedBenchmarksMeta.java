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
public final class UnifiedBenchmarksMeta extends JsonValue {

    private UnifiedBenchmarksMeta(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UnifiedBenchmarksMeta of(Object raw) {
        return raw == null ? null : new UnifiedBenchmarksMeta(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "version", "v1") && raw != null;
    }

    /**
     * ISO-8601 timestamp of when this data was last updated.
     *
     * @return JSON field {@code as_of}, {@code null} (a list or map: empty) when absent
     */
    public String asOf() {
        return get("as_of", Json::string);
    }

    /**
     * Required attribution when republishing this data. Always set when `source` is set. When `source` is null, set if every returned item comes from one source, and null if the items span sources (attribute each item by its `source` discriminator) or there are none.
     *
     * @return JSON field {@code citation}, {@code null} (a list or map: empty) when absent
     */
    public String citation() {
        return get("citation", Json::string);
    }

    /**
     * Number of unique models in the response.
     *
     * @return JSON field {@code model_count}, {@code null} (a list or map: empty) when absent
     */
    public Long modelCount() {
        return get("model_count", Json::integer);
    }

    /**
     * The one source the response is limited to: the `source` filter, or Artificial Analysis for a `task_type` only it answers. Null when the response draws on every source.
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public String source() {
        return get("source", Json::string);
    }

    /**
     * URL of the upstream data source. Always set when `source` is set. When `source` is null, set if every returned item comes from one source, and null if the items span sources or there are none.
     *
     * @return JSON field {@code source_url}, {@code null} (a list or map: empty) when absent
     */
    public String sourceUrl() {
        return get("source_url", Json::string);
    }

    /**
     * The task_type filter applied, or null if showing all.
     *
     * @return JSON field {@code task_type}, {@code null} (a list or map: empty) when absent
     */
    public String taskType() {
        return get("task_type", Json::string);
    }

    /**
     * Dataset version.
     *
     * @return JSON field {@code version}, {@code null} (a list or map: empty) when absent
     */
    public String version() {
        return get("version", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("version", "v1");
        }

        /** Sets {@code as_of}. ISO-8601 timestamp of when this data was last updated. */
        public Builder asOf(String value) {
            Json.put(json, "as_of", value);
            return this;
        }

        /** Sets {@code citation}. Required attribution when republishing this data. Always set when `source` is set. When `source` is null, set if every returned item comes from one source, and null if the items span sources (attribute each item by its `source` discriminator) or there are none. */
        public Builder citation(String value) {
            Json.put(json, "citation", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code citation}. */
        public Builder citationNull() {
            json.put("citation", JSONObject.NULL);
            return this;
        }

        /** Sets {@code model_count}. Number of unique models in the response. */
        public Builder modelCount(Long value) {
            Json.put(json, "model_count", value);
            return this;
        }

        /** Sets {@code model_count}. Number of unique models in the response. */
        public Builder modelCount(long value) {
            Json.put(json, "model_count", value);
            return this;
        }

        /** Sets {@code source}. The one source the response is limited to: the `source` filter, or Artificial Analysis for a `task_type` only it answers. Null when the response draws on every source. */
        public Builder source(String value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code source}. */
        public Builder sourceNull() {
            json.put("source", JSONObject.NULL);
            return this;
        }

        /** Sets {@code source_url}. URL of the upstream data source. Always set when `source` is set. When `source` is null, set if every returned item comes from one source, and null if the items span sources or there are none. */
        public Builder sourceUrl(String value) {
            Json.put(json, "source_url", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code source_url}. */
        public Builder sourceUrlNull() {
            json.put("source_url", JSONObject.NULL);
            return this;
        }

        /** Sets {@code task_type}. The task_type filter applied, or null if showing all. */
        public Builder taskType(String value) {
            Json.put(json, "task_type", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code task_type}. */
        public Builder taskTypeNull() {
            json.put("task_type", JSONObject.NULL);
            return this;
        }

        /** Sets {@code version}. Dataset version. */
        public Builder version(String value) {
            Json.put(json, "version", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UnifiedBenchmarksMeta build() {

            Json.require(json, "as_of");

            Json.require(json, "citation");

            Json.require(json, "model_count");

            Json.require(json, "source");

            Json.require(json, "source_url");

            Json.require(json, "task_type");

            Json.require(json, "version");

            return of(Json.copy(json));
        }
    }
}
