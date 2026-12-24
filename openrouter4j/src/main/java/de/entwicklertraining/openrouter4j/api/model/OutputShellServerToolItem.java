package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * An openrouter:shell server tool output item
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputShellServerToolItem extends JsonValue {

    private OutputShellServerToolItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputShellServerToolItem of(Object raw) {
        return raw == null ? null : new OutputShellServerToolItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:shell") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code action}, {@code null} (a list or map: empty) when absent
     */
    public OutputShellServerToolItemAction action() {
        return get("action", OutputShellServerToolItemAction::of);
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
     * The canonical container id the command ran under — the `{container_id}` for the Container Files API, reusable as a `container_reference` in later requests. Present on every sandbox-executed call, even when no files changed.
     *
     * @return JSON field {@code container_id}, {@code null} (a list or map: empty) when absent
     */
    public String containerId() {
        return get("container_id", Json::string);
    }

    /**
     * The error message when the sandbox call failed before producing a result (for example, the per-user container limit was reached). Set together with `status: 'failed'`; absent on a successful call. `output` is omitted when `error` is set.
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
    public List<OutputShellServerToolItemFilesItem> files() {
        return getList("files", Json.list(OutputShellServerToolItemFilesItem::of));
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
    public FailableToolCallStatus status() {
        return get("status", FailableToolCallStatus::of);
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
            json.put("type", "openrouter:shell");
        }

        /** Sets {@code action}.  */
        public Builder action(OutputShellServerToolItemAction value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sets {@code action}.  */
        public Builder action(UnaryOperator<OutputShellServerToolItemAction.Builder> spec) {
            Json.put(json, "action", spec.apply(OutputShellServerToolItemAction.builder()).build());
            return this;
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

        /** Sets {@code container_id}. The canonical container id the command ran under — the `{container_id}` for the Container Files API, reusable as a `container_reference` in later requests. Present on every sandbox-executed call, even when no files changed. */
        public Builder containerId(String value) {
            Json.put(json, "container_id", value);
            return this;
        }

        /** Sets {@code error}. The error message when the sandbox call failed before producing a result (for example, the per-user container limit was reached). Set together with `status: 'failed'`; absent on a successful call. `output` is omitted when `error` is set. */
        public Builder error(String value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder files(List<OutputShellServerToolItemFilesItem> value) {
            Json.put(json, "files", value);
            return this;
        }

        /** Sets {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder files(OutputShellServerToolItemFilesItem... values) {
            Json.put(json, "files", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder addFile(OutputShellServerToolItemFilesItem value) {
            Json.add(json, "files", value);
            return this;
        }

        /** Adds one entry to {@code files}. Citations for the files the sandbox command created or modified, most-recently-touched first (at most 10). Retrieve them via the Container Files API. */
        public Builder addFile(UnaryOperator<OutputShellServerToolItemFilesItem.Builder> spec) {
            Json.add(json, "files", spec.apply(OutputShellServerToolItemFilesItem.builder()).build());
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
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
        public Builder status(FailableToolCallStatus value) {
            Json.put(json, "status", value);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", FailableToolCallStatus.of(value));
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

        public OutputShellServerToolItem build() {

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
