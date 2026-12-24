package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An openrouter:bash server tool output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputBashServerToolItem extends JsonValue {

    private OutputBashServerToolItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputBashServerToolItem of(Object raw) {
        return raw == null ? null : new OutputBashServerToolItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:bash") && raw != null;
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
     *
     *
     * @return JSON field {@code command}, {@code null} (a list or map: empty) when absent
     */
    public String command() {
        return get("command", Json::string);
    }

    /**
     * The canonical container id the command ran under — the `{container_id}` for the Container Files API, reusable as a `container_reference` in later requests. Present on every sandbox-executed call, even when no files changed.
     *
     * @return JSON field {@code container_id}, {@code null} (a list or map: empty) when absent
     */
    public String containerId() {
        return get("container_id", Json::string);
    }

    /**
     * The error message when the sandbox call failed before producing a result (for example, the per-user container limit was reached). Set together with `status: 'failed'`; absent on a successful call. A non-zero `exitCode` is a command failure, not a tool failure.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code exitCode}, {@code null} (a list or map: empty) when absent
     */
    public Long exitCode() {
        return get("exitCode", Json::integer);
    }

    /**
     * Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API.
     *
     * @return JSON field {@code files}, {@code null} (a list or map: empty) when absent
     */
    public List<OutputBashServerToolItemFilesItem> files() {
        return getList("files", Json.list(OutputBashServerToolItemFilesItem::of));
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
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public FailableToolCallStatus status() {
        return get("status", FailableToolCallStatus::of);
    }

    /**
     *
     *
     * @return JSON field {@code stderr}, {@code null} (a list or map: empty) when absent
     */
    public String stderr() {
        return get("stderr", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code stdout}, {@code null} (a list or map: empty) when absent
     */
    public String stdout() {
        return get("stdout", Json::string);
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
            json.put("type", "openrouter:bash");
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

        /** Sets {@code command}.  */
        public Builder command(String value) {
            Json.put(json, "command", value);
            return this;
        }

        /** Sets {@code container_id}. The canonical container id the command ran under — the `{container_id}` for the Container Files API, reusable as a `container_reference` in later requests. Present on every sandbox-executed call, even when no files changed. */
        public Builder containerId(String value) {
            Json.put(json, "container_id", value);
            return this;
        }

        /** Sets {@code error}. The error message when the sandbox call failed before producing a result (for example, the per-user container limit was reached). Set together with `status: 'failed'`; absent on a successful call. A non-zero `exitCode` is a command failure, not a tool failure. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code exitCode}.  */
        public Builder exitCode(Long value) {
            Json.put(json, "exitCode", value);
            return this;
        }

        /** Sets {@code exitCode}.  */
        public Builder exitCode(long value) {
            Json.put(json, "exitCode", value);
            return this;
        }

        /** Sets {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder files(List<OutputBashServerToolItemFilesItem> value) {
            Json.put(json, "files", value);
            return this;
        }

        /** Sets {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder files(OutputBashServerToolItemFilesItem... values) {
            Json.put(json, "files", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder addFile(OutputBashServerToolItemFilesItem value) {
            Json.add(json, "files", value);
            return this;
        }

        /** Adds one entry to {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder addFile(UnaryOperator<OutputBashServerToolItemFilesItem.Builder> spec) {
            Json.add(json, "files", spec.apply(OutputBashServerToolItemFilesItem.builder()).build());
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(FailableToolCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", FailableToolCallStatus.of(value));
            return this;
        }

        /** Sets {@code stderr}.  */
        public Builder stderr(String value) {
            Json.put(json, "stderr", value);
            return this;
        }

        /** Sets {@code stdout}.  */
        public Builder stdout(String value) {
            Json.put(json, "stdout", value);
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

        public OutputBashServerToolItem build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
