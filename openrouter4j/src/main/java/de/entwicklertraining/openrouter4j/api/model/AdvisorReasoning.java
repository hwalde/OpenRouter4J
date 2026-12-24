package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Reasoning configuration forwarded to the advisor call. Use this to control reasoning effort and token budget for models that support extended thinking.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AdvisorReasoning extends JsonValue {

    private AdvisorReasoning(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AdvisorReasoning of(Object raw) {
        return raw == null ? null : new AdvisorReasoning(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Reasoning effort level for the advisor call.
     *
     * @return JSON field {@code effort}, {@code null} (a list or map: empty) when absent
     */
    public String effort() {
        return get("effort", Json::string);
    }

    /**
     * Maximum number of reasoning tokens the advisor may use.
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

        /** Sets {@code effort}. Reasoning effort level for the advisor call. */
        public Builder effort(String value) {
            Json.put(json, "effort", value);
            return this;
        }

        /** Sets {@code max_tokens}. Maximum number of reasoning tokens the advisor may use. */
        public Builder maxTokens(Long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sets {@code max_tokens}. Maximum number of reasoning tokens the advisor may use. */
        public Builder maxTokens(long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AdvisorReasoning build() {

            return of(Json.copy(json));
        }
    }
}
