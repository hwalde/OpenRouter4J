package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Lets GPT-6.3 Astra ask your app for frames and audio from a video you reference with `input_video_reference`. Supply it once.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VideoReadTool extends JsonValue {

    private VideoReadTool(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoReadTool of(Object raw) {
        return raw == null ? null : new VideoReadTool(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "execution", "client") && Json.is(raw, "type", "video_read") && raw != null;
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
            json.put("execution", "client");
            json.put("type", "video_read");
        }

        /** Sets {@code execution}. Where the video is read. Only `client` is supported: your app reads the frames and audio and returns them. */
        public Builder execution(String value) {
            Json.put(json, "execution", value);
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

        public VideoReadTool build() {

            Json.require(json, "execution");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
