package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * JSON Schema response format for structured outputs
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatFormatJsonSchemaConfig extends JsonValue {

    private ChatFormatJsonSchemaConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatFormatJsonSchemaConfig of(Object raw) {
        return raw == null ? null : new ChatFormatJsonSchemaConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "json_schema") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code json_schema}, {@code null} (a list or map: empty) when absent
     */
    public ChatJsonSchemaConfig jsonSchema() {
        return get("json_schema", ChatJsonSchemaConfig::of);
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
            json.put("type", "json_schema");
        }

        /** Sets {@code json_schema}.  */
        public Builder jsonSchema(ChatJsonSchemaConfig value) {
            Json.put(json, "json_schema", value);
            return this;
        }

        /** Sets {@code json_schema}.  */
        public Builder jsonSchema(UnaryOperator<ChatJsonSchemaConfig.Builder> spec) {
            Json.put(json, "json_schema", spec.apply(ChatJsonSchemaConfig.builder()).build());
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

        public ChatFormatJsonSchemaConfig build() {

            Json.require(json, "json_schema");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
