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
public final class ObservabilityOpikDestinationConfig extends JsonValue {

    private ObservabilityOpikDestinationConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityOpikDestinationConfig of(Object raw) {
        return raw == null ? null : new ObservabilityOpikDestinationConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "apiKey") && Json.has(raw, "projectName") && Json.has(raw, "workspace") && raw != null;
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
     * @return JSON field {@code projectName}, {@code null} (a list or map: empty) when absent
     */
    public String projectName() {
        return get("projectName", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code workspace}, {@code null} (a list or map: empty) when absent
     */
    public String workspace() {
        return get("workspace", Json::string);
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

        /** Sets {@code projectName}.  */
        public Builder projectName(String value) {
            Json.put(json, "projectName", value);
            return this;
        }

        /** Sets {@code workspace}.  */
        public Builder workspace(String value) {
            Json.put(json, "workspace", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityOpikDestinationConfig build() {

            Json.require(json, "apiKey");

            Json.require(json, "projectName");

            Json.require(json, "workspace");

            return of(Json.copy(json));
        }
    }
}
