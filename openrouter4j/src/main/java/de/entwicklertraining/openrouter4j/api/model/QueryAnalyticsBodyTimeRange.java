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
public final class QueryAnalyticsBodyTimeRange extends JsonValue {

    private QueryAnalyticsBodyTimeRange(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static QueryAnalyticsBodyTimeRange of(Object raw) {
        return raw == null ? null : new QueryAnalyticsBodyTimeRange(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "end") && Json.has(raw, "start") && raw != null;
    }

    /**
     * ISO 8601 UTC timestamp. Must include seconds (YYYY-MM-DDTHH:MM:SSZ; fractional seconds allowed); minute-precision timestamps are rejected.
     *
     * @return JSON field {@code end}, {@code null} (a list or map: empty) when absent
     */
    public String end() {
        return get("end", Json::string);
    }

    /**
     * ISO 8601 UTC timestamp. Must include seconds (YYYY-MM-DDTHH:MM:SSZ; fractional seconds allowed); minute-precision timestamps are rejected.
     *
     * @return JSON field {@code start}, {@code null} (a list or map: empty) when absent
     */
    public String start() {
        return get("start", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code end}. ISO 8601 UTC timestamp. Must include seconds (YYYY-MM-DDTHH:MM:SSZ; fractional seconds allowed); minute-precision timestamps are rejected. */
        public Builder end(String value) {
            Json.put(json, "end", value);
            return this;
        }

        /** Sets {@code start}. ISO 8601 UTC timestamp. Must include seconds (YYYY-MM-DDTHH:MM:SSZ; fractional seconds allowed); minute-precision timestamps are rejected. */
        public Builder start(String value) {
            Json.put(json, "start", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public QueryAnalyticsBodyTimeRange build() {

            Json.require(json, "end");

            Json.require(json, "start");

            return of(Json.copy(json));
        }
    }
}
