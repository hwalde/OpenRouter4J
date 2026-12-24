package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Stop once cumulative token usage across the loop exceeds this threshold.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class StopServerToolsWhenMaxTokensUsed extends JsonValue {

    private StopServerToolsWhenMaxTokensUsed(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static StopServerToolsWhenMaxTokensUsed of(Object raw) {
        return raw == null ? null : new StopServerToolsWhenMaxTokensUsed(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "max_tokens_used") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code max_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxTokens() {
        return get("max_tokens", Json::integer);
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
            json.put("type", "max_tokens_used");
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

        public StopServerToolsWhenMaxTokensUsed build() {

            Json.require(json, "max_tokens");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
