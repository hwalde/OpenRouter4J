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
public final class FusionPluginToolsItem extends JsonValue {

    private FusionPluginToolsItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FusionPluginToolsItem of(Object raw) {
        return raw == null ? null : new FusionPluginToolsItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "type") && raw != null;
    }

    /**
     * Optional configuration forwarded as the tool's `parameters` object.
     *
     * @return JSON field {@code parameters}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, FusionPluginToolsItemParametersValue> parameters() {
        return getMap("parameters", Json.map(FusionPluginToolsItemParametersValue::of));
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
        public Builder parameters(Map<String, FusionPluginToolsItemParametersValue> value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Adds one entry to {@code parameters}. Optional configuration forwarded as the tool's `parameters` object. */
        public Builder addParameter(String key, FusionPluginToolsItemParametersValue value) {
            Json.entry(json, "parameters", key, value);
            return this;
        }

        /** Adds one entry to {@code parameters}. Optional configuration forwarded as the tool's `parameters` object. */
        public Builder addParameter(String key, String value) {
            Json.entry(json, "parameters", key, FusionPluginToolsItemParametersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code parameters}. Optional configuration forwarded as the tool's `parameters` object. */
        public Builder addParameter(String key, Double value) {
            Json.entry(json, "parameters", key, FusionPluginToolsItemParametersValue.of(value));
            return this;
        }

        /** Adds one entry to {@code parameters}. Optional configuration forwarded as the tool's `parameters` object. */
        public Builder addParameter(String key, Boolean value) {
            Json.entry(json, "parameters", key, FusionPluginToolsItemParametersValue.of(value));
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

        public FusionPluginToolsItem build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
