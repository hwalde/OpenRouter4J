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
public final class GuardrailModerationPolicyConfigContentFiltersItem extends JsonValue {

    private GuardrailModerationPolicyConfigContentFiltersItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailModerationPolicyConfigContentFiltersItem of(Object raw) {
        return raw == null ? null : new GuardrailModerationPolicyConfigContentFiltersItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "action") && Json.has(raw, "pattern") && raw != null;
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
     * @return JSON field {@code label}, {@code null} (a list or map: empty) when absent
     */
    public String label() {
        return get("label", Json::string);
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
     * @return JSON field {@code pattern}, {@code null} (a list or map: empty) when absent
     */
    public String pattern() {
        return get("pattern", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code action}.  */
        public Builder action(String value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sets {@code label}.  */
        public Builder label(String value) {
            Json.put(json, "label", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code label}. */
        public Builder labelNull() {
            json.put("label", JSONObject.NULL);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code name}. */
        public Builder nameNull() {
            json.put("name", JSONObject.NULL);
            return this;
        }

        /** Sets {@code pattern}.  */
        public Builder pattern(String value) {
            Json.put(json, "pattern", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GuardrailModerationPolicyConfigContentFiltersItem build() {

            Json.require(json, "action");

            Json.require(json, "pattern");

            return of(Json.copy(json));
        }
    }
}
