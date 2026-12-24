package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * File input content item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class InputFile extends JsonValue {

    private InputFile(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static InputFile of(Object raw) {
        return raw == null ? null : new InputFile(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "input_file") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code file_data}, {@code null} (a list or map: empty) when absent
     */
    public String fileData() {
        return get("file_data", Json::string);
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
     * @return JSON field {@code file_url}, {@code null} (a list or map: empty) when absent
     */
    public String fileUrl() {
        return get("file_url", Json::string);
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
            json.put("type", "input_file");
        }

        /** Sets {@code file_data}.  */
        public Builder fileData(String value) {
            Json.put(json, "file_data", value);
            return this;
        }

        /** Sets {@code file_id}.  */
        public Builder fileId(String value) {
            Json.put(json, "file_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code file_id}. */
        public Builder fileIdNull() {
            json.put("file_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code file_url}.  */
        public Builder fileUrl(String value) {
            Json.put(json, "file_url", value);
            return this;
        }

        /** Sets {@code filename}.  */
        public Builder filename(String value) {
            Json.put(json, "filename", value);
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

        public InputFile build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
