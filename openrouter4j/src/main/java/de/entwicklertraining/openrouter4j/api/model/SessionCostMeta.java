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
public final class SessionCostMeta extends JsonValue {

    private SessionCostMeta(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SessionCostMeta of(Object raw) {
        return raw == null ? null : new SessionCostMeta(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "version", "v1") && raw != null;
    }

    /**
     * ISO-8601 timestamp when the response was generated.
     *
     * @return JSON field {@code as_of}, {@code null} (a list or map: empty) when absent
     */
    public String asOf() {
        return get("as_of", Json::string);
    }

    /**
     * Dataset version.
     *
     * @return JSON field {@code version}, {@code null} (a list or map: empty) when absent
     */
    public String version() {
        return get("version", Json::string);
    }

    /**
     * Number of days in the weekly session sample window, or null when no snapshot is published.
     *
     * @return JSON field {@code window_days}, {@code null} (a list or map: empty) when absent
     */
    public Long windowDays() {
        return get("window_days", Json::integer);
    }

    /**
     * UTC date of the final day in the session sample window, or null when no snapshot is published.
     *
     * @return JSON field {@code window_end_date}, {@code null} (a list or map: empty) when absent
     */
    public String windowEndDate() {
        return get("window_end_date", Json::string);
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

        /** Sets {@code as_of}. ISO-8601 timestamp when the response was generated. */
        public Builder asOf(String value) {
            Json.put(json, "as_of", value);
            return this;
        }

        /** Sets {@code version}. Dataset version. */
        public Builder version(String value) {
            Json.put(json, "version", value);
            return this;
        }

        /** Sets {@code window_days}. Number of days in the weekly session sample window, or null when no snapshot is published. */
        public Builder windowDays(Long value) {
            Json.put(json, "window_days", value);
            return this;
        }

        /** Sets {@code window_days}. Number of days in the weekly session sample window, or null when no snapshot is published. */
        public Builder windowDays(long value) {
            Json.put(json, "window_days", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code window_days}. */
        public Builder windowDaysNull() {
            json.put("window_days", JSONObject.NULL);
            return this;
        }

        /** Sets {@code window_end_date}. UTC date of the final day in the session sample window, or null when no snapshot is published. */
        public Builder windowEndDate(String value) {
            Json.put(json, "window_end_date", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code window_end_date}. */
        public Builder windowEndDateNull() {
            json.put("window_end_date", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public SessionCostMeta build() {

            Json.require(json, "as_of");

            Json.require(json, "version");

            Json.require(json, "window_days");

            Json.require(json, "window_end_date");

            return of(Json.copy(json));
        }
    }
}
