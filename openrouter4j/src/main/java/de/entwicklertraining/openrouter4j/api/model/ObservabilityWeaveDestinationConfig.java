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
public final class ObservabilityWeaveDestinationConfig extends JsonValue {

    private ObservabilityWeaveDestinationConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityWeaveDestinationConfig of(Object raw) {
        return raw == null ? null : new ObservabilityWeaveDestinationConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "apiKey") && Json.has(raw, "entity") && Json.has(raw, "project") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code apiKey}, {@code null} (a list or map: empty) when absent
     */
    public String apiKey() {
        return get("apiKey", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code baseUrl}, {@code null} (a list or map: empty) when absent
     */
    public String baseUrl() {
        return get("baseUrl", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code entity}, {@code null} (a list or map: empty) when absent
     */
    public String entity() {
        return get("entity", Json::string);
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
     * @return JSON field {@code project}, {@code null} (a list or map: empty) when absent
     */
    public String project() {
        return get("project", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code apiKey}.  */
        public Builder apiKey(String value) {
            Json.put(json, "apiKey", value);
            return this;
        }

        /** Sets {@code baseUrl}.  */
        public Builder baseUrl(String value) {
            Json.put(json, "baseUrl", value);
            return this;
        }

        /** Sets {@code entity}.  */
        public Builder entity(String value) {
            Json.put(json, "entity", value);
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

        /** Sets {@code project}.  */
        public Builder project(String value) {
            Json.put(json, "project", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityWeaveDestinationConfig build() {

            Json.require(json, "apiKey");

            Json.require(json, "entity");

            Json.require(json, "project");

            return of(Json.copy(json));
        }
    }
}
