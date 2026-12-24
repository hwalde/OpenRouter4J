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
public final class AnthropicEncryptedCodeExecutionResult extends JsonValue {

    private AnthropicEncryptedCodeExecutionResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicEncryptedCodeExecutionResult of(Object raw) {
        return raw == null ? null : new AnthropicEncryptedCodeExecutionResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "encrypted_code_execution_result") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, or {@code null} when absent
     */
    public List<AnthropicCodeExecutionOutput> content() {
        return get("content", Json.list(AnthropicCodeExecutionOutput::of));
    }

    /**
     *
     *
     * @return JSON field {@code encrypted_stdout}, or {@code null} when absent
     */
    public String encryptedStdout() {
        return get("encrypted_stdout", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code return_code}, or {@code null} when absent
     */
    public Long returnCode() {
        return get("return_code", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code stderr}, or {@code null} when absent
     */
    public String stderr() {
        return get("stderr", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code type}, or {@code null} when absent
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
            json.put("type", "encrypted_code_execution_result");
        }

        /** Sets {@code content}.  */
        public Builder content(List<AnthropicCodeExecutionOutput> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicCodeExecutionOutput... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code encrypted_stdout}.  */
        public Builder encryptedStdout(String value) {
            Json.put(json, "encrypted_stdout", value);
            return this;
        }

        /** Sets {@code return_code}.  */
        public Builder returnCode(Long value) {
            Json.put(json, "return_code", value);
            return this;
        }

        /** Sets {@code return_code}.  */
        public Builder returnCode(long value) {
            Json.put(json, "return_code", value);
            return this;
        }

        /** Sets {@code stderr}.  */
        public Builder stderr(String value) {
            Json.put(json, "stderr", value);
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

        public AnthropicEncryptedCodeExecutionResult build() {

            Json.require(json, "content");

            Json.require(json, "encrypted_stdout");

            Json.require(json, "return_code");

            Json.require(json, "stderr");

            Json.require(json, "type");

            return of(json);
        }
    }
}
