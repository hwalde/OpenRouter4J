package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Information about the top provider for this model
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class TopProviderInfo extends JsonValue {

    private TopProviderInfo(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static TopProviderInfo of(Object raw) {
        return raw == null ? null : new TopProviderInfo(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "is_moderated") && raw != null;
    }

    /**
     * Context length from the top provider
     *
     * @return JSON field {@code context_length}, {@code null} (a list or map: empty) when absent
     */
    public Long contextLength() {
        return get("context_length", Json::integer);
    }

    /**
     * Whether the top provider moderates content
     *
     * @return JSON field {@code is_moderated}, {@code null} (a list or map: empty) when absent
     */
    public Boolean isModerated() {
        return get("is_moderated", Json::bool);
    }

    /**
     * Maximum completion tokens from the top provider. Input and output tokens share the context window, so the effective maximum output for a request is further limited by the context remaining after input tokens.
     *
     * @return JSON field {@code max_completion_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxCompletionTokens() {
        return get("max_completion_tokens", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code context_length}. Context length from the top provider */
        public Builder contextLength(Long value) {
            Json.put(json, "context_length", value);
            return this;
        }

        /** Sets {@code context_length}. Context length from the top provider */
        public Builder contextLength(long value) {
            Json.put(json, "context_length", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code context_length}. */
        public Builder contextLengthNull() {
            json.put("context_length", JSONObject.NULL);
            return this;
        }

        /** Sets {@code is_moderated}. Whether the top provider moderates content */
        public Builder isModerated(Boolean value) {
            Json.put(json, "is_moderated", value);
            return this;
        }

        /** Sets {@code is_moderated}. Whether the top provider moderates content */
        public Builder isModerated(boolean value) {
            Json.put(json, "is_moderated", value);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Maximum completion tokens from the top provider. Input and output tokens share the context window, so the effective maximum output for a request is further limited by the context remaining after input tokens. */
        public Builder maxCompletionTokens(Long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Maximum completion tokens from the top provider. Input and output tokens share the context window, so the effective maximum output for a request is further limited by the context remaining after input tokens. */
        public Builder maxCompletionTokens(long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_completion_tokens}. */
        public Builder maxCompletionTokensNull() {
            json.put("max_completion_tokens", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public TopProviderInfo build() {

            Json.require(json, "is_moderated");

            return of(Json.copy(json));
        }
    }
}
