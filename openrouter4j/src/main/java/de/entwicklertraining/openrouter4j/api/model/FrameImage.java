package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 *
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class FrameImage extends JsonValue {

    private FrameImage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static FrameImage of(Object raw) {
        return raw == null ? null : new FrameImage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "image_url") && Json.is(raw, "frame_type", "first_frame", "last_frame") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code image_url}, {@code null} (a list or map: empty) when absent
     */
    public ContentPartImageImageUrl imageUrl() {
        return get("image_url", ContentPartImageImageUrl::of);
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
     * Whether this image represents the first or last frame of the video
     *
     * @return JSON field {@code frame_type}, {@code null} (a list or map: empty) when absent
     */
    public String frameType() {
        return get("frame_type", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "image_url");
        }

        /** Sets {@code image_url}.  */
        public Builder imageUrl(ContentPartImageImageUrl value) {
            Json.put(json, "image_url", value);
            return this;
        }

        /** Sets {@code image_url}.  */
        public Builder imageUrl(UnaryOperator<ContentPartImageImageUrl.Builder> spec) {
            Json.put(json, "image_url", spec.apply(ContentPartImageImageUrl.builder()).build());
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code frame_type}. Whether this image represents the first or last frame of the video */
        public Builder frameType(String value) {
            Json.put(json, "frame_type", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public FrameImage build() {

            Json.require(json, "image_url");

            Json.require(json, "type");

            Json.require(json, "frame_type");

            return of(Json.copy(json));
        }
    }
}
