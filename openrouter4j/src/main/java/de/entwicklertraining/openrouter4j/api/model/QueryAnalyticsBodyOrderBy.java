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
public final class QueryAnalyticsBodyOrderBy extends JsonValue {

    private QueryAnalyticsBodyOrderBy(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static QueryAnalyticsBodyOrderBy of(Object raw) {
        return raw == null ? null : new QueryAnalyticsBodyOrderBy(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "direction") && Json.has(raw, "field") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code direction}, {@code null} (a list or map: empty) when absent
     */
    public String direction() {
        return get("direction", Json::string);
    }

    /**
     * Field to order by: a metric included in `metrics` (or "request_count", which may be ordered by without being requested), a requested dimension, or "date".
     *
     * @return JSON field {@code field}, {@code null} (a list or map: empty) when absent
     */
    public String field_() {
        return get("field", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code direction}.  */
        public Builder direction(String value) {
            Json.put(json, "direction", value);
            return this;
        }

        /** Sets {@code field}. Field to order by: a metric included in `metrics` (or "request_count", which may be ordered by without being requested), a requested dimension, or "date". */
        public Builder field_(String value) {
            Json.put(json, "field", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public QueryAnalyticsBodyOrderBy build() {

            Json.require(json, "direction");

            Json.require(json, "field");

            return of(Json.copy(json));
        }
    }
}
