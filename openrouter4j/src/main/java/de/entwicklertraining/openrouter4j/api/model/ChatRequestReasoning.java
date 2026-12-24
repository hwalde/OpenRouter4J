package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Configuration options for reasoning models
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatRequestReasoning extends JsonValue {

    private ChatRequestReasoning(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatRequestReasoning of(Object raw) {
        return raw == null ? null : new ChatRequestReasoning(Json.wire(raw));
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
     * Constrains effort on reasoning for reasoning models
     *
     * @return JSON field {@code effort}, {@code null} (a list or map: empty) when absent
     */
    public String effort() {
        return get("effort", Json::string);
    }

    /**
     * Enables reasoning with default settings. Defaults to being inferred from `effort` or `max_tokens`.
     *
     * @return JSON field {@code enabled}, {@code null} (a list or map: empty) when absent
     */
    public Boolean enabled() {
        return get("enabled", Json::bool);
    }

    /**
     * When true, the model still reasons but the reasoning is omitted from the response. Defaults to false.
     *
     * @return JSON field {@code exclude}, {@code null} (a list or map: empty) when absent
     */
    public Boolean exclude() {
        return get("exclude", Json::bool);
    }

    /**
     * Maximum number of tokens the model may spend on reasoning, for models that take a reasoning token budget instead of an effort level. Cannot be combined with `reasoning.effort` or the top-level `reasoning_effort`: a request that sets both is rejected with "Only one of "reasoning.effort" and "reasoning.max_tokens" can be specified".
     *
     * @return JSON field {@code max_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxTokens() {
        return get("max_tokens", Json::integer);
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
    public ChatReasoningSummaryVerbosityEnum summary() {
        return get("summary", ChatReasoningSummaryVerbosityEnum::of);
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

        /** Sets {@code effort}. Constrains effort on reasoning for reasoning models */
        public Builder effort(String value) {
            Json.put(json, "effort", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code effort}. */
        public Builder effortNull() {
            json.put("effort", JSONObject.NULL);
            return this;
        }

        /** Sets {@code enabled}. Enables reasoning with default settings. Defaults to being inferred from `effort` or `max_tokens`. */
        public Builder enabled(Boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code enabled}. Enables reasoning with default settings. Defaults to being inferred from `effort` or `max_tokens`. */
        public Builder enabled(boolean value) {
            Json.put(json, "enabled", value);
            return this;
        }

        /** Sets {@code exclude}. When true, the model still reasons but the reasoning is omitted from the response. Defaults to false. */
        public Builder exclude(Boolean value) {
            Json.put(json, "exclude", value);
            return this;
        }

        /** Sets {@code exclude}. When true, the model still reasons but the reasoning is omitted from the response. Defaults to false. */
        public Builder exclude(boolean value) {
            Json.put(json, "exclude", value);
            return this;
        }

        /** Sets {@code max_tokens}. Maximum number of tokens the model may spend on reasoning, for models that take a reasoning token budget instead of an effort level. Cannot be combined with `reasoning.effort` or the top-level `reasoning_effort`: a request that sets both is rejected with "Only one of "reasoning.effort" and "reasoning.max_tokens" can be specified". */
        public Builder maxTokens(Long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sets {@code max_tokens}. Maximum number of tokens the model may spend on reasoning, for models that take a reasoning token budget instead of an effort level. Cannot be combined with `reasoning.effort` or the top-level `reasoning_effort`: a request that sets both is rejected with "Only one of "reasoning.effort" and "reasoning.max_tokens" can be specified". */
        public Builder maxTokens(long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_tokens}. */
        public Builder maxTokensNull() {
            json.put("max_tokens", JSONObject.NULL);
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
        public Builder summary(ChatReasoningSummaryVerbosityEnum value) {
            Json.put(json, "summary", value);
            return this;
        }

        /** Sets {@code summary}.  */
        public Builder summary(String value) {
            Json.put(json, "summary", ChatReasoningSummaryVerbosityEnum.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code summary}. */
        public Builder summaryNull() {
            json.put("summary", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatRequestReasoning build() {

            return of(Json.copy(json));
        }
    }
}
