package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Details of a provider response for a generation attempt
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ProviderResponse extends JsonValue {

    private ProviderResponse(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ProviderResponse of(Object raw) {
        return raw == null ? null : new ProviderResponse(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "status") && raw != null;
    }

    /**
     * Internal endpoint identifier
     *
     * @return JSON field {@code endpoint_id}, {@code null} (a list or map: empty) when absent
     */
    public String endpointId() {
        return get("endpoint_id", Json::string);
    }

    /**
     * Upstream provider response identifier
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * Whether the request used a bring-your-own-key
     *
     * @return JSON field {@code is_byok}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isByok() {
        return get("is_byok", Json::bool);
    }

    /**
     * Response latency in milliseconds
     *
     * @return JSON field {@code latency}, {@code null} (a list or map: empty) when absent
     */
    public Double latency() {
        return get("latency", Json::number);
    }

    /**
     * Canonical model slug
     *
     * @return JSON field {@code model_permaslug}, {@code null} (a list or map: empty) when absent
     */
    public String modelPermaslug() {
        return get("model_permaslug", Json::string);
    }

    /**
     * Name of the provider
     *
     * @return JSON field {@code provider_name}, {@code null} (a list or map: empty) when absent
     */
    public String providerName() {
        return get("provider_name", Json::string);
    }

    /**
     * The service tier this request was routed to (e.g. flex, priority). The tier actually applied and billed is determined by the provider response and may differ.
     *
     * @return JSON field {@code routed_service_tier}, {@code null} (a list or map: empty) when absent
     */
    public String routedServiceTier() {
        return get("routed_service_tier", Json::string);
    }

    /**
     * HTTP status code from the provider
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public Long status() {
        return get("status", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code endpoint_id}. Internal endpoint identifier */
        public Builder endpointId(String value) {
            Json.put(json, "endpoint_id", value);
            return this;
        }

        /** Sets {@code id}. Upstream provider response identifier */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code is_byok}. Whether the request used a bring-your-own-key */
        public Builder isByok(Boolean value) {
            Json.put(json, "is_byok", value);
            return this;
        }

        /** Sets {@code is_byok}. Whether the request used a bring-your-own-key */
        public Builder isByok(boolean value) {
            Json.put(json, "is_byok", value);
            return this;
        }

        /** Sets {@code latency}. Response latency in milliseconds */
        public Builder latency(Double value) {
            Json.put(json, "latency", value);
            return this;
        }

        /** Sets {@code latency}. Response latency in milliseconds */
        public Builder latency(double value) {
            Json.put(json, "latency", value);
            return this;
        }

        /** Sets {@code model_permaslug}. Canonical model slug */
        public Builder modelPermaslug(String value) {
            Json.put(json, "model_permaslug", value);
            return this;
        }

        /** Sets {@code provider_name}. Name of the provider */
        public Builder providerName(String value) {
            Json.put(json, "provider_name", value);
            return this;
        }

        /** Sets {@code routed_service_tier}. The service tier this request was routed to (e.g. flex, priority). The tier actually applied and billed is determined by the provider response and may differ. */
        public Builder routedServiceTier(String value) {
            Json.put(json, "routed_service_tier", value);
            return this;
        }

        /** Sets {@code status}. HTTP status code from the provider */
        public Builder status(Long value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}. HTTP status code from the provider */
        public Builder status(long value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code status}. */
        public Builder statusNull() {
            json.put("status", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ProviderResponse build() {

            Json.require(json, "status");

            return of(Json.copy(json));
        }
    }
}
