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
public final class ContainerFile extends JsonValue {

    private ContainerFile(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ContainerFile of(Object raw) {
        return raw == null ? null : new ContainerFile(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "object", "container.file") && Json.is(raw, "source", "assistant") && raw != null;
    }

    /**
     * File size in bytes.
     *
     * @return JSON field {@code bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long bytes() {
        return get("bytes", Json::integer);
    }

    /**
     * The container the file belongs to — echoes the `container_id` path parameter (OpenAI field name).
     *
     * @return JSON field {@code container_id}, {@code null} (a list or map: empty) when absent
     */
    public String containerId() {
        return get("container_id", Json::string);
    }

    /**
     * Unix timestamp (seconds) when the file was last synced.
     *
     * @return JSON field {@code created_at}, {@code null} (a list or map: empty) when absent
     */
    public Long createdAt() {
        return get("created_at", Json::integer);
    }

    /**
     * Container file id: `cfile_` + base64url of the file path.
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code object}, {@code null} (a list or map: empty) when absent
     */
    public String object() {
        return get("object", Json::string);
    }

    /**
     * Container-relative file path.
     *
     * @return JSON field {@code path}, {@code null} (a list or map: empty) when absent
     */
    public String path() {
        return get("path", Json::string);
    }

    /**
     * Container files are always produced by the assistant sandbox.
     *
     * @return JSON field {@code source}, {@code null} (a list or map: empty) when absent
     */
    public String source() {
        return get("source", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("object", "container.file");
            json.put("source", "assistant");
        }

        /** Sets {@code bytes}. File size in bytes. */
        public Builder bytes(Long value) {
            Json.put(json, "bytes", value);
            return this;
        }

        /** Sets {@code bytes}. File size in bytes. */
        public Builder bytes(long value) {
            Json.put(json, "bytes", value);
            return this;
        }

        /** Sets {@code container_id}. The container the file belongs to — echoes the `container_id` path parameter (OpenAI field name). */
        public Builder containerId(String value) {
            Json.put(json, "container_id", value);
            return this;
        }

        /** Sets {@code created_at}. Unix timestamp (seconds) when the file was last synced. */
        public Builder createdAt(Long value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code created_at}. Unix timestamp (seconds) when the file was last synced. */
        public Builder createdAt(long value) {
            Json.put(json, "created_at", value);
            return this;
        }

        /** Sets {@code id}. Container file id: `cfile_` + base64url of the file path. */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code object}.  */
        public Builder object(String value) {
            Json.put(json, "object", value);
            return this;
        }

        /** Sets {@code path}. Container-relative file path. */
        public Builder path(String value) {
            Json.put(json, "path", value);
            return this;
        }

        /** Sets {@code source}. Container files are always produced by the assistant sandbox. */
        public Builder source(String value) {
            Json.put(json, "source", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ContainerFile build() {

            Json.require(json, "bytes");

            Json.require(json, "container_id");

            Json.require(json, "created_at");

            Json.require(json, "id");

            Json.require(json, "object");

            Json.require(json, "path");

            Json.require(json, "source");

            return of(Json.copy(json));
        }
    }
}
