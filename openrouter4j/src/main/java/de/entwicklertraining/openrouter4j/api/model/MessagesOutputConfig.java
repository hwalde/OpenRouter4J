package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Configuration for controlling output behavior. Supports the effort parameter and structured output format.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class MessagesOutputConfig extends JsonValue {

    private MessagesOutputConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesOutputConfig of(Object raw) {
        return raw == null ? null : new MessagesOutputConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * How much effort the model should put into its response. Higher effort levels may result in more thorough analysis but take longer. Valid values are `low`, `medium`, `high`, `xhigh`, or `max`.
     *
     * @return JSON field {@code effort}, {@code null} (a list or map: empty) when absent
     */
    public String effort() {
        return get("effort", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code format}, {@code null} (a list or map: empty) when absent
     */
    public MessagesOutputConfigFormat format() {
        return get("format", MessagesOutputConfigFormat::of);
    }

    /**
     *
     *
     * @return JSON field {@code task_budget}, {@code null} (a list or map: empty) when absent
     */
    public MessagesOutputConfigTaskBudget taskBudget() {
        return get("task_budget", MessagesOutputConfigTaskBudget::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code effort}. How much effort the model should put into its response. Higher effort levels may result in more thorough analysis but take longer. Valid values are `low`, `medium`, `high`, `xhigh`, or `max`. */
        public Builder effort(String value) {
            Json.put(json, "effort", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code effort}. */
        public Builder effortNull() {
            json.put("effort", JSONObject.NULL);
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(MessagesOutputConfigFormat value) {
            Json.put(json, "format", value);
            return this;
        }

        /** Sets {@code format}.  */
        public Builder format(UnaryOperator<MessagesOutputConfigFormat.Builder> spec) {
            Json.put(json, "format", spec.apply(MessagesOutputConfigFormat.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code format}. */
        public Builder formatNull() {
            json.put("format", JSONObject.NULL);
            return this;
        }

        /** Sets {@code task_budget}.  */
        public Builder taskBudget(MessagesOutputConfigTaskBudget value) {
            Json.put(json, "task_budget", value);
            return this;
        }

        /** Sets {@code task_budget}.  */
        public Builder taskBudget(UnaryOperator<MessagesOutputConfigTaskBudget.Builder> spec) {
            Json.put(json, "task_budget", spec.apply(MessagesOutputConfigTaskBudget.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code task_budget}. */
        public Builder taskBudgetNull() {
            json.put("task_budget", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public MessagesOutputConfig build() {

            return of(Json.copy(json));
        }
    }
}
