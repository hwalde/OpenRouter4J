package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Changes reasoning effort from this point in the conversation onward without invalidating the prompt cache for the preceding items. Place it before the user message it should apply to; it stays in effect until another configuration update. Two adjacent configuration updates are rejected. Only supported by models that accept mid-conversation effort changes.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ConfigurationUpdateItem extends JsonValue {

    private ConfigurationUpdateItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ConfigurationUpdateItem of(Object raw) {
        return raw == null ? null : new ConfigurationUpdateItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "configuration_update") && raw != null;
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
     * @return JSON field {@code reasoning}, {@code null} (a list or map: empty) when absent
     */
    public ConfigurationUpdateReasoning reasoning() {
        return get("reasoning", ConfigurationUpdateReasoning::of);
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
            json.put("type", "configuration_update");
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code id}. */
        public Builder idNull() {
            json.put("id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(ConfigurationUpdateReasoning value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(UnaryOperator<ConfigurationUpdateReasoning.Builder> spec) {
            Json.put(json, "reasoning", spec.apply(ConfigurationUpdateReasoning.builder()).build());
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

        public ConfigurationUpdateItem build() {

            Json.require(json, "reasoning");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
