package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Marks an explicit prompt-cache boundary on this content block (OpenAI-style). Everything through the block carrying this marker is part of the candidate cached prefix. Supported natively by OpenAI GPT-5.6 and newer; on providers that use Anthropic-style `cache_control`, OpenRouter converts the marker to that format automatically. `ttl` ("30m" or "12h") overrides the request-level `prompt_cache_options.ttl` for this boundary; 12h writes bill at the higher cache-write rate.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PromptCacheBreakpoint extends JsonValue {

    private PromptCacheBreakpoint(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PromptCacheBreakpoint of(Object raw) {
        return raw == null ? null : new PromptCacheBreakpoint(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "mode", "explicit") && raw != null;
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
            json.put("mode", "explicit");
        }

        /** Sets {@code mode}.  */
        public Builder mode(String value) {
            Json.put(json, "mode", value);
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

        public PromptCacheBreakpoint build() {

            Json.require(json, "mode");

            return of(Json.copy(json));
        }
    }
}
