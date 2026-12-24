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
public final class ObservabilitySnowflakeDestinationConfig extends JsonValue {

    private ObservabilitySnowflakeDestinationConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilitySnowflakeDestinationConfig of(Object raw) {
        return raw == null ? null : new ObservabilitySnowflakeDestinationConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "account") && Json.has(raw, "token") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code account}, {@code null} (a list or map: empty) when absent
     */
    public String account() {
        return get("account", Json::string);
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
     * @return JSON field {@code schema}, {@code null} (a list or map: empty) when absent
     */
    public String schema() {
        return get("schema", Json::string);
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
     *
     *
     * @return JSON field {@code token}, {@code null} (a list or map: empty) when absent
     */
    public String token() {
        return get("token", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code warehouse}, {@code null} (a list or map: empty) when absent
     */
    public String warehouse() {
        return get("warehouse", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code account}.  */
        public Builder account(String value) {
            Json.put(json, "account", value);
            return this;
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

        /** Sets {@code schema}.  */
        public Builder schema(String value) {
            Json.put(json, "schema", value);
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

        /** Sets {@code token}.  */
        public Builder token(String value) {
            Json.put(json, "token", value);
            return this;
        }

        /** Sets {@code warehouse}.  */
        public Builder warehouse(String value) {
            Json.put(json, "warehouse", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilitySnowflakeDestinationConfig build() {

            Json.require(json, "account");

            Json.require(json, "token");

            return of(Json.copy(json));
        }
    }
}
