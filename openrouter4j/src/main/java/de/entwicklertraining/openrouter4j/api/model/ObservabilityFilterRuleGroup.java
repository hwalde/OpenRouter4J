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
public final class ObservabilityFilterRuleGroup extends JsonValue {

    private ObservabilityFilterRuleGroup(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ObservabilityFilterRuleGroup of(Object raw) {
        return raw == null ? null : new ObservabilityFilterRuleGroup(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "rules") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code logic}, {@code null} (a list or map: empty) when absent
     */
    public String logic() {
        return get("logic", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code rules}, {@code null} (a list or map: empty) when absent
     */
    public List<ObservabilityFilterRuleGroupRulesItem> rules() {
        return getList("rules", Json.list(ObservabilityFilterRuleGroupRulesItem::of));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code logic}.  */
        public Builder logic(String value) {
            Json.put(json, "logic", value);
            return this;
        }

        /** Sets {@code rules}.  */
        public Builder rules(List<ObservabilityFilterRuleGroupRulesItem> value) {
            Json.put(json, "rules", value);
            return this;
        }

        /** Sets {@code rules}.  */
        public Builder rules(ObservabilityFilterRuleGroupRulesItem... values) {
            Json.put(json, "rules", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code rules}.  */
        public Builder addRule(ObservabilityFilterRuleGroupRulesItem value) {
            Json.add(json, "rules", value);
            return this;
        }

        /** Adds one entry to {@code rules}.  */
        public Builder addRule(UnaryOperator<ObservabilityFilterRuleGroupRulesItem.Builder> spec) {
            Json.add(json, "rules", spec.apply(ObservabilityFilterRuleGroupRulesItem.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ObservabilityFilterRuleGroup build() {

            Json.require(json, "rules");

            return of(Json.copy(json));
        }
    }
}
