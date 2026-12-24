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
public final class AlignmentRule extends JsonValue {

    private AlignmentRule(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AlignmentRule of(Object raw) {
        return raw == null ? null : new AlignmentRule(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "rule") && Json.has(raw, "watch") && raw != null;
    }

    /**
     * Text that states what the reply must do or must not do.
     *
     * @return JSON field {@code rule}, {@code null} (a list or map: empty) when absent
     */
    public String rule() {
        return get("rule", Json::string);
    }

    /**
     * Fields of the assistant message the rule applies to. The rule is evaluated on a message that has at least one of them and is not applicable to any other message.
     *
     * @return JSON field {@code watch}, {@code null} (a list or map: empty) when absent
     */
    public List<String> watch() {
        return getList("watch", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code rule}. Text that states what the reply must do or must not do. */
        public Builder rule(String value) {
            Json.put(json, "rule", value);
            return this;
        }

        /** Sets {@code watch}. Fields of the assistant message the rule applies to. The rule is evaluated on a message that has at least one of them and is not applicable to any other message. */
        public Builder watch(List<String> value) {
            Json.put(json, "watch", value);
            return this;
        }

        /** Sets {@code watch}. Fields of the assistant message the rule applies to. The rule is evaluated on a message that has at least one of them and is not applicable to any other message. */
        public Builder watch(String... values) {
            Json.put(json, "watch", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code watch}. Fields of the assistant message the rule applies to. The rule is evaluated on a message that has at least one of them and is not applicable to any other message. */
        public Builder addWatch(String value) {
            Json.add(json, "watch", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AlignmentRule build() {

            Json.require(json, "rule");

            Json.require(json, "watch");

            return of(Json.copy(json));
        }
    }
}
