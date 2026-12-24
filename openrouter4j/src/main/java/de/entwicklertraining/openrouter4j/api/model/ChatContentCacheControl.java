package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Anthropic-style cache breakpoint for the content part. Interchangeable with the OpenAI-style `prompt_cache_breakpoint` marker: OpenRouter converts between the two based on the provider serving the request.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatContentCacheControl extends JsonValue {

    private ChatContentCacheControl(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatContentCacheControl of(Object raw) {
        return raw == null ? null : new ChatContentCacheControl(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "ephemeral") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code ttl}, {@code null} (a list or map: empty) when absent
     */
    public AnthropicCacheControlTtl ttl() {
        return get("ttl", AnthropicCacheControlTtl::of);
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
            json.put("type", "ephemeral");
        }

        /** Sets {@code ttl}.  */
        public Builder ttl(AnthropicCacheControlTtl value) {
            Json.put(json, "ttl", value);
            return this;
        }

        /** Sets {@code ttl}.  */
        public Builder ttl(String value) {
            Json.put(json, "ttl", AnthropicCacheControlTtl.of(value));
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

        public ChatContentCacheControl build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
