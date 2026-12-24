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
public final class AnthropicBashCodeExecutionOutput extends JsonValue {

    private AnthropicBashCodeExecutionOutput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicBashCodeExecutionOutput of(Object raw) {
        return raw == null ? null : new AnthropicBashCodeExecutionOutput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "bash_code_execution_output") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code file_id}, {@code null} (a list or map: empty) when absent
     */
    public String fileId() {
        return get("file_id", Json::string);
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
            json.put("type", "bash_code_execution_output");
        }

        /** Sets {@code file_id}.  */
        public Builder fileId(String value) {
            Json.put(json, "file_id", value);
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

        public AnthropicBashCodeExecutionOutput build() {

            Json.require(json, "file_id");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
