package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A video your app holds. The model reads it through `video_read` calls instead of receiving the file. Requires the `video_read` tool.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class InputVideoReference extends JsonValue {

    private InputVideoReference(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputVideoReference of(Object raw) {
        return raw == null ? null : new InputVideoReference(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "execution", "client") && Json.is(raw, "type", "input_video_reference") && raw != null;
    }

    /**
     * Where the video is read. Only `client` is supported: your app reads the frames and audio and returns them.
     *
     * @return JSON field {@code execution}, {@code null} (a list or map: empty) when absent
     */
    public String execution() {
        return get("execution", Json::string);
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
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     * Your own identifier for the video. It is never resolved by OpenRouter or OpenAI.
     *
     * @return JSON field {@code video_id}, {@code null} (a list or map: empty) when absent
     */
    public String videoId() {
        return get("video_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("execution", "client");
            json.put("type", "input_video_reference");
        }

        /** Sets {@code execution}. Where the video is read. Only `client` is supported: your app reads the frames and audio and returns them. */
        public Builder execution(String value) {
            Json.put(json, "execution", value);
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

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code video_id}. Your own identifier for the video. It is never resolved by OpenRouter or OpenAI. */
        public Builder videoId(String value) {
            Json.put(json, "video_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public InputVideoReference build() {

            Json.require(json, "execution");

            Json.require(json, "type");

            Json.require(json, "video_id");

            return of(Json.copy(json));
        }
    }
}
