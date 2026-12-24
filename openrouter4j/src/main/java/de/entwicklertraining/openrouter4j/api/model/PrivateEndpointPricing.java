package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Negotiated per-token rates reported for requests routed to this endpoint. If you create an endpoint without `pricing`, `prompt` and `completion` default to 0, and Activity, Logs, and Broadcast exports report $0 cost for its requests.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PrivateEndpointPricing extends JsonValue {

    private PrivateEndpointPricing(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointPricing of(Object raw) {
        return raw == null ? null : new PrivateEndpointPricing(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "completion") && Json.has(raw, "prompt") && raw != null;
    }

    /**
     * USD per cache-read prompt token, as a decimal string. When omitted, inherited from the public endpoint of the same model and provider: scaled by its cache-read to prompt ratio, or left at the pricing strategy default when it publishes no cache-read rate. Required when there is no such endpoint and the provider bills cache reads.
     *
     * @return JSON field {@code cache_read}, {@code null} (a list or map: empty) when absent
     */
    public String cacheRead() {
        return get("cache_read", Json::string);
    }

    /**
     * USD per cache-write prompt token, as a decimal string. When omitted, inherited from the public endpoint of the same model and provider: scaled by its cache-write to prompt ratio, or left at the pricing strategy default when it publishes no cache-write rate. Required when there is no such endpoint and the provider bills cache writes.
     *
     * @return JSON field {@code cache_write}, {@code null} (a list or map: empty) when absent
     */
    public String cacheWrite() {
        return get("cache_write", Json::string);
    }

    /**
     * USD per completion token, as a decimal string.
     *
     * @return JSON field {@code completion}, {@code null} (a list or map: empty) when absent
     */
    public String completion() {
        return get("completion", Json::string);
    }

    /**
     * USD per prompt token, as a decimal string.
     *
     * @return JSON field {@code prompt}, {@code null} (a list or map: empty) when absent
     */
    public String prompt() {
        return get("prompt", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code cache_read}. USD per cache-read prompt token, as a decimal string. When omitted, inherited from the public endpoint of the same model and provider: scaled by its cache-read to prompt ratio, or left at the pricing strategy default when it publishes no cache-read rate. Required when there is no such endpoint and the provider bills cache reads. */
        public Builder cacheRead(String value) {
            Json.put(json, "cache_read", value);
            return this;
        }

        /** Sets {@code cache_write}. USD per cache-write prompt token, as a decimal string. When omitted, inherited from the public endpoint of the same model and provider: scaled by its cache-write to prompt ratio, or left at the pricing strategy default when it publishes no cache-write rate. Required when there is no such endpoint and the provider bills cache writes. */
        public Builder cacheWrite(String value) {
            Json.put(json, "cache_write", value);
            return this;
        }

        /** Sets {@code completion}. USD per completion token, as a decimal string. */
        public Builder completion(String value) {
            Json.put(json, "completion", value);
            return this;
        }

        /** Sets {@code prompt}. USD per prompt token, as a decimal string. */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointPricing build() {

            Json.require(json, "completion");

            Json.require(json, "prompt");

            return of(Json.copy(json));
        }
    }
}
