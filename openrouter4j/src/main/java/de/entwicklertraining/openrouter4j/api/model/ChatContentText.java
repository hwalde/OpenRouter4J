package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Text content part
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatContentText extends JsonValue {

    private ChatContentText(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatContentText of(Object raw) {
        return raw == null ? null : new ChatContentText(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "text") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code cache_control}, {@code null} (a list or map: empty) when absent
     */
    public ChatContentCacheControl cacheControl() {
        return get("cache_control", ChatContentCacheControl::of);
    }

    /**
     *
     *
     * @return JSON field {@code prompt_cache_breakpoint}, {@code null} (a list or map: empty) when absent
     */
    public PromptCacheBreakpoint promptCacheBreakpoint() {
        return get("prompt_cache_breakpoint", PromptCacheBreakpoint::of);
    }

    /**
     *
     *
     * @return JSON field {@code text}, {@code null} (a list or map: empty) when absent
     */
    public String text() {
        return get("text", Json::string);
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
            json.put("type", "text");
        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(ChatContentCacheControl value) {
            Json.put(json, "cache_control", value);
            return this;
        }

        /** Sets {@code cache_control}.  */
        public Builder cacheControl(UnaryOperator<ChatContentCacheControl.Builder> spec) {
            Json.put(json, "cache_control", spec.apply(ChatContentCacheControl.builder()).build());
            return this;
        }

        /** Sets {@code prompt_cache_breakpoint}.  */
        public Builder promptCacheBreakpoint(PromptCacheBreakpoint value) {
            Json.put(json, "prompt_cache_breakpoint", value);
            return this;
        }

        /** Sets {@code prompt_cache_breakpoint}.  */
        public Builder promptCacheBreakpoint(UnaryOperator<PromptCacheBreakpoint.Builder> spec) {
            Json.put(json, "prompt_cache_breakpoint", spec.apply(PromptCacheBreakpoint.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code prompt_cache_breakpoint}. */
        public Builder promptCacheBreakpointNull() {
            json.put("prompt_cache_breakpoint", JSONObject.NULL);
            return this;
        }

        /** Sets {@code text}.  */
        public Builder text(String value) {
            Json.put(json, "text", value);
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

        public ChatContentText build() {

            Json.require(json, "text");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
