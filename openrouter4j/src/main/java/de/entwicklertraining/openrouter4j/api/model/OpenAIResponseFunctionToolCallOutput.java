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
public final class OpenAIResponseFunctionToolCallOutput extends JsonValue {

    private OpenAIResponseFunctionToolCallOutput(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OpenAIResponseFunctionToolCallOutput of(Object raw) {
        return raw == null ? null : new OpenAIResponseFunctionToolCallOutput(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "function_call_output") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code call_id}, or {@code null} when absent
     */
    public String callId() {
        return get("call_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code id}, or {@code null} when absent
     */
    public String id() {
        return get("id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code output}, or {@code null} when absent
     */
    public OpenAIResponseFunctionToolCallOutputOutput output() {
        return get("output", OpenAIResponseFunctionToolCallOutputOutput::of);
    }

    /**
     *
     *
     * @return JSON field {@code status}, or {@code null} when absent
     */
    public ToolCallStatus status() {
        return get("status", ToolCallStatus::of);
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
            json.put("type", "function_call_output");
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

        /** Sends an explicit JSON {@code null} for {@code id}. */
        public Builder idNull() {
            json.put("id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(OpenAIResponseFunctionToolCallOutputOutput value) {
            Json.put(json, "output", value);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(String value) {
            Json.put(json, "output", OpenAIResponseFunctionToolCallOutputOutput.of(value));
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(List<OpenAIResponseFunctionToolCallOutputOutputListItem> value) {
            Json.put(json, "output", OpenAIResponseFunctionToolCallOutputOutput.ofListOpenAIResponseFunctionToolCallOutputOutputListItem(value));
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(OpenAIResponseFunctionToolCallOutputOutputListItem... values) {
            Json.put(json, "output", OpenAIResponseFunctionToolCallOutputOutput.ofListOpenAIResponseFunctionToolCallOutputOutputListItem(java.util.Arrays.asList(values)));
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

        public OpenAIResponseFunctionToolCallOutput build() {

            Json.require(json, "call_id");

            Json.require(json, "output");

            Json.require(json, "type");

            return of(json);
        }
    }
}
