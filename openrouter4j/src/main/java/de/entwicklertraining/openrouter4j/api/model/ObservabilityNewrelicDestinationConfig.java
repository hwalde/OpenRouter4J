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
public final class ObservabilityNewrelicDestinationConfig extends JsonValue {

    private ObservabilityNewrelicDestinationConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityNewrelicDestinationConfig of(Object raw) {
        return raw == null ? null : new ObservabilityNewrelicDestinationConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "licenseKey") && raw != null;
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
     * @return JSON field {@code licenseKey}, {@code null} (a list or map: empty) when absent
     */
    public String licenseKey() {
        return get("licenseKey", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code region}, {@code null} (a list or map: empty) when absent
     */
    public String region() {
        return get("region", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets {@code licenseKey}.  */
        public Builder licenseKey(String value) {
            Json.put(json, "licenseKey", value);
            return this;
        }

        /** Sets {@code region}.  */
        public Builder region(String value) {
            Json.put(json, "region", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityNewrelicDestinationConfig build() {

            Json.require(json, "licenseKey");

            return of(Json.copy(json));
        }
    }
}
