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
public final class QueryAnalyticsResultDataMetadata extends JsonValue {

    private QueryAnalyticsResultDataMetadata(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static QueryAnalyticsResultDataMetadata of(Object raw) {
        return raw == null ? null : new QueryAnalyticsResultDataMetadata(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "query_time_ms") && Json.has(raw, "row_count") && Json.has(raw, "truncated") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code query_time_ms}, {@code null} (a list or map: empty) when absent
     */
    public Double queryTimeMs() {
        return get("query_time_ms", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code row_count}, {@code null} (a list or map: empty) when absent
     */
    public Long rowCount() {
        return get("row_count", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code truncated}, {@code null} (a list or map: empty) when absent
     */
    public Boolean truncated() {
        return get("truncated", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code query_time_ms}.  */
        public Builder queryTimeMs(Double value) {
            Json.put(json, "query_time_ms", value);
            return this;
        }

        /** Sets {@code query_time_ms}.  */
        public Builder queryTimeMs(double value) {
            Json.put(json, "query_time_ms", value);
            return this;
        }

        /** Sets {@code row_count}.  */
        public Builder rowCount(Long value) {
            Json.put(json, "row_count", value);
            return this;
        }

        /** Sets {@code row_count}.  */
        public Builder rowCount(long value) {
            Json.put(json, "row_count", value);
            return this;
        }

        /** Sets {@code truncated}.  */
        public Builder truncated(Boolean value) {
            Json.put(json, "truncated", value);
            return this;
        }

        /** Sets {@code truncated}.  */
        public Builder truncated(boolean value) {
            Json.put(json, "truncated", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public QueryAnalyticsResultDataMetadata build() {

            Json.require(json, "query_time_ms");

            Json.require(json, "row_count");

            Json.require(json, "truncated");

            return of(Json.copy(json));
        }
    }
}
