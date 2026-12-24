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
public final class OutputShellCallItemAction extends JsonValue {

    private OutputShellCallItemAction(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputShellCallItemAction of(Object raw) {
        return raw == null ? null : new OutputShellCallItemAction(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "commands") && Json.has(raw, "max_output_length") && Json.has(raw, "timeout_ms") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code commands}, {@code null} (a list or map: empty) when absent
     */
    public List<String> commands() {
        return getList("commands", Json.list(Json::string));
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
     * @return JSON field {@code timeout_ms}, {@code null} (a list or map: empty) when absent
     */
    public Long timeoutMs() {
        return get("timeout_ms", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code commands}.  */
        public Builder commands(List<String> value) {
            Json.put(json, "commands", value);
            return this;
        }

        /** Sets {@code commands}.  */
        public Builder commands(String... values) {
            Json.put(json, "commands", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code commands}.  */
        public Builder addCommand(String value) {
            Json.add(json, "commands", value);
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public OutputShellCallItemAction build() {

            Json.require(json, "commands");

            Json.require(json, "max_output_length");

            Json.require(json, "timeout_ms");

            return of(Json.copy(json));
        }
    }
}
