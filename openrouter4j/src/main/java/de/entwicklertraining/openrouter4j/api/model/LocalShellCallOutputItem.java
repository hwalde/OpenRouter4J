package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Output from a local shell command execution
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class LocalShellCallOutputItem extends JsonValue {

    private LocalShellCallOutputItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static LocalShellCallOutputItem of(Object raw) {
        return raw == null ? null : new LocalShellCallOutputItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "local_shell_call_output") && raw != null;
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
    public String output() {
        return get("output", Json::string);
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
            json.put("type", "local_shell_call_output");
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(String value) {
            Json.put(json, "output", value);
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

        public LocalShellCallOutputItem build() {

            Json.require(json, "id");

            Json.require(json, "output");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
