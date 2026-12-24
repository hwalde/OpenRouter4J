package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Usage of the authorized workspace only; other workspaces are not disclosed. Uploads still in flight are not counted.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetFilesUsageResultWorkspace extends JsonValue {

    private GetFilesUsageResultWorkspace(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static GetFilesUsageResultWorkspace of(Object raw) {
        return raw == null ? null : new GetFilesUsageResultWorkspace(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "file_bytes") && Json.has(raw, "session_bytes") && Json.has(raw, "workspace_id") && raw != null;
    }

    /**
     * Bytes held by uploaded and generated files.
     *
     * @return JSON field {@code file_bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long fileBytes() {
        return get("file_bytes", Json::integer);
    }

    /**
     * Bytes held by sandbox session storage.
     *
     * @return JSON field {@code session_bytes}, {@code null} (a list or map: empty) when absent
     */
    public Long sessionBytes() {
        return get("session_bytes", Json::integer);
    }

    /**
     * Workspace the bytes belong to.
     *
     * @return JSON field {@code workspace_id}, {@code null} (a list or map: empty) when absent
     */
    public String workspaceId() {
        return get("workspace_id", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code file_bytes}. Bytes held by uploaded and generated files. */
        public Builder fileBytes(Long value) {
            Json.put(json, "file_bytes", value);
            return this;
        }

        /** Sets {@code file_bytes}. Bytes held by uploaded and generated files. */
        public Builder fileBytes(long value) {
            Json.put(json, "file_bytes", value);
            return this;
        }

        /** Sets {@code session_bytes}. Bytes held by sandbox session storage. */
        public Builder sessionBytes(Long value) {
            Json.put(json, "session_bytes", value);
            return this;
        }

        /** Sets {@code session_bytes}. Bytes held by sandbox session storage. */
        public Builder sessionBytes(long value) {
            Json.put(json, "session_bytes", value);
            return this;
        }

        /** Sets {@code workspace_id}. Workspace the bytes belong to. */
        public Builder workspaceId(String value) {
            Json.put(json, "workspace_id", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public GetFilesUsageResultWorkspace build() {

            Json.require(json, "file_bytes");

            Json.require(json, "session_bytes");

            Json.require(json, "workspace_id");

            return of(Json.copy(json));
        }
    }
}
