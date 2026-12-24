package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Optional structured filter rules controlling which events are forwarded.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ObservabilityFilterRulesConfigNullable extends JsonValue {

    private ObservabilityFilterRulesConfigNullable(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityFilterRulesConfigNullable of(Object raw) {
        return raw == null ? null : new ObservabilityFilterRulesConfigNullable(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "groups") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code groups}, {@code null} (a list or map: empty) when absent
     */
    public List<ObservabilityFilterRuleGroup> groups() {
        return getList("groups", Json.list(ObservabilityFilterRuleGroup::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets {@code groups}.  */
        public Builder groups(List<ObservabilityFilterRuleGroup> value) {
            Json.put(json, "groups", value);
            return this;
        }

        /** Sets {@code groups}.  */
        public Builder groups(ObservabilityFilterRuleGroup... values) {
            Json.put(json, "groups", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code groups}.  */
        public Builder addGroup(ObservabilityFilterRuleGroup value) {
            Json.add(json, "groups", value);
            return this;
        }

        /** Adds one entry to {@code groups}.  */
        public Builder addGroup(UnaryOperator<ObservabilityFilterRuleGroup.Builder> spec) {
            Json.add(json, "groups", spec.apply(ObservabilityFilterRuleGroup.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityFilterRulesConfigNullable build() {

            Json.require(json, "groups");

            return of(Json.copy(json));
        }
    }
}
