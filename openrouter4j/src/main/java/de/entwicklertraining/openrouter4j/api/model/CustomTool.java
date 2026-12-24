package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Custom tool configuration
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CustomTool extends JsonValue {

    private CustomTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CustomTool of(Object raw) {
        return raw == null ? null : new CustomTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "custom") && raw != null;
    }

    /**
     * Lets the model keep working after calling this tool instead of waiting for its output. The tool is still executed by the client; return the result in a later request as a `function_call_output` with the original `call_id`. Only honored by providers whose Responses API supports async tools; ignored elsewhere.
     *
     * @return JSON field {@code async}, {@code null} (a list or map: empty) when absent
     */
    public Boolean async() {
        return get("async", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code defer_loading}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deferLoading() {
        return get("defer_loading", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code description}, {@code null} (a list or map: empty) when absent
     */
    public String description() {
        return get("description", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    public CustomToolFormat format() {
        return get("format", CustomToolFormat::of);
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
            json.put("type", "custom");
        }

        /** Sets {@code async}. Lets the model keep working after calling this tool instead of waiting for its output. The tool is still executed by the client; return the result in a later request as a `function_call_output` with the original `call_id`. Only honored by providers whose Responses API supports async tools; ignored elsewhere. */
        public Builder async(Boolean value) {
            Json.put(json, "async", value);
            return this;
        }

        /** Sets {@code async}. Lets the model keep working after calling this tool instead of waiting for its output. The tool is still executed by the client; return the result in a later request as a `function_call_output` with the original `call_id`. Only honored by providers whose Responses API supports async tools; ignored elsewhere. */
        public Builder async(boolean value) {
            Json.put(json, "async", value);
            return this;
        }

        /** Sets {@code defer_loading}.  */
        public Builder deferLoading(Boolean value) {
            Json.put(json, "defer_loading", value);
            return this;
        }

        /** Sets {@code defer_loading}.  */
        public Builder deferLoading(boolean value) {
            Json.put(json, "defer_loading", value);
            return this;
        }

        /** Sets {@code description}.  */
        public Builder description(String value) {
            Json.put(json, "description", value);
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(CustomToolFormat value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(CustomToolFormatText value) {
            Json.put(json, "format", CustomToolFormat.of(value));
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(CustomToolFormatGrammar value) {
            Json.put(json, "format", CustomToolFormat.of(value));
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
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

        public CustomTool build() {

            Json.require(json, "name");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
