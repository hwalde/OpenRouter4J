package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Whether this key's account settings or guardrails require Zero Data Retention for models from each lab.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class KeyDataPolicyZdrRequired extends JsonValue {

    private KeyDataPolicyZdrRequired(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static KeyDataPolicyZdrRequired of(Object raw) {
        return raw == null ? null : new KeyDataPolicyZdrRequired(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "anthropic") && Json.has(raw, "google") && Json.has(raw, "openai") && Json.has(raw, "other") && Json.has(raw, "xai") && raw != null;
    }

    /**
     * Anthropic models
     *
     * @return JSON field {@code anthropic}, {@code null} (a list or map: empty) when absent
     */
    public Boolean anthropic() {
        return get("anthropic", Json::bool);
    }

    /**
     * Google models
     *
     * @return JSON field {@code google}, {@code null} (a list or map: empty) when absent
     */
    public Boolean google() {
        return get("google", Json::bool);
    }

    /**
     * OpenAI models
     *
     * @return JSON field {@code openai}, {@code null} (a list or map: empty) when absent
     */
    public Boolean openai() {
        return get("openai", Json::bool);
    }

    /**
     * Models from every other author
     *
     * @return JSON field {@code other}, {@code null} (a list or map: empty) when absent
     */
    public Boolean other() {
        return get("other", Json::bool);
    }

    /**
     * SpaceXSI models (author `x-ai`)
     *
     * @return JSON field {@code xai}, {@code null} (a list or map: empty) when absent
     */
    public Boolean xai() {
        return get("xai", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code anthropic}. Anthropic models */
        public Builder anthropic(Boolean value) {
            Json.put(json, "anthropic", value);
            return this;
        }

        /** Sets {@code anthropic}. Anthropic models */
        public Builder anthropic(boolean value) {
            Json.put(json, "anthropic", value);
            return this;
        }

        /** Sets {@code google}. Google models */
        public Builder google(Boolean value) {
            Json.put(json, "google", value);
            return this;
        }

        /** Sets {@code google}. Google models */
        public Builder google(boolean value) {
            Json.put(json, "google", value);
            return this;
        }

        /** Sets {@code openai}. OpenAI models */
        public Builder openai(Boolean value) {
            Json.put(json, "openai", value);
            return this;
        }

        /** Sets {@code openai}. OpenAI models */
        public Builder openai(boolean value) {
            Json.put(json, "openai", value);
            return this;
        }

        /** Sets {@code other}. Models from every other author */
        public Builder other(Boolean value) {
            Json.put(json, "other", value);
            return this;
        }

        /** Sets {@code other}. Models from every other author */
        public Builder other(boolean value) {
            Json.put(json, "other", value);
            return this;
        }

        /** Sets {@code xai}. SpaceXSI models (author `x-ai`) */
        public Builder xai(Boolean value) {
            Json.put(json, "xai", value);
            return this;
        }

        /** Sets {@code xai}. SpaceXSI models (author `x-ai`) */
        public Builder xai(boolean value) {
            Json.put(json, "xai", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public KeyDataPolicyZdrRequired build() {

            Json.require(json, "anthropic");

            Json.require(json, "google");

            Json.require(json, "openai");

            Json.require(json, "other");

            Json.require(json, "xai");

            return of(Json.copy(json));
        }
    }
}
