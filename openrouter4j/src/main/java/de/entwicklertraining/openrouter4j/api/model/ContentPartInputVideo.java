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
public final class ContentPartInputVideo extends JsonValue {

    private ContentPartInputVideo(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContentPartInputVideo of(Object raw) {
        return raw == null ? null : new ContentPartInputVideo(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "input_video") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code input_video}, {@code null} (a list or map: empty) when absent
     */
    public MultimodalMedia inputVideo() {
        return get("input_video", MultimodalMedia::of);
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
            json.put("type", "input_video");
        }

        /** Sets {@code input_video}.  */
        public Builder inputVideo(MultimodalMedia value) {
            Json.put(json, "input_video", value);
            return this;
        }

        /** Sets {@code input_video}.  */
        public Builder inputVideo(UnaryOperator<MultimodalMedia.Builder> spec) {
            Json.put(json, "input_video", spec.apply(MultimodalMedia.builder()).build());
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

        public ContentPartInputVideo build() {

            Json.require(json, "input_video");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
