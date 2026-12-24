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
public final class ChatContentFileFile extends JsonValue {

    private ChatContentFileFile(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatContentFileFile of(Object raw) {
        return raw == null ? null : new ChatContentFileFile(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * File content as base64 data URL or URL
     *
     * @return JSON field {@code file_data}, {@code null} (a list or map: empty) when absent
     */
    public String fileData() {
        return get("file_data", Json::string);
    }

    /**
     * File ID for previously uploaded files
     *
     * @return JSON field {@code file_id}, {@code null} (a list or map: empty) when absent
     */
    public String fileId() {
        return get("file_id", Json::string);
    }

    /**
     * Original filename
     *
     * @return JSON field {@code filename}, {@code null} (a list or map: empty) when absent
     */
    public String filename() {
        return get("filename", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code file_data}. File content as base64 data URL or URL */
        public Builder fileData(String value) {
            Json.put(json, "file_data", value);
            return this;
        }

        /** Sets {@code file_id}. File ID for previously uploaded files */
        public Builder fileId(String value) {
            Json.put(json, "file_id", value);
            return this;
        }

        /** Sets {@code filename}. Original filename */
        public Builder filename(String value) {
            Json.put(json, "filename", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatContentFileFile build() {

            return of(Json.copy(json));
        }
    }
}
