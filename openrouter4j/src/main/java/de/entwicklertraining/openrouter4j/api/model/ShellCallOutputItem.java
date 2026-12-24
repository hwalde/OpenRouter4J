package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Output from a shell command execution (newer variant)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ShellCallOutputItem extends JsonValue {

    private ShellCallOutputItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ShellCallOutputItem of(Object raw) {
        return raw == null ? null : new ShellCallOutputItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "shell_call_output") && raw != null;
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
     * The canonical container id the command ran under — the `{container_id}` for the Container Files API, reusable as a `container_reference` in later requests. Present on every sandbox-executed call, even when no files changed.
     *
     * @return JSON field {@code container_id}, {@code null} (a list or map: empty) when absent
     */
    public String containerId() {
        return get("container_id", Json::string);
    }

    /**
     * The error message when the sandbox call failed before producing a result, as echoed from a failed `shell_call_output` emission.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return get("error", Json::string);
    }

    /**
     * Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API.
     *
     * @return JSON field {@code files}, {@code null} (a list or map: empty) when absent
     */
    public List<ShellCallOutputItemFilesItem> files() {
        return getList("files", Json.list(ShellCallOutputItemFilesItem::of));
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
     * @return JSON field {@code max_output_length}, {@code null} (a list or map: empty) when absent
     */
    public Long maxOutputLength() {
        return get("max_output_length", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code output}, {@code null} (a list or map: empty) when absent
     */
    public List<ShellCallOutputContent> output() {
        return getList("output", Json.list(ShellCallOutputContent::of));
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
            json.put("type", "shell_call_output");
        }

        /** Sets {@code call_id}.  */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code container_id}. The canonical container id the command ran under — the `{container_id}` for the Container Files API, reusable as a `container_reference` in later requests. Present on every sandbox-executed call, even when no files changed. */
        public Builder containerId(String value) {
            Json.put(json, "container_id", value);
            return this;
        }

        /** Sets {@code error}. The error message when the sandbox call failed before producing a result, as echoed from a failed `shell_call_output` emission. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder files(List<ShellCallOutputItemFilesItem> value) {
            Json.put(json, "files", value);
            return this;
        }

        /** Sets {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder files(ShellCallOutputItemFilesItem... values) {
            Json.put(json, "files", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder addFile(ShellCallOutputItemFilesItem value) {
            Json.add(json, "files", value);
            return this;
        }

        /** Adds one entry to {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder addFile(UnaryOperator<ShellCallOutputItemFilesItem.Builder> spec) {
            Json.add(json, "files", spec.apply(ShellCallOutputItemFilesItem.builder()).build());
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

        /** Sets {@code max_output_length}.  */
        public Builder maxOutputLength(Long value) {
            Json.put(json, "max_output_length", value);
            return this;
        }

        /** Sets {@code max_output_length}.  */
        public Builder maxOutputLength(long value) {
            Json.put(json, "max_output_length", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_output_length}. */
        public Builder maxOutputLengthNull() {
            json.put("max_output_length", JSONObject.NULL);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(List<ShellCallOutputContent> value) {
            Json.put(json, "output", value);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(ShellCallOutputContent... values) {
            Json.put(json, "output", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(ShellCallOutputContent value) {
            Json.add(json, "output", value);
            return this;
        }

        /** Adds one entry to {@code output}.  */
        public Builder addOutput(UnaryOperator<ShellCallOutputContent.Builder> spec) {
            Json.add(json, "output", spec.apply(ShellCallOutputContent.builder()).build());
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

        /** Sends an explicit JSON {@code null} for {@code status}. */
        public Builder statusNull() {
            json.put("status", JSONObject.NULL);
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

        public ShellCallOutputItem build() {

            Json.require(json, "call_id");

            Json.require(json, "output");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
