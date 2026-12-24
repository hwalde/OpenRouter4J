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
public final class ArmorRule extends JsonValue {

    private ArmorRule(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ArmorRule of(Object raw) {
        return raw == null ? null : new ArmorRule(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "id") && Json.has(raw, "instructions") && raw != null;
    }

    /**
     * Stable id, unique within its source; reported as the deciding rule when it fires.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     * What the rule matches, written for the classifier.
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public String instructions() {
        return get("instructions", Json::string);
    }

    /**
     * Display name shown in verdict explanations; defaults to the id.
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     * Probability at or above which the rule counts as matched. Defaults to 0.6 for hard-deny and soft-deny rules and 0.7 for allow rules (an exception needs stronger evidence to clear a matched soft deny).
     *
     * @return JSON field {@code threshold}, {@code null} (a list or map: empty) when absent
     */
    public Double threshold() {
        return get("threshold", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code id}. Stable id, unique within its source; reported as the deciding rule when it fires. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code instructions}. What the rule matches, written for the classifier. */
        public Builder instructions(String value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code name}. Display name shown in verdict explanations; defaults to the id. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code threshold}. Probability at or above which the rule counts as matched. Defaults to 0.6 for hard-deny and soft-deny rules and 0.7 for allow rules (an exception needs stronger evidence to clear a matched soft deny). */
        public Builder threshold(Double value) {
            Json.put(json, "threshold", value);
            return this;
        }

        /** Sets {@code threshold}. Probability at or above which the rule counts as matched. Defaults to 0.6 for hard-deny and soft-deny rules and 0.7 for allow rules (an exception needs stronger evidence to clear a matched soft deny). */
        public Builder threshold(double value) {
            Json.put(json, "threshold", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ArmorRule build() {

            Json.require(json, "id");

            Json.require(json, "instructions");

            return of(Json.copy(json));
        }
    }
}
