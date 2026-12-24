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
public final class ArmorEnvironmentEntry extends JsonValue {

    private ArmorEnvironmentEntry(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ArmorEnvironmentEntry of(Object raw) {
        return raw == null ? null : new ArmorEnvironmentEntry(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "name") && Json.has(raw, "value") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public String value() {
        return get("value", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(String value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ArmorEnvironmentEntry build() {

            Json.require(json, "name");

            Json.require(json, "value");

            return of(Json.copy(json));
        }
    }
}
