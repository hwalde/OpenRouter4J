package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A native `shell_call_output` item matching OpenAI's Responses API shape. Carries per-command stdout, stderr, and the exit/timeout outcome. A sandbox failure terminates the item as `incomplete` with `error` set.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputShellCallOutputItem extends JsonValue {

    private OutputShellCallOutputItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputShellCallOutputItem of(Object raw) {
        return raw == null ? null : new OutputShellCallOutputItem(Json.wire(raw));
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
     * The error message when the sandbox call failed before producing a result (for example, the per-user container limit was reached). Set together with `status: 'incomplete'` and an empty `output`; absent on a successful call.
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
    public List<OutputShellCallOutputItemFilesItem> files() {
        return getList("files", Json.list(OutputShellCallOutputItemFilesItem::of));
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
    public ShellCallStatus status() {
        return get("status", ShellCallStatus::of);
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

        /** Sets {@code error}. The error message when the sandbox call failed before producing a result (for example, the per-user container limit was reached). Set together with `status: 'incomplete'` and an empty `output`; absent on a successful call. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder files(List<OutputShellCallOutputItemFilesItem> value) {
            Json.put(json, "files", value);
            return this;
        }

        /** Sets {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder files(OutputShellCallOutputItemFilesItem... values) {
            Json.put(json, "files", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder addFile(OutputShellCallOutputItemFilesItem value) {
            Json.add(json, "files", value);
            return this;
        }

        /** Adds one entry to {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder addFile(UnaryOperator<OutputShellCallOutputItemFilesItem.Builder> spec) {
            Json.add(json, "files", spec.apply(OutputShellCallOutputItemFilesItem.builder()).build());
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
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
        public Builder status(ShellCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", ShellCallStatus.of(value));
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

        public OutputShellCallOutputItem build() {

            Json.require(json, "call_id");

            Json.require(json, "id");

            Json.require(json, "output");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
