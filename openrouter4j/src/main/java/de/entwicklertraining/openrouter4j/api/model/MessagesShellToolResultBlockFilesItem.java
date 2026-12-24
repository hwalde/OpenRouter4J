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
public final class MessagesShellToolResultBlockFilesItem extends JsonValue {

    private MessagesShellToolResultBlockFilesItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static MessagesShellToolResultBlockFilesItem of(Object raw) {
        return raw == null ? null : new MessagesShellToolResultBlockFilesItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "container_file_citation") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code container_id}, {@code null} (a list or map: empty) when absent
     */
    public String containerId() {
        return get("container_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code end_index}, {@code null} (a list or map: empty) when absent
     */
    public Long endIndex() {
        return get("end_index", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code file_id}, {@code null} (a list or map: empty) when absent
     */
    public String fileId() {
        return get("file_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code filename}, {@code null} (a list or map: empty) when absent
     */
    public String filename() {
        return get("filename", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code start_index}, {@code null} (a list or map: empty) when absent
     */
    public Long startIndex() {
        return get("start_index", Json::integer);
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
            json.put("type", "container_file_citation");
        }

        /** Sets {@code container_id}.  */
        public Builder containerId(String value) {
            Json.put(json, "container_id", value);
            return this;
        }

        /** Sets {@code end_index}.  */
        public Builder endIndex(Long value) {
            Json.put(json, "end_index", value);
            return this;
        }

        /** Sets {@code end_index}.  */
        public Builder endIndex(long value) {
            Json.put(json, "end_index", value);
            return this;
        }

        /** Sets {@code file_id}.  */
        public Builder fileId(String value) {
            Json.put(json, "file_id", value);
            return this;
        }

        /** Sets {@code filename}.  */
        public Builder filename(String value) {
            Json.put(json, "filename", value);
            return this;
        }

        /** Sets {@code start_index}.  */
        public Builder startIndex(Long value) {
            Json.put(json, "start_index", value);
            return this;
        }

        /** Sets {@code start_index}.  */
        public Builder startIndex(long value) {
            Json.put(json, "start_index", value);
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

        public MessagesShellToolResultBlockFilesItem build() {

            Json.require(json, "container_id");

            Json.require(json, "end_index");

            Json.require(json, "file_id");

            Json.require(json, "filename");

            Json.require(json, "start_index");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
