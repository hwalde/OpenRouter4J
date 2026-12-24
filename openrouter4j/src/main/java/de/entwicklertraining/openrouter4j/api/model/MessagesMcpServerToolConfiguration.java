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
public final class MessagesMcpServerToolConfiguration extends JsonValue {

    private MessagesMcpServerToolConfiguration(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesMcpServerToolConfiguration of(Object raw) {
        return raw == null ? null : new MessagesMcpServerToolConfiguration(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code allowed_tools}, {@code null} (a list or map: empty) when absent
     */
    public List<String> allowedTools() {
        return getList("allowed_tools", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code allowed_tools}.  */
        public Builder allowedTools(List<String> value) {
            Json.put(json, "allowed_tools", value);
            return this;
        }

        /** Sets {@code allowed_tools}.  */
        public Builder allowedTools(String... values) {
            Json.put(json, "allowed_tools", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code allowed_tools}.  */
        public Builder addAllowedTool(String value) {
            Json.add(json, "allowed_tools", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code allowed_tools}. */
        public Builder allowedToolsNull() {
            json.put("allowed_tools", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enabled}.  */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}.  */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code enabled}. */
        public Builder enabledNull() {
            json.put("enabled", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesMcpServerToolConfiguration build() {

            return of(Json.copy(json));
        }
    }
}
