package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * OpenRouter built-in server tool: returns the current date and time
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DatetimeServerTool extends JsonValue {

    private DatetimeServerTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DatetimeServerTool of(Object raw) {
        return raw == null ? null : new DatetimeServerTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:datetime") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code parameters}, {@code null} (a list or map: empty) when absent
     */
    public DatetimeServerToolConfig parameters() {
        return get("parameters", DatetimeServerToolConfig::of);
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
            json.put("type", "openrouter:datetime");
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(DatetimeServerToolConfig value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(UnaryOperator<DatetimeServerToolConfig.Builder> spec) {
            Json.put(json, "parameters", spec.apply(DatetimeServerToolConfig.builder()).build());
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

        public DatetimeServerTool build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
