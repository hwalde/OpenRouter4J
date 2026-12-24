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
public final class AnthropicBashCodeExecutionResult extends JsonValue {

    private AnthropicBashCodeExecutionResult(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AnthropicBashCodeExecutionResult of(Object raw) {
        return raw == null ? null : new AnthropicBashCodeExecutionResult(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "bash_code_execution_result") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code content}, {@code null} (a list or map: empty) when absent
     */
    public List<AnthropicBashCodeExecutionOutput> content() {
        return getList("content", Json.list(AnthropicBashCodeExecutionOutput::of));
    }

    /**
     *
     *
     * @return JSON field {@code return_code}, {@code null} (a list or map: empty) when absent
     */
    public Long returnCode() {
        return get("return_code", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code stderr}, {@code null} (a list or map: empty) when absent
     */
    public String stderr() {
        return get("stderr", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code stdout}, {@code null} (a list or map: empty) when absent
     */
    public String stdout() {
        return get("stdout", Json::string);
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
            json.put("type", "bash_code_execution_result");
        }

        /** Sets {@code content}.  */
        public Builder content(List<AnthropicBashCodeExecutionOutput> value) {
            Json.put(json, "content", value);
            return this;
        }

        /** Sets {@code content}.  */
        public Builder content(AnthropicBashCodeExecutionOutput... values) {
            Json.put(json, "content", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(AnthropicBashCodeExecutionOutput value) {
            Json.add(json, "content", value);
            return this;
        }

        /** Adds one entry to {@code content}.  */
        public Builder addContent(UnaryOperator<AnthropicBashCodeExecutionOutput.Builder> spec) {
            Json.add(json, "content", spec.apply(AnthropicBashCodeExecutionOutput.builder()).build());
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

        /** Sets {@code stdout}.  */
        public Builder stdout(String value) {
            Json.put(json, "stdout", value);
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

        public AnthropicBashCodeExecutionResult build() {

            Json.require(json, "content");

            Json.require(json, "return_code");

            Json.require(json, "stderr");

            Json.require(json, "stdout");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
