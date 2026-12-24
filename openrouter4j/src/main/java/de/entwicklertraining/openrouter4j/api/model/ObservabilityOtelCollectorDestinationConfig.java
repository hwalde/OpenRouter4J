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
public final class ObservabilityOtelCollectorDestinationConfig extends JsonValue {

    private ObservabilityOtelCollectorDestinationConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityOtelCollectorDestinationConfig of(Object raw) {
        return raw == null ? null : new ObservabilityOtelCollectorDestinationConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "endpoint") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code endpoint}, {@code null} (a list or map: empty) when absent
     */
    public String endpoint() {
        return get("endpoint", Json::string);
    }

    /**
     * Custom HTTP headers as a JSON object. For Axiom, use {"Authorization": "Bearer xaat-xxx", "X-Axiom-Dataset": "your-dataset"}
     *
     * @return JSON field {@code headers}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, String> headers() {
        return getMap("headers", Json.map(Json::string));
    }

    /**
     * OTLP/HTTP metrics URL. Required when `shouldSendMetrics` (Send OTLP metrics) is true; ignored otherwise.
     *
     * @return JSON field {@code metricsEndpoint}, {@code null} (a list or map: empty) when absent
     */
    public String metricsEndpoint() {
        return get("metricsEndpoint", Json::string);
    }

    /**
     * Also send OTLP metrics for each delivered generation to the metrics endpoint, with the same headers.
     *
     * @return JSON field {@code shouldSendMetrics}, {@code null} (a list or map: empty) when absent
     */
    public Boolean shouldSendMetrics() {
        return get("shouldSendMetrics", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code endpoint}.  */
        public Builder endpoint(String value) {
            Json.put(json, "endpoint", value);
            return this;
        }

        /** Sets {@code headers}. Custom HTTP headers as a JSON object. For Axiom, use {"Authorization": "Bearer xaat-xxx", "X-Axiom-Dataset": "your-dataset"} */
        public Builder headers(Map<String, String> value) {
            Json.put(json, "headers", value);
            return this;
        }

        /** Adds one entry to {@code headers}. Custom HTTP headers as a JSON object. For Axiom, use {"Authorization": "Bearer xaat-xxx", "X-Axiom-Dataset": "your-dataset"} */
        public Builder addHeader(String key, String value) {
            Json.entry(json, "headers", key, value);
            return this;
        }

        /** Sets {@code metricsEndpoint}. OTLP/HTTP metrics URL. Required when `shouldSendMetrics` (Send OTLP metrics) is true; ignored otherwise. */
        public Builder metricsEndpoint(String value) {
            Json.put(json, "metricsEndpoint", value);
            return this;
        }

        /** Sets {@code shouldSendMetrics}. Also send OTLP metrics for each delivered generation to the metrics endpoint, with the same headers. */
        public Builder shouldSendMetrics(Boolean value) {
            Json.put(json, "shouldSendMetrics", value);
            return this;
        }

        /** Sets {@code shouldSendMetrics}. Also send OTLP metrics for each delivered generation to the metrics endpoint, with the same headers. */
        public Builder shouldSendMetrics(boolean value) {
            Json.put(json, "shouldSendMetrics", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityOtelCollectorDestinationConfig build() {

            Json.require(json, "endpoint");

            return of(Json.copy(json));
        }
    }
}
