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
public final class FusionServerToolConfigToolsItem extends JsonValue {

    private FusionServerToolConfigToolsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FusionServerToolConfigToolsItem of(Object raw) {
        return raw == null ? null : new FusionServerToolConfigToolsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "type") && raw != null;
    }

    /**
     * Optional configuration forwarded as the tool's `parameters` object.
     *
     * @return JSON field {@code parameters}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> parameters() {
        return getMap("parameters", Json.map(Json::any));
    }

    /**
     * Server tool type identifier (e.g. "openrouter:web_search", "openrouter:web_fetch").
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

        /** Sets {@code parameters}. Optional configuration forwarded as the tool's `parameters` object. */
        public Builder parameters(Map<String, Object> value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Sets {@code parameters}. Optional configuration forwarded as the tool's `parameters` object. */
        public Builder parameters(org.json.JSONObject value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Adds one entry to {@code parameters}. Optional configuration forwarded as the tool's `parameters` object. */
        public Builder addParameter(String key, Object value) {
            Json.entry(json, "parameters", key, value);
            return this;
        }

        /** Sets {@code type}. Server tool type identifier (e.g. "openrouter:web_search", "openrouter:web_fetch"). */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FusionServerToolConfigToolsItem build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
