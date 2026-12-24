package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A native `shell_call` output item matching OpenAI's Responses API shape. Emitted for the sandbox-backed `shell` tool.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputShellCallItem extends JsonValue {

    private OutputShellCallItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputShellCallItem of(Object raw) {
        return raw == null ? null : new OutputShellCallItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "shell_call") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code action}, {@code null} (a list or map: empty) when absent
     */
    public OutputShellCallItemAction action() {
        return get("action", OutputShellCallItemAction::of);
    }

    /**
     * The raw tool-call arguments string as emitted by the model. Echo back unchanged when replaying history; used verbatim to preserve provider prompt-cache prefixes.
     *
     * @return JSON field {@code arguments}, {@code null} (a list or map: empty) when absent
     */
    public String arguments() {
        return get("arguments", Json::string);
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
            json.put("type", "shell_call");
        }

        /** Sets {@code action}.  */
        public Builder action(OutputShellCallItemAction value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sets {@code action}.  */
        public Builder action(UnaryOperator<OutputShellCallItemAction.Builder> spec) {
            Json.put(json, "action", spec.apply(OutputShellCallItemAction.builder()).build());
            return this;
        }

        /** Sets {@code arguments}. The raw tool-call arguments string as emitted by the model. Echo back unchanged when replaying history; used verbatim to preserve provider prompt-cache prefixes. */
        public Builder arguments(String value) {
            Json.put(json, "arguments", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code arguments}. */
        public Builder argumentsNull() {
            json.put("arguments", JSONObject.NULL);
            return this;
        }

        /** Sets {@code call_id}.  */
        public Builder callId(String value) {
            Json.put(json, "call_id", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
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

        public OutputShellCallItem build() {

            Json.require(json, "call_id");

            Json.require(json, "id");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
