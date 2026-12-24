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
public final class AnthropicContainer extends JsonValue {

    private AnthropicContainer(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicContainer of(Object raw) {
        return raw == null ? null : new AnthropicContainer(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "expires_at") && Json.has(raw, "id") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public String expiresAt() {
        return get("expires_at", Json::string);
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
     * @return JSON field {@code skills}, {@code null} (a list or map: empty) when absent
     */
    public List<AnthropicContainerSkill> skills() {
        return getList("skills", Json.list(AnthropicContainerSkill::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code expires_at}.  */
        public Builder expiresAt(String value) {
            Json.put(json, "expires_at", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code skills}.  */
        public Builder skills(List<AnthropicContainerSkill> value) {
            Json.put(json, "skills", value);
            return this;
        }

        /** Sets {@code skills}.  */
        public Builder skills(AnthropicContainerSkill... values) {
            Json.put(json, "skills", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code skills}.  */
        public Builder addSkill(AnthropicContainerSkill value) {
            Json.add(json, "skills", value);
            return this;
        }

        /** Adds one entry to {@code skills}.  */
        public Builder addSkill(UnaryOperator<AnthropicContainerSkill.Builder> spec) {
            Json.add(json, "skills", spec.apply(AnthropicContainerSkill.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code skills}. */
        public Builder skillsNull() {
            json.put("skills", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AnthropicContainer build() {

            Json.require(json, "expires_at");

            Json.require(json, "id");

            return of(Json.copy(json));
        }
    }
}
