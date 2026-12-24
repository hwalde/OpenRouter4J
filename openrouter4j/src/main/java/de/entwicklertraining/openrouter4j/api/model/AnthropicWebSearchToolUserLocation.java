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
public final class AnthropicWebSearchToolUserLocation extends JsonValue {

    private AnthropicWebSearchToolUserLocation(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicWebSearchToolUserLocation of(Object raw) {
        return raw == null ? null : new AnthropicWebSearchToolUserLocation(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "approximate") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code city}, {@code null} (a list or map: empty) when absent
     */
    public String city() {
        return get("city", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code country}, {@code null} (a list or map: empty) when absent
     */
    public String country() {
        return get("country", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code region}, {@code null} (a list or map: empty) when absent
     */
    public String region() {
        return get("region", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code timezone}, {@code null} (a list or map: empty) when absent
     */
    public String timezone() {
        return get("timezone", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "approximate");
        }

        /** Sets {@code city}.  */
        public Builder city(String value) {
            Json.put(json, "city", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code city}. */
        public Builder cityNull() {
            json.put("city", JSONObject.NULL);
            return this;
        }

        /** Sets {@code country}.  */
        public Builder country(String value) {
            Json.put(json, "country", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code country}. */
        public Builder countryNull() {
            json.put("country", JSONObject.NULL);
            return this;
        }

        /** Sets {@code region}.  */
        public Builder region(String value) {
            Json.put(json, "region", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code region}. */
        public Builder regionNull() {
            json.put("region", JSONObject.NULL);
            return this;
        }

        /** Sets {@code timezone}.  */
        public Builder timezone(String value) {
            Json.put(json, "timezone", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code timezone}. */
        public Builder timezoneNull() {
            json.put("timezone", JSONObject.NULL);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AnthropicWebSearchToolUserLocation build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
