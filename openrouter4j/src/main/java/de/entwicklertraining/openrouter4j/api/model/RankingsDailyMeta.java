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
public final class RankingsDailyMeta extends JsonValue {

    private RankingsDailyMeta(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static RankingsDailyMeta of(Object raw) {
        return raw == null ? null : new RankingsDailyMeta(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "version", "v1") && raw != null;
    }

    /**
     * ISO-8601 timestamp of when the response was generated. Reflects data-freshness because the underlying materialized view continuously ingests upstream events.
     *
     * @return JSON field {@code as_of}, {@code null} (a list or map: empty) when absent
     */
    public String asOf() {
        return get("as_of", Json::string);
    }

    /**
     * Resolved end of the date window (UTC, inclusive).
     *
     * @return JSON field {@code end_date}, {@code null} (a list or map: empty) when absent
     */
    public String endDate() {
        return get("end_date", Json::string);
    }

    /**
     * Resolved start of the date window (UTC, inclusive).
     *
     * @return JSON field {@code start_date}, {@code null} (a list or map: empty) when absent
     */
    public String startDate() {
        return get("start_date", Json::string);
    }

    /**
     * Dataset version. Field names and grain are stable for the life of `v1`.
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

        /** Sets {@code as_of}. ISO-8601 timestamp of when the response was generated. Reflects data-freshness because the underlying materialized view continuously ingests upstream events. */
        public Builder asOf(String value) {
            Json.put(json, "as_of", value);
            return this;
        }

        /** Sets {@code end_date}. Resolved end of the date window (UTC, inclusive). */
        public Builder endDate(String value) {
            Json.put(json, "end_date", value);
            return this;
        }

        /** Sets {@code start_date}. Resolved start of the date window (UTC, inclusive). */
        public Builder startDate(String value) {
            Json.put(json, "start_date", value);
            return this;
        }

        /** Sets {@code version}. Dataset version. Field names and grain are stable for the life of `v1`. */
        public Builder version(String value) {
            Json.put(json, "version", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public RankingsDailyMeta build() {

            Json.require(json, "as_of");

            Json.require(json, "end_date");

            Json.require(json, "start_date");

            Json.require(json, "version");

            return of(Json.copy(json));
        }
    }
}
