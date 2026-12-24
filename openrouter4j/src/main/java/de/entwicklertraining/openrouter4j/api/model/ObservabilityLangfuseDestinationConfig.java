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
public final class ObservabilityLangfuseDestinationConfig extends JsonValue {

    private ObservabilityLangfuseDestinationConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityLangfuseDestinationConfig of(Object raw) {
        return raw == null ? null : new ObservabilityLangfuseDestinationConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "publicKey") && Json.has(raw, "secretKey") && raw != null;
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
     * @return JSON field {@code publicKey}, {@code null} (a list or map: empty) when absent
     */
    public String publicKey() {
        return get("publicKey", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code secretKey}, {@code null} (a list or map: empty) when absent
     */
    public String secretKey() {
        return get("secretKey", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code baseUrl}.  */
        public Builder baseUrl(String value) {
            Json.put(json, "baseUrl", value);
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

        /** Sets {@code publicKey}.  */
        public Builder publicKey(String value) {
            Json.put(json, "publicKey", value);
            return this;
        }

        /** Sets {@code secretKey}.  */
        public Builder secretKey(String value) {
            Json.put(json, "secretKey", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityLangfuseDestinationConfig build() {

            Json.require(json, "publicKey");

            Json.require(json, "secretKey");

            return of(Json.copy(json));
        }
    }
}
