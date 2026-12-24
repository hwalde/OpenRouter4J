package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Beta. States the listed rules to the model and evaluates every turn against them; the configuration, metadata, and error shapes may change.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AlignmentPlugin extends JsonValue {

    private AlignmentPlugin(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AlignmentPlugin of(Object raw) {
        return raw == null ? null : new AlignmentPlugin(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "id", "alignment") && raw != null;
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
     * Whether the rules are stated to the model in a system message on every provider call. Default true.
     *
     * @return JSON field {@code instruct}, {@code null} (a list or map: empty) when absent
     */
    public Boolean instruct() {
        return get("instruct", Json::bool);
    }

    /**
     * Provider calls made again after a blocked turn, in enforce mode. Default 1.
     *
     * @return JSON field {@code max_retries}, {@code null} (a list or map: empty) when absent
     */
    public Long maxRetries() {
        return get("max_retries", Json::integer);
    }

    /**
     * `enforce`: a turn that breaks a rule is withheld, retried, and finally returned as an error. `audit`: every turn is evaluated and returned. Default `audit`.
     *
     * @return JSON field {@code mode}, {@code null} (a list or map: empty) when absent
     */
    public String mode() {
        return get("mode", Json::string);
    }

    /**
     * Rules the reply must follow. Each rule is evaluated on its own.
     *
     * @return JSON field {@code rules}, {@code null} (a list or map: empty) when absent
     */
    public List<AlignmentRule> rules() {
        return getList("rules", Json.list(AlignmentRule::of));
    }

    /**
     * Probability at or above which a rule is broken, from 0.01 to 1. Default 0.7.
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
            json.put("id", "alignment");
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code instruct}. Whether the rules are stated to the model in a system message on every provider call. Default true. */
        public Builder instruct(Boolean value) {
            Json.put(json, "instruct", value);
            return this;
        }

        /** Sets {@code instruct}. Whether the rules are stated to the model in a system message on every provider call. Default true. */
        public Builder instruct(boolean value) {
            Json.put(json, "instruct", value);
            return this;
        }

        /** Sets {@code max_retries}. Provider calls made again after a blocked turn, in enforce mode. Default 1. */
        public Builder maxRetries(Long value) {
            Json.put(json, "max_retries", value);
            return this;
        }

        /** Sets {@code max_retries}. Provider calls made again after a blocked turn, in enforce mode. Default 1. */
        public Builder maxRetries(long value) {
            Json.put(json, "max_retries", value);
            return this;
        }

        /** Sets {@code mode}. `enforce`: a turn that breaks a rule is withheld, retried, and finally returned as an error. `audit`: every turn is evaluated and returned. Default `audit`. */
        public Builder mode(String value) {
            Json.put(json, "mode", value);
            return this;
        }

        /** Sets {@code rules}. Rules the reply must follow. Each rule is evaluated on its own. */
        public Builder rules(List<AlignmentRule> value) {
            Json.put(json, "rules", value);
            return this;
        }

        /** Sets {@code rules}. Rules the reply must follow. Each rule is evaluated on its own. */
        public Builder rules(AlignmentRule... values) {
            Json.put(json, "rules", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code rules}. Rules the reply must follow. Each rule is evaluated on its own. */
        public Builder addRule(AlignmentRule value) {
            Json.add(json, "rules", value);
            return this;
        }

        /** Adds one entry to {@code rules}. Rules the reply must follow. Each rule is evaluated on its own. */
        public Builder addRule(UnaryOperator<AlignmentRule.Builder> spec) {
            Json.add(json, "rules", spec.apply(AlignmentRule.builder()).build());
            return this;
        }

        /** Sets {@code threshold}. Probability at or above which a rule is broken, from 0.01 to 1. Default 0.7. */
        public Builder threshold(Double value) {
            Json.put(json, "threshold", value);
            return this;
        }

        /** Sets {@code threshold}. Probability at or above which a rule is broken, from 0.01 to 1. Default 0.7. */
        public Builder threshold(double value) {
            Json.put(json, "threshold", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AlignmentPlugin build() {

            Json.require(json, "id");

            Json.require(json, "rules");

            return of(Json.copy(json));
        }
    }
}
