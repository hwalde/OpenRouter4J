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
public final class LocalShellCallItemAction extends JsonValue {

    private LocalShellCallItemAction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static LocalShellCallItemAction of(Object raw) {
        return raw == null ? null : new LocalShellCallItemAction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "exec") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code command}, {@code null} (a list or map: empty) when absent
     */
    public List<String> command() {
        return getList("command", Json.list(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code env}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, String> env() {
        return getMap("env", Json.map(Json::string));
    }

    /**
     *
     *
     * @return JSON field {@code timeout_ms}, {@code null} (a list or map: empty) when absent
     */
    public Long timeoutMs() {
        return get("timeout_ms", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code type}, {@code null} (a list or map: empty) when absent
     */
    public String type() {
        return get("type", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code user}, {@code null} (a list or map: empty) when absent
     */
    public String user() {
        return get("user", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code working_directory}, {@code null} (a list or map: empty) when absent
     */
    public String workingDirectory() {
        return get("working_directory", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
            json.put("type", "exec");
        }

        /** Sets {@code command}.  */
        public Builder command(List<String> value) {
            Json.put(json, "command", value);
            return this;
        }

        /** Sets {@code command}.  */
        public Builder command(String... values) {
            Json.put(json, "command", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code command}.  */
        public Builder addCommand(String value) {
            Json.add(json, "command", value);
            return this;
        }

        /** Sets {@code env}.  */
        public Builder env(Map<String, String> value) {
            Json.put(json, "env", value);
            return this;
        }

        /** Adds one entry to {@code env}.  */
        public Builder addEnv(String key, String value) {
            Json.entry(json, "env", key, value);
            return this;
        }

        /** Sets {@code timeout_ms}.  */
        public Builder timeoutMs(Long value) {
            Json.put(json, "timeout_ms", value);
            return this;
        }

        /** Sets {@code timeout_ms}.  */
        public Builder timeoutMs(long value) {
            Json.put(json, "timeout_ms", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code timeout_ms}. */
        public Builder timeoutMsNull() {
            json.put("timeout_ms", JSONObject.NULL);
            return this;
        }

        /** Sets {@code type}.  */
        public Builder type(String value) {
            Json.put(json, "type", value);
            return this;
        }

        /** Sets {@code user}.  */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code user}. */
        public Builder userNull() {
            json.put("user", JSONObject.NULL);
            return this;
        }

        /** Sets {@code working_directory}.  */
        public Builder workingDirectory(String value) {
            Json.put(json, "working_directory", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code working_directory}. */
        public Builder workingDirectoryNull() {
            json.put("working_directory", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public LocalShellCallItemAction build() {

            Json.require(json, "command");

            Json.require(json, "env");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
