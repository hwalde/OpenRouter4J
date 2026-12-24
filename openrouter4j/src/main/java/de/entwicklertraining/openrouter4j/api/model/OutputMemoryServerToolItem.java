package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An openrouter:memory server tool output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputMemoryServerToolItem extends JsonValue {

    private OutputMemoryServerToolItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputMemoryServerToolItem of(Object raw) {
        return raw == null ? null : new OutputMemoryServerToolItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:memory") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code action}, {@code null} (a list or map: empty) when absent
     */
    public String action() {
        return get("action", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code key}, {@code null} (a list or map: empty) when absent
     */
    public String key() {
        return get("key", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public ToolCallStatus status() {
        return get("status", ToolCallStatus::of);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code value}, {@code null} (a list or map: empty) when absent
     */
    public Object value() {
        return get("value", Json::any);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "openrouter:memory");
        }

        /** Sets {@code action}.  */
        public Builder action(String value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code key}.  */
        public Builder key(String value) {
            Json.put(json, "key", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(ToolCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", ToolCallStatus.of(value));
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code value}.  */
        public Builder value(Object value) {
            Json.put(json, "value", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code value}. */
        public Builder valueNull() {
            json.put("value", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OutputMemoryServerToolItem build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
