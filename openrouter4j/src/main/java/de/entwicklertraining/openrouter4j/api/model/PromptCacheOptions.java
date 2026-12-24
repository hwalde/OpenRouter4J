package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Request-level prompt-cache controls. `mode` defaults to "implicit", where OpenAI places an automatic breakpoint in addition to blocks marked with `prompt_cache_breakpoint`. `mode: "explicit"` disables OpenAI-managed breakpoints so only marked blocks are cached. `ttl` sets the minimum cache lifetime for every breakpoint the request writes, in either mode: "30m" (default) or "12h" (billed at the higher 12h cache-write rate). Only supported by OpenAI GPT-5.6 and newer.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PromptCacheOptions extends JsonValue {

    private PromptCacheOptions(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PromptCacheOptions of(Object raw) {
        return raw == null ? null : new PromptCacheOptions(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code mode}, {@code null} (a list or map: empty) when absent
     */
    public String mode() {
        return get("mode", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code ttl}, {@code null} (a list or map: empty) when absent
     */
    public String ttl() {
        return get("ttl", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code mode}.  */
        public Builder mode(String value) {
            Json.put(json, "mode", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code mode}. */
        public Builder modeNull() {
            json.put("mode", JSONObject.NULL);
            return this;
        }

        /** Sets {@code ttl}.  */
        public Builder ttl(String value) {
            Json.put(json, "ttl", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code ttl}. */
        public Builder ttlNull() {
            json.put("ttl", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public PromptCacheOptions build() {

            return of(Json.copy(json));
        }
    }
}
