package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Your answer to a `video_read_call`, matched by `call_id`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VideoReadCallOutputItem extends JsonValue {

    private VideoReadCallOutputItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoReadCallOutputItem of(Object raw) {
        return raw == null ? null : new VideoReadCallOutputItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "execution", "client") && Json.is(raw, "status", "completed") && Json.is(raw, "type", "video_read_call_output") && raw != null;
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
    public VideoReadCallOutputItemOutput output() {
        return get("output", VideoReadCallOutputItemOutput::of);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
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
            json.put("status", "completed");
            json.put("type", "video_read_call_output");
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
        public Builder output(VideoReadCallOutputItemOutput value) {
            Json.put(json, "output", value);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(VideoReadResult value) {
            Json.put(json, "output", VideoReadCallOutputItemOutput.of(value));
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(String value) {
            Json.put(json, "output", VideoReadCallOutputItemOutput.of(value));
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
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

        public VideoReadCallOutputItem build() {

            Json.require(json, "call_id");

            Json.require(json, "execution");

            Json.require(json, "output");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
