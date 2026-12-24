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
public final class ObservabilityClickhouseDestinationConfig extends JsonValue {

    private ObservabilityClickhouseDestinationConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityClickhouseDestinationConfig of(Object raw) {
        return raw == null ? null : new ObservabilityClickhouseDestinationConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "database") && Json.has(raw, "host") && Json.has(raw, "password") && Json.has(raw, "username") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code database}, {@code null} (a list or map: empty) when absent
     */
    public String database() {
        return get("database", Json::string);
    }

    /**
     * Custom HTTP headers to include in requests to this destination.
     *
     * @return JSON field {@code headers}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, String> headers() {
        return getMap("headers", Json.map(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code host}, {@code null} (a list or map: empty) when absent
     */
    public String host() {
        return get("host", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code password}, {@code null} (a list or map: empty) when absent
     */
    public String password() {
        return get("password", Json::string);
    }

    /**
     * Send the cache_write_tokens column (schema v2). Turn this on after the table has that column.
     *
     * @return JSON field {@code shouldIncludeCacheWriteTokens}, {@code null} (a list or map: empty) when absent
     */
    public Boolean shouldIncludeCacheWriteTokens() {
        return get("shouldIncludeCacheWriteTokens", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code table}, {@code null} (a list or map: empty) when absent
     */
    public String table() {
        return get("table", Json::string);
    }

    /**
     * If you have not set a specific username in ClickHouse, simply type in 'default' below.
     *
     * @return JSON field {@code username}, {@code null} (a list or map: empty) when absent
     */
    public String username() {
        return get("username", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code database}.  */
        public Builder database(String value) {
            Json.put(json, "database", value);
            return this;
        }

        /** Sets {@code headers}. Custom HTTP headers to include in requests to this destination. */
        public Builder headers(Map<String, String> value) {
            Json.put(json, "headers", value);
            return this;
        }

        /** Adds one entry to {@code headers}. Custom HTTP headers to include in requests to this destination. */
        public Builder addHeader(String key, String value) {
            Json.entry(json, "headers", key, value);
            return this;
        }

        /** Sets {@code host}.  */
        public Builder host(String value) {
            Json.put(json, "host", value);
            return this;
        }

        /** Sets {@code password}.  */
        public Builder password(String value) {
            Json.put(json, "password", value);
            return this;
        }

        /** Sets {@code shouldIncludeCacheWriteTokens}. Send the cache_write_tokens column (schema v2). Turn this on after the table has that column. */
        public Builder shouldIncludeCacheWriteTokens(Boolean value) {
            Json.put(json, "shouldIncludeCacheWriteTokens", value);
            return this;
        }

        /** Sets {@code shouldIncludeCacheWriteTokens}. Send the cache_write_tokens column (schema v2). Turn this on after the table has that column. */
        public Builder shouldIncludeCacheWriteTokens(boolean value) {
            Json.put(json, "shouldIncludeCacheWriteTokens", value);
            return this;
        }

        /** Sets {@code table}.  */
        public Builder table(String value) {
            Json.put(json, "table", value);
            return this;
        }

        /** Sets {@code username}. If you have not set a specific username in ClickHouse, simply type in 'default' below. */
        public Builder username(String value) {
            Json.put(json, "username", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityClickhouseDestinationConfig build() {

            Json.require(json, "database");

            Json.require(json, "host");

            Json.require(json, "password");

            Json.require(json, "username");

            return of(Json.copy(json));
        }
    }
}
