package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Prompt-caching controls for an OpenAI-compatible private endpoint. Accepted fields default on after validation; explicit owner settings override the defaults.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PrivateEndpointPromptCaching extends JsonValue {

    private PrivateEndpointPromptCaching(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PrivateEndpointPromptCaching of(Object raw) {
        return raw == null ? null : new PrivateEndpointPromptCaching(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "cache_control") && Json.has(raw, "prompt_cache_key") && raw != null;
    }

    /**
     * Forward top-level, message, and tool cache_control markers. Defaults on after endpoint validation accepts these fields; otherwise off. Set false to opt out, or true to declare support explicitly.
     *
     * @return JSON field {@code cache_control}, {@code null} (a list or map: empty) when absent
     */
    public Boolean cacheControl() {
        return get("cache_control", Json::bool);
    }

    /**
     * Send an OpenRouter-derived, customer-isolated prompt_cache_key, not the caller-supplied key. Defaults on after endpoint validation accepts the field; otherwise off. Set false to opt out, or true to declare support explicitly. HIPAA and unknown workspace posture withhold OpenRouter caching directives and the derived key unless OpenRouter has allowed HIPAA prompt caching on the endpoint; this does not control upstream retention.
     *
     * @return JSON field {@code prompt_cache_key}, {@code null} (a list or map: empty) when absent
     */
    public Boolean promptCacheKey() {
        return get("prompt_cache_key", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code cache_control}. Forward top-level, message, and tool cache_control markers. Defaults on after endpoint validation accepts these fields; otherwise off. Set false to opt out, or true to declare support explicitly. */
        public Builder cacheControl(Boolean value) {
            Json.put(json, "cache_control", value);
            return this;
        }

        /** Sets {@code cache_control}. Forward top-level, message, and tool cache_control markers. Defaults on after endpoint validation accepts these fields; otherwise off. Set false to opt out, or true to declare support explicitly. */
        public Builder cacheControl(boolean value) {
            Json.put(json, "cache_control", value);
            return this;
        }

        /** Sets {@code prompt_cache_key}. Send an OpenRouter-derived, customer-isolated prompt_cache_key, not the caller-supplied key. Defaults on after endpoint validation accepts the field; otherwise off. Set false to opt out, or true to declare support explicitly. HIPAA and unknown workspace posture withhold OpenRouter caching directives and the derived key unless OpenRouter has allowed HIPAA prompt caching on the endpoint; this does not control upstream retention. */
        public Builder promptCacheKey(Boolean value) {
            Json.put(json, "prompt_cache_key", value);
            return this;
        }

        /** Sets {@code prompt_cache_key}. Send an OpenRouter-derived, customer-isolated prompt_cache_key, not the caller-supplied key. Defaults on after endpoint validation accepts the field; otherwise off. Set false to opt out, or true to declare support explicitly. HIPAA and unknown workspace posture withhold OpenRouter caching directives and the derived key unless OpenRouter has allowed HIPAA prompt caching on the endpoint; this does not control upstream retention. */
        public Builder promptCacheKey(boolean value) {
            Json.put(json, "prompt_cache_key", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PrivateEndpointPromptCaching build() {

            Json.require(json, "cache_control");

            Json.require(json, "prompt_cache_key");

            return of(Json.copy(json));
        }
    }
}
