package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A local shell command execution call
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class LocalShellCallItem extends JsonValue {

    private LocalShellCallItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static LocalShellCallItem of(Object raw) {
        return raw == null ? null : new LocalShellCallItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "local_shell_call") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code action}, {@code null} (a list or map: empty) when absent
     */
    public LocalShellCallItemAction action() {
        return get("action", LocalShellCallItemAction::of);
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
            json.put("type", "local_shell_call");
        }

        /** Sets {@code action}.  */
        public Builder action(LocalShellCallItemAction value) {
            Json.put(json, "action", value);
            return this;
        }

        /** Sets {@code action}.  */
        public Builder action(UnaryOperator<LocalShellCallItemAction.Builder> spec) {
            Json.put(json, "action", spec.apply(LocalShellCallItemAction.builder()).build());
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

        public LocalShellCallItem build() {

            Json.require(json, "action");

            Json.require(json, "call_id");

            Json.require(json, "id");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
