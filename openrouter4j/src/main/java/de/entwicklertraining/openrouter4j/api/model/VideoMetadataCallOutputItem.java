package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Your answer to a `video_metadata_call`, matched by `call_id`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VideoMetadataCallOutputItem extends JsonValue {

    private VideoMetadataCallOutputItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoMetadataCallOutputItem of(Object raw) {
        return raw == null ? null : new VideoMetadataCallOutputItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "execution", "client") && Json.is(raw, "type", "video_metadata_call_output") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code call_id}, {@code null} (a list or map: empty) when absent
     */
    public String callId() {
        return get("call_id", Json::string);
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
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code output}, {@code null} (a list or map: empty) when absent
     */
    public VideoMetadataCallOutputItemOutput output() {
        return get("output", VideoMetadataCallOutputItemOutput::of);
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
            json.put("type", "video_metadata_call_output");
        }

        /** Sets {@code call_id}.  */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code execution}. Where the video is read. Only `client` is supported: your app reads the frames and audio and returns them. */
        public Builder execution(String value) {
            Json.put(json, "execution", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code id}. */
        public Builder idNull() {
            json.put("id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(VideoMetadataCallOutputItemOutput value) {
            Json.put(json, "output", value);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(VideoMetadata value) {
            Json.put(json, "output", VideoMetadataCallOutputItemOutput.of(value));
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(String value) {
            Json.put(json, "output", VideoMetadataCallOutputItemOutput.of(value));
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

        public VideoMetadataCallOutputItem build() {

            Json.require(json, "call_id");

            Json.require(json, "execution");

            Json.require(json, "output");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
