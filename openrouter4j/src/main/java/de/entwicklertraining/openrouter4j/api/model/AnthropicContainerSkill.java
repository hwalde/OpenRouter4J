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
public final class AnthropicContainerSkill extends JsonValue {

    private AnthropicContainerSkill(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicContainerSkill of(Object raw) {
        return raw == null ? null : new AnthropicContainerSkill(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "anthropic", "custom") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code skill_id}, {@code null} (a list or map: empty) when absent
     */
    public String skillId() {
        return get("skill_id", Json::string);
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
     * @return JSON field {@code version}, {@code null} (a list or map: empty) when absent
     */
    public String version() {
        return get("version", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code skill_id}.  */
        public Builder skillId(String value) {
            Json.put(json, "skill_id", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code version}.  */
        public Builder version(String value) {
            Json.put(json, "version", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AnthropicContainerSkill build() {

            Json.require(json, "skill_id");

            Json.require(json, "type");

            Json.require(json, "version");

            return of(Json.copy(json));
        }
    }
}
