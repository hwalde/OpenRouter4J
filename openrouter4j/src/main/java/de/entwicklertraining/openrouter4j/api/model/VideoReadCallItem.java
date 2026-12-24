package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A replayed request from the model for frames or audio. Send every field back unchanged, including `compression`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class VideoReadCallItem extends JsonValue {

    private VideoReadCallItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static VideoReadCallItem of(Object raw) {
        return raw == null ? null : new VideoReadCallItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "execution", "client") && Json.is(raw, "type", "video_read_call") && raw != null;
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
     *
     *
     * @return JSON field {@code compression}, {@code null} (a list or map: empty) when absent
     */
    public Double compression() {
        return get("compression", Json::number);
    }

    /**
     *
     *
     * @return JSON field {@code end_seconds}, {@code null} (a list or map: empty) when absent
     */
    public Double endSeconds() {
        return get("end_seconds", Json::number);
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
     * @return JSON field {@code frames}, {@code null} (a list or map: empty) when absent
     */
    public VideoReadFrames frames() {
        return get("frames", VideoReadFrames::of);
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
     * @return JSON field {@code modalities}, {@code null} (a list or map: empty) when absent
     */
    public List<String> modalities() {
        return getList("modalities", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code start_seconds}, {@code null} (a list or map: empty) when absent
     */
    public Double startSeconds() {
        return get("start_seconds", Json::number);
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
            json.put("type", "video_read_call");
        }

        /** Sets {@code call_id}.  */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code compression}.  */
        public Builder compression(Double value) {
            Json.put(json, "compression", value);
            return this;
        }

        /** Sets {@code compression}.  */
        public Builder compression(double value) {
            Json.put(json, "compression", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code compression}. */
        public Builder compressionNull() {
            json.put("compression", JSONObject.NULL);
            return this;
        }

        /** Sets {@code end_seconds}.  */
        public Builder endSeconds(Double value) {
            Json.put(json, "end_seconds", value);
            return this;
        }

        /** Sets {@code end_seconds}.  */
        public Builder endSeconds(double value) {
            Json.put(json, "end_seconds", value);
            return this;
        }

        /** Sets {@code execution}. Where the video is read. Only `client` is supported: your app reads the frames and audio and returns them. */
        public Builder execution(String value) {
            Json.put(json, "execution", value);
            return this;
        }

        /** Sets {@code frames}.  */
        public Builder frames(VideoReadFrames value) {
            Json.put(json, "frames", value);
            return this;
        }

        /** Sets {@code frames}.  */
        public Builder frames(UnaryOperator<VideoReadFrames.Builder> spec) {
            Json.put(json, "frames", spec.apply(VideoReadFrames.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code frames}. */
        public Builder framesNull() {
            json.put("frames", JSONObject.NULL);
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

        /** Sets {@code modalities}.  */
        public Builder modalities(List<String> value) {
            Json.put(json, "modalities", value);
            return this;
        }

        /** Sets {@code modalities}.  */
        public Builder modalities(String... values) {
            Json.put(json, "modalities", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code modalities}.  */
        public Builder addModality(String value) {
            Json.add(json, "modalities", value);
            return this;
        }

        /** Sets {@code start_seconds}.  */
        public Builder startSeconds(Double value) {
            Json.put(json, "start_seconds", value);
            return this;
        }

        /** Sets {@code start_seconds}.  */
        public Builder startSeconds(double value) {
            Json.put(json, "start_seconds", value);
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

        /** Sets {@code video_id}. Your own identifier for the video. It is never resolved by OpenRouter or OpenAI. */
        public Builder videoId(String value) {
            Json.put(json, "video_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code video_id}. */
        public Builder videoIdNull() {
            json.put("video_id", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public VideoReadCallItem build() {

            Json.require(json, "call_id");

            Json.require(json, "end_seconds");

            Json.require(json, "execution");

            Json.require(json, "modalities");

            Json.require(json, "start_seconds");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
