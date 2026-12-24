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
public final class ObservabilityDatadogDestinationConfig extends JsonValue {

    private ObservabilityDatadogDestinationConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityDatadogDestinationConfig of(Object raw) {
        return raw == null ? null : new ObservabilityDatadogDestinationConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "apiKey") && Json.has(raw, "mlApp") && raw != null;
    }

    /**
     * Datadog API key must have LLM Observability permissions. Create at:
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
     * Name to identify your application in Datadog LLM Observability
     *
     * @return JSON field {@code mlApp}, {@code null} (a list or map: empty) when absent
     */
    public String mlApp() {
        return get("mlApp", Json::string);
    }

    /**
     * Datadog API URL for your region (e.g., https://api.datadoghq.com, https://api.us3.datadoghq.com, https://api.us5.datadoghq.com, https://api.datadoghq.eu)
     *
     * @return JSON field {@code url}, {@code null} (a list or map: empty) when absent
     */
    public String url() {
        return get("url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code apiKey}. Datadog API key must have LLM Observability permissions. Create at: */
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

        /** Sets {@code mlApp}. Name to identify your application in Datadog LLM Observability */
        public Builder mlApp(String value) {
            Json.put(json, "mlApp", value);
            return this;
        }

        /** Sets {@code url}. Datadog API URL for your region (e.g., https://api.datadoghq.com, https://api.us3.datadoghq.com, https://api.us5.datadoghq.com, https://api.datadoghq.eu) */
        public Builder url(String value) {
            Json.put(json, "url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityDatadogDestinationConfig build() {

            Json.require(json, "apiKey");

            Json.require(json, "mlApp");

            return of(Json.copy(json));
        }
    }
}
