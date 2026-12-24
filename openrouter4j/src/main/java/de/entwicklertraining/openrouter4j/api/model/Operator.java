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
public final class Operator extends JsonValue {

    private Operator(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static Operator of(Object raw) {
        return raw == null ? null : new Operator(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "value_type", "scalar", "array") && raw != null;
    }

    /**
     * Operator identifier used in filter definitions
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Whether the operator expects a single value or an array
     *
     * @return JSON field {@code value_type}, {@code null} (a list or map: empty) when absent
     */
    public String valueType() {
        return get("value_type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code name}. Operator identifier used in filter definitions */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code value_type}. Whether the operator expects a single value or an array */
        public Builder valueType(String value) {
            Json.put(json, "value_type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public Operator build() {

            Json.require(json, "name");

            Json.require(json, "value_type");

            return of(Json.copy(json));
        }
    }
}
