package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * The request's `prompt_cache_options` when it set `mode: "explicit"`. Null when the request omitted `prompt_cache_options` or used implicit mode.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PromptCacheOptionsEcho extends JsonValue {

    private PromptCacheOptionsEcho(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static PromptCacheOptionsEcho of(Object raw) {
        return raw == null ? null : new PromptCacheOptionsEcho(Json.wire(raw));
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

        public PromptCacheOptionsEcho build() {

            Json.require(json, "mode");

            return of(Json.copy(json));
        }
    }
}
