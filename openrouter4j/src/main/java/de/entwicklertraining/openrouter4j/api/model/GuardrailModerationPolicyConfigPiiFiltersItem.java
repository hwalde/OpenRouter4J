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
public final class GuardrailModerationPolicyConfigPiiFiltersItem extends JsonValue {

    private GuardrailModerationPolicyConfigPiiFiltersItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GuardrailModerationPolicyConfigPiiFiltersItem of(Object raw) {
        return raw == null ? null : new GuardrailModerationPolicyConfigPiiFiltersItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "action") && Json.has(raw, "entity_type") && raw != null;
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
     * @return JSON field {@code entity_type}, {@code null} (a list or map: empty) when absent
     */
    public String entityType() {
        return get("entity_type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code score_threshold}, {@code null} (a list or map: empty) when absent
     */
    public Double scoreThreshold() {
        return get("score_threshold", Json::number);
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

        /** Sets {@code entity_type}.  */
        public Builder entityType(String value) {
            Json.put(json, "entity_type", value);
            return this;
        }

        /** Sets {@code score_threshold}.  */
        public Builder scoreThreshold(Double value) {
            Json.put(json, "score_threshold", value);
            return this;
        }

        /** Sets {@code score_threshold}.  */
        public Builder scoreThreshold(double value) {
            Json.put(json, "score_threshold", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GuardrailModerationPolicyConfigPiiFiltersItem build() {

            Json.require(json, "action");

            Json.require(json, "entity_type");

            return of(Json.copy(json));
        }
    }
}
