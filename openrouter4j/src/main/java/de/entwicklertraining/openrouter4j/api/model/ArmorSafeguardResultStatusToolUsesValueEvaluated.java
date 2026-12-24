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
public final class ArmorSafeguardResultStatusToolUsesValueEvaluated extends JsonValue {

    private ArmorSafeguardResultStatusToolUsesValueEvaluated(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ArmorSafeguardResultStatusToolUsesValueEvaluated of(Object raw) {
        return raw == null ? null : new ArmorSafeguardResultStatusToolUsesValueEvaluated(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "evaluated") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code explanation}, {@code null} (a list or map: empty) when absent
     */
    public String explanation() {
        return get("explanation", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code outcome}, {@code null} (a list or map: empty) when absent
     */
    public String outcome() {
        return get("outcome", Json::string);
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
            json.put("type", "evaluated");
        }

        /** Sets {@code explanation}.  */
        public Builder explanation(String value) {
            Json.put(json, "explanation", value);
            return this;
        }

        /** Sets {@code outcome}.  */
        public Builder outcome(String value) {
            Json.put(json, "outcome", value);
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

        public ArmorSafeguardResultStatusToolUsesValueEvaluated build() {

            Json.require(json, "outcome");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
