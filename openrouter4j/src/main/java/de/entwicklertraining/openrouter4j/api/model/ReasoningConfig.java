package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Configuration for reasoning mode in the response
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ReasoningConfig extends JsonValue {

    private ReasoningConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ReasoningConfig of(Object raw) {
        return raw == null ? null : new ReasoningConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code context}, {@code null} (a list or map: empty) when absent
     */
    public ReasoningContext context() {
        return get("context", ReasoningContext::of);
    }

    /**
     *
     *
     * @return JSON field {@code effort}, {@code null} (a list or map: empty) when absent
     */
    public ReasoningEffort effort() {
        return get("effort", ReasoningEffort::of);
    }

    /**
     *
     *
     * @return JSON field {@code experimental}, {@code null} (a list or map: empty) when absent
     */
    public ExperimentalReasoning experimental() {
        return get("experimental", ExperimentalReasoning::of);
    }

    /**
     *
     *
     * @return JSON field {@code mode}, {@code null} (a list or map: empty) when absent
     */
    public ReasoningMode mode() {
        return get("mode", ReasoningMode::of);
    }

    /**
     *
     *
     * @return JSON field {@code summary}, {@code null} (a list or map: empty) when absent
     */
    public ReasoningSummaryVerbosity summary() {
        return get("summary", ReasoningSummaryVerbosity::of);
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
     * @return JSON field {@code max_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxTokens() {
        return get("max_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code context}.  */
        public Builder context(ReasoningContext value) {
            Json.put(json, "context", value);
            return this;
        }

        /** Sets {@code context}.  */
        public Builder context(String value) {
            Json.put(json, "context", ReasoningContext.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code context}. */
        public Builder contextNull() {
            json.put("context", JSONObject.NULL);
            return this;
        }

        /** Sets {@code effort}.  */
        public Builder effort(ReasoningEffort value) {
            Json.put(json, "effort", value);
            return this;
        }

        /** Sets {@code effort}.  */
        public Builder effort(String value) {
            Json.put(json, "effort", ReasoningEffort.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code effort}. */
        public Builder effortNull() {
            json.put("effort", JSONObject.NULL);
            return this;
        }

        /** Sets {@code experimental}.  */
        public Builder experimental(ExperimentalReasoning value) {
            Json.put(json, "experimental", value);
            return this;
        }

        /** Sets {@code experimental}.  */
        public Builder experimental(UnaryOperator<ExperimentalReasoning.Builder> spec) {
            Json.put(json, "experimental", spec.apply(ExperimentalReasoning.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code experimental}. */
        public Builder experimentalNull() {
            json.put("experimental", JSONObject.NULL);
            return this;
        }

        /** Sets {@code mode}.  */
        public Builder mode(ReasoningMode value) {
            Json.put(json, "mode", value);
            return this;
        }

        /** Sets {@code mode}.  */
        public Builder mode(String value) {
            Json.put(json, "mode", ReasoningMode.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code mode}. */
        public Builder modeNull() {
            json.put("mode", JSONObject.NULL);
            return this;
        }

        /** Sets {@code summary}.  */
        public Builder summary(ReasoningSummaryVerbosity value) {
            Json.put(json, "summary", value);
            return this;
        }

        /** Sets {@code summary}.  */
        public Builder summary(String value) {
            Json.put(json, "summary", ReasoningSummaryVerbosity.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code summary}. */
        public Builder summaryNull() {
            json.put("summary", JSONObject.NULL);
            return this;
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

        /** Sends an explicit JSON {@code null} for {@code enabled}. */
        public Builder enabledNull() {
            json.put("enabled", JSONObject.NULL);
            return this;
        }

        /** Sets {@code max_tokens}.  */
        public Builder maxTokens(Long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sets {@code max_tokens}.  */
        public Builder maxTokens(long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_tokens}. */
        public Builder maxTokensNull() {
            json.put("max_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ReasoningConfig build() {

            return of(Json.copy(json));
        }
    }
}
