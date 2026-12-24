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
public final class AnthropicToolUnionCustomInputSchema extends JsonValue {

    private AnthropicToolUnionCustomInputSchema(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicToolUnionCustomInputSchema of(Object raw) {
        return raw == null ? null : new AnthropicToolUnionCustomInputSchema(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "object") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code properties}, {@code null} (a list or map: empty) when absent
     */
    public Object properties() {
        return get("properties", Json::any);
    }

    /**
     *
     *
     * @return JSON field {@code required}, {@code null} (a list or map: empty) when absent
     */
    public List<String> required() {
        return getList("required", Json.list(Json::string));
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
            json.put("type", "object");
        }

        /** Sets {@code properties}.  */
        public Builder properties(Object value) {
            Json.put(json, "properties", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code properties}. */
        public Builder propertiesNull() {
            json.put("properties", JSONObject.NULL);
            return this;
        }

        /** Sets {@code required}.  */
        public Builder required(List<String> value) {
            Json.put(json, "required", value);
            return this;
        }

        /** Sets {@code required}.  */
        public Builder required(String... values) {
            Json.put(json, "required", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code required}.  */
        public Builder addRequired(String value) {
            Json.add(json, "required", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code required}. */
        public Builder requiredNull() {
            json.put("required", JSONObject.NULL);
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

        public AnthropicToolUnionCustomInputSchema build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
