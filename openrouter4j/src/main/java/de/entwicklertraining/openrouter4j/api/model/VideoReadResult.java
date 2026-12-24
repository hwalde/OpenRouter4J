package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Frames as PNG or JPEG data URLs in timestamp order, and audio as one WAV or M4A data URL.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VideoReadResult extends JsonValue {

    private VideoReadResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoReadResult of(Object raw) {
        return raw == null ? null : new VideoReadResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code audio}, {@code null} (a list or map: empty) when absent
     */
    public VideoReadResultAudio audio() {
        return get("audio", VideoReadResultAudio::of);
    }

    /**
     *
     *
     * @return JSON field {@code frames}, {@code null} (a list or map: empty) when absent
     */
    public List<VideoReadResultFramesItem> frames() {
        return getList("frames", Json.list(VideoReadResultFramesItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code prompt_cache_breakpoint}, {@code null} (a list or map: empty) when absent
     */
    public PromptCacheBreakpoint promptCacheBreakpoint() {
        return get("prompt_cache_breakpoint", PromptCacheBreakpoint::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code audio}.  */
        public Builder audio(VideoReadResultAudio value) {
            Json.put(json, "audio", value);
            return this;
        }

        /** Sets {@code audio}.  */
        public Builder audio(UnaryOperator<VideoReadResultAudio.Builder> spec) {
            Json.put(json, "audio", spec.apply(VideoReadResultAudio.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code audio}. */
        public Builder audioNull() {
            json.put("audio", JSONObject.NULL);
            return this;
        }

        /** Sets {@code frames}.  */
        public Builder frames(List<VideoReadResultFramesItem> value) {
            Json.put(json, "frames", value);
            return this;
        }

        /** Sets {@code frames}.  */
        public Builder frames(VideoReadResultFramesItem... values) {
            Json.put(json, "frames", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code frames}.  */
        public Builder addFrame(VideoReadResultFramesItem value) {
            Json.add(json, "frames", value);
            return this;
        }

        /** Adds one entry to {@code frames}.  */
        public Builder addFrame(UnaryOperator<VideoReadResultFramesItem.Builder> spec) {
            Json.add(json, "frames", spec.apply(VideoReadResultFramesItem.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code frames}. */
        public Builder framesNull() {
            json.put("frames", JSONObject.NULL);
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoReadResult build() {

            return of(Json.copy(json));
        }
    }
}
