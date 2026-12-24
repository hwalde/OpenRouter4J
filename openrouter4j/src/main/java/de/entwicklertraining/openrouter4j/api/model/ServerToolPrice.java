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
public final class ServerToolPrice extends JsonValue {

    private ServerToolPrice(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ServerToolPrice of(Object raw) {
        return raw == null ? null : new ServerToolPrice(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "max_units_per_call") && Json.has(raw, "mode") && Json.has(raw, "price") && Json.has(raw, "unit") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code max_units_per_call}, {@code null} (a list or map: empty) when absent
     */
    public Long maxUnitsPerCall() {
        return get("max_units_per_call", Json::integer);
    }

    /**
     * The `parameters.mode` this price applies to; null for prices that do not depend on the mode. A request bills exactly one `request` row
     *
     * @return JSON field {@code mode}, {@code null} (a list or map: empty) when absent
     */
    public String mode() {
        return get("mode", Json::string);
    }

    /**
     * USD per unit, as a decimal string
     *
     * @return JSON field {@code price}, {@code null} (a list or map: empty) when absent
     */
    public String price() {
        return get("price", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code unit}, {@code null} (a list or map: empty) when absent
     */
    public String unit() {
        return get("unit", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code max_units_per_call}.  */
        public Builder maxUnitsPerCall(Long value) {
            Json.put(json, "max_units_per_call", value);
            return this;
        }

        /** Sets {@code max_units_per_call}.  */
        public Builder maxUnitsPerCall(long value) {
            Json.put(json, "max_units_per_call", value);
            return this;
        }

        /** Sets {@code mode}. The `parameters.mode` this price applies to; null for prices that do not depend on the mode. A request bills exactly one `request` row */
        public Builder mode(String value) {
            Json.put(json, "mode", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code mode}. */
        public Builder modeNull() {
            json.put("mode", JSONObject.NULL);
            return this;
        }

        /** Sets {@code price}. USD per unit, as a decimal string */
        public Builder price(String value) {
            Json.put(json, "price", value);
            return this;
        }

        /** Sets {@code unit}.  */
        public Builder unit(String value) {
            Json.put(json, "unit", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ServerToolPrice build() {

            Json.require(json, "max_units_per_call");

            Json.require(json, "mode");

            Json.require(json, "price");

            Json.require(json, "unit");

            return of(Json.copy(json));
        }
    }
}
