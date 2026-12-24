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
public final class ObservabilitySentryDestinationConfig extends JsonValue {

    private ObservabilitySentryDestinationConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilitySentryDestinationConfig of(Object raw) {
        return raw == null ? null : new ObservabilitySentryDestinationConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "dsn") && Json.has(raw, "otlpEndpoint") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code dsn}, {@code null} (a list or map: empty) when absent
     */
    public String dsn() {
        return get("dsn", Json::string);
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
     * @return JSON field {@code otlpEndpoint}, {@code null} (a list or map: empty) when absent
     */
    public String otlpEndpoint() {
        return get("otlpEndpoint", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code dsn}.  */
        public Builder dsn(String value) {
            Json.put(json, "dsn", value);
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

        /** Sets {@code otlpEndpoint}.  */
        public Builder otlpEndpoint(String value) {
            Json.put(json, "otlpEndpoint", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilitySentryDestinationConfig build() {

            Json.require(json, "dsn");

            Json.require(json, "otlpEndpoint");

            return of(Json.copy(json));
        }
    }
}
