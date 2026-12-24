package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An openrouter:files server tool output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputFilesServerToolItem extends JsonValue {

    private OutputFilesServerToolItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputFilesServerToolItem of(Object raw) {
        return raw == null ? null : new OutputFilesServerToolItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:files") && raw != null;
    }

    /**
     * The raw tool-call arguments string as emitted by the model.
     *
     * @return JSON field {@code arguments}, {@code null} (a list or map: empty) when absent
     */
    public String arguments() {
        return get("arguments", Json::string);
    }

    /**
     * The model-generated tool call id from the originating turn.
     *
     * @return JSON field {@code call_id}, {@code null} (a list or map: empty) when absent
     */
    public String callId() {
        return get("call_id", Json::string);
    }

    /**
     * Error message when the file operation failed.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     * The target file id supplied in the tool-call arguments.
     *
     * @return JSON field {@code file_id}, {@code null} (a list or map: empty) when absent
     */
    public String fileId() {
        return get("file_id", Json::string);
    }

    /**
     * The target filename supplied in the tool-call arguments.
     *
     * @return JSON field {@code filename}, {@code null} (a list or map: empty) when absent
     */
    public String filename() {
        return get("filename", Json::string);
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
     * The file operation performed (list, read, write, or edit).
     *
     * @return JSON field {@code operation}, {@code null} (a list or map: empty) when absent
     */
    public String operation() {
        return get("operation", Json::string);
    }

    /**
     * JSON-serialized result of the file operation.
     *
     * @return JSON field {@code result}, {@code null} (a list or map: empty) when absent
     */
    public String result() {
        return get("result", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public ToolCallStatus status() {
        return get("status", ToolCallStatus::of);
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
            json.put("type", "openrouter:files");
        }

        /** Sets {@code arguments}. The raw tool-call arguments string as emitted by the model. */
        public Builder arguments(String value) {
            Json.put(json, "arguments", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code arguments}. */
        public Builder argumentsNull() {
            json.put("arguments", JSONObject.NULL);
            return this;
        }

        /** Sets {@code call_id}. The model-generated tool call id from the originating turn. */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code call_id}. */
        public Builder callIdNull() {
            json.put("call_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code error}. Error message when the file operation failed. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code file_id}. The target file id supplied in the tool-call arguments. */
        public Builder fileId(String value) {
            Json.put(json, "file_id", value);
            return this;
        }

        /** Sets {@code filename}. The target filename supplied in the tool-call arguments. */
        public Builder filename(String value) {
            Json.put(json, "filename", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code operation}. The file operation performed (list, read, write, or edit). */
        public Builder operation(String value) {
            Json.put(json, "operation", value);
            return this;
        }

        /** Sets {@code result}. JSON-serialized result of the file operation. */
        public Builder result(String value) {
            Json.put(json, "result", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(ToolCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", ToolCallStatus.of(value));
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

        public OutputFilesServerToolItem build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
