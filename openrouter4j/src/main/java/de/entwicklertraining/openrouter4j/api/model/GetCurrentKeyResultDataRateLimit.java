package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Legacy rate limit information about a key. Will always return -1.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetCurrentKeyResultDataRateLimit extends JsonValue {

    private GetCurrentKeyResultDataRateLimit(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GetCurrentKeyResultDataRateLimit of(Object raw) {
        return raw == null ? null : new GetCurrentKeyResultDataRateLimit(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "interval") && Json.has(raw, "note") && Json.has(raw, "requests") && raw != null;
    }

    /**
     * Rate limit interval
     *
     * @return JSON field {@code interval}, {@code null} (a list or map: empty) when absent
     */
    public String interval() {
        return get("interval", Json::string);
    }

    /**
     * Note about the rate limit
     *
     * @return JSON field {@code note}, {@code null} (a list or map: empty) when absent
     */
    public String note() {
        return get("note", Json::string);
    }

    /**
     * Number of requests allowed per interval
     *
     * @return JSON field {@code requests}, {@code null} (a list or map: empty) when absent
     */
    public Long requests() {
        return get("requests", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code interval}. Rate limit interval */
        public Builder interval(String value) {
            Json.put(json, "interval", value);
            return this;
        }

        /** Sets {@code note}. Note about the rate limit */
        public Builder note(String value) {
            Json.put(json, "note", value);
            return this;
        }

        /** Sets {@code requests}. Number of requests allowed per interval */
        public Builder requests(Long value) {
            Json.put(json, "requests", value);
            return this;
        }

        /** Sets {@code requests}. Number of requests allowed per interval */
        public Builder requests(long value) {
            Json.put(json, "requests", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GetCurrentKeyResultDataRateLimit build() {

            Json.require(json, "interval");

            Json.require(json, "note");

            Json.require(json, "requests");

            return of(Json.copy(json));
        }
    }
}
