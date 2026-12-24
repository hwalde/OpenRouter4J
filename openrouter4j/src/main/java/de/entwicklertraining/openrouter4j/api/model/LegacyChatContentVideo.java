package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Video input content part (legacy format - deprecated)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class LegacyChatContentVideo extends JsonValue {

    private LegacyChatContentVideo(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static LegacyChatContentVideo of(Object raw) {
        return raw == null ? null : new LegacyChatContentVideo(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "input_video") && raw != null;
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
     *
     *
     * @return JSON field {@code video_url}, {@code null} (a list or map: empty) when absent
     */
    public LegacyChatContentVideoInput videoUrl() {
        return get("video_url", LegacyChatContentVideoInput::of);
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

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code video_url}.  */
        public Builder videoUrl(LegacyChatContentVideoInput value) {
            Json.put(json, "video_url", value);
            return this;
        }

        /** Sets {@code video_url}.  */
        public Builder videoUrl(UnaryOperator<LegacyChatContentVideoInput.Builder> spec) {
            Json.put(json, "video_url", spec.apply(LegacyChatContentVideoInput.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public LegacyChatContentVideo build() {

            Json.require(json, "type");

            Json.require(json, "video_url");

            return of(Json.copy(json));
        }
    }
}
