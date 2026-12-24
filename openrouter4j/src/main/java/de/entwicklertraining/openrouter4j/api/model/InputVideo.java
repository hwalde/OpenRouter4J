package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Video input content item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class InputVideo extends JsonValue {

    private InputVideo(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputVideo of(Object raw) {
        return raw == null ? null : new InputVideo(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "input_video") && raw != null;
    }

    /**
     * Offset where the clip ends, as seconds with an `s` suffix. Applied by providers that support video clipping (currently Google Gemini).
     *
     * @return JSON field {@code end_offset}, {@code null} (a list or map: empty) when absent
     */
    public String endOffset() {
        return get("end_offset", Json::string);
    }

    /**
     * Frames sampled per second, above 0 and at most 24. Applied by providers that support frame-rate control (currently Google Gemini).
     *
     * @return JSON field {@code fps}, {@code null} (a list or map: empty) when absent
     */
    public Double fps() {
        return get("fps", Json::number);
    }

    /**
     * Video processing mode. `agentic` enables agentic video processing and `static` forces fixed-rate frame sampling on providers that support it (currently Google Gemini).
     *
     * @return JSON field {@code processing}, {@code null} (a list or map: empty) when absent
     */
    public String processing() {
        return get("processing", Json::string);
    }

    /**
     * Offset where the clip starts, as seconds with an `s` suffix. Applied by providers that support video clipping (currently Google Gemini).
     *
     * @return JSON field {@code start_offset}, {@code null} (a list or map: empty) when absent
     */
    public String startOffset() {
        return get("start_offset", Json::string);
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
     * A base64 data URL or remote URL that resolves to a video file
     *
     * @return JSON field {@code video_url}, {@code null} (a list or map: empty) when absent
     */
    public String videoUrl() {
        return get("video_url", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "input_video");
        }

        /** Sets {@code end_offset}. Offset where the clip ends, as seconds with an `s` suffix. Applied by providers that support video clipping (currently Google Gemini). */
        public Builder endOffset(String value) {
            Json.put(json, "end_offset", value);
            return this;
        }

        /** Sets {@code fps}. Frames sampled per second, above 0 and at most 24. Applied by providers that support frame-rate control (currently Google Gemini). */
        public Builder fps(Double value) {
            Json.put(json, "fps", value);
            return this;
        }

        /** Sets {@code fps}. Frames sampled per second, above 0 and at most 24. Applied by providers that support frame-rate control (currently Google Gemini). */
        public Builder fps(double value) {
            Json.put(json, "fps", value);
            return this;
        }

        /** Sets {@code processing}. Video processing mode. `agentic` enables agentic video processing and `static` forces fixed-rate frame sampling on providers that support it (currently Google Gemini). */
        public Builder processing(String value) {
            Json.put(json, "processing", value);
            return this;
        }

        /** Sets {@code start_offset}. Offset where the clip starts, as seconds with an `s` suffix. Applied by providers that support video clipping (currently Google Gemini). */
        public Builder startOffset(String value) {
            Json.put(json, "start_offset", value);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code video_url}. A base64 data URL or remote URL that resolves to a video file */
        public Builder videoUrl(String value) {
            Json.put(json, "video_url", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public InputVideo build() {

            Json.require(json, "type");

            Json.require(json, "video_url");

            return of(Json.copy(json));
        }
    }
}
