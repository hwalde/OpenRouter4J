package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A compound filter that combines multiple comparison or compound filters
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CompoundFilter extends JsonValue {

    private CompoundFilter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CompoundFilter of(Object raw) {
        return raw == null ? null : new CompoundFilter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "and", "or") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code filters}, {@code null} (a list or map: empty) when absent
     */
    public List<Map<String, Object>> filters() {
        return getList("filters", Json.list(Json.map(Json::any)));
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
        }

        /** Sets {@code filters}.  */
        public Builder filters(List<Map<String, Object>> value) {
            Json.put(json, "filters", value);
            return this;
        }

        /** Adds one entry to {@code filters}.  */
        public Builder addFilter(Map<String, Object> value) {
            Json.add(json, "filters", value);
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

        public CompoundFilter build() {

            Json.require(json, "filters");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
