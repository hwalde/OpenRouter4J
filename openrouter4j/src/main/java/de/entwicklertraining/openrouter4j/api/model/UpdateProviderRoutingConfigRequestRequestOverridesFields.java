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
public final class UpdateProviderRoutingConfigRequestRequestOverridesFields extends JsonValue {

    private UpdateProviderRoutingConfigRequestRequestOverridesFields(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UpdateProviderRoutingConfigRequestRequestOverridesFields of(Object raw) {
        return raw == null ? null : new UpdateProviderRoutingConfigRequestRequestOverridesFields(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code provider.allow_fallbacks}, {@code null} (a list or map: empty) when absent
     */
    public String providerAllowFallbacks() {
        return get("provider.allow_fallbacks", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider.ignore}, {@code null} (a list or map: empty) when absent
     */
    public String providerIgnore() {
        return get("provider.ignore", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider.only}, {@code null} (a list or map: empty) when absent
     */
    public String providerOnly() {
        return get("provider.only", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider.order}, {@code null} (a list or map: empty) when absent
     */
    public String providerOrder() {
        return get("provider.order", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider.sort}, {@code null} (a list or map: empty) when absent
     */
    public String providerSort() {
        return get("provider.sort", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code provider.allow_fallbacks}.  */
        public Builder providerAllowFallbacks(String value) {
            Json.put(json, "provider.allow_fallbacks", value);
            return this;
        }

        /** Sets {@code provider.ignore}.  */
        public Builder providerIgnore(String value) {
            Json.put(json, "provider.ignore", value);
            return this;
        }

        /** Sets {@code provider.only}.  */
        public Builder providerOnly(String value) {
            Json.put(json, "provider.only", value);
            return this;
        }

        /** Sets {@code provider.order}.  */
        public Builder providerOrder(String value) {
            Json.put(json, "provider.order", value);
            return this;
        }

        /** Sets {@code provider.sort}.  */
        public Builder providerSort(String value) {
            Json.put(json, "provider.sort", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UpdateProviderRoutingConfigRequestRequestOverridesFields build() {

            return of(Json.copy(json));
        }
    }
}
