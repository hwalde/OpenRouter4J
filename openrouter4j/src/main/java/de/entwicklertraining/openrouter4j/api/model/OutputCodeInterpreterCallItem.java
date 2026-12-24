package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * A code interpreter execution call with outputs
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class OutputCodeInterpreterCallItem extends JsonValue {

    private OutputCodeInterpreterCallItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputCodeInterpreterCallItem of(Object raw) {
        return raw == null ? null : new OutputCodeInterpreterCallItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "code_interpreter_call") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code code}, or {@code null} when absent
     */
    public String code() {
        return get("code", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code container_id}, or {@code null} when absent
     */
    public String containerId() {
        return get("container_id", Json::string);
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
     * @return JSON field {@code outputs}, or {@code null} when absent
     */
    public List<OutputItemCodeInterpreterCallOutputsItem> outputs() {
        return get("outputs", Json.list(OutputItemCodeInterpreterCallOutputsItem::of));
    }

    /**
     *
     *
     * @return JSON field {@code status}, or {@code null} when absent
     */
    public String status() {
        return get("status", Json::string);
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
            json.put("type", "code_interpreter_call");
        }

        /** Sets {@code code}.  */
        public Builder code(String value) {
            Json.put(json, "code", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code code}. */
        public Builder codeNull() {
            json.put("code", JSONObject.NULL);
            return this;
        }

        /** Sets {@code container_id}.  */
        public Builder containerId(String value) {
            Json.put(json, "container_id", value);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code outputs}.  */
        public Builder outputs(List<OutputItemCodeInterpreterCallOutputsItem> value) {
            Json.put(json, "outputs", value);
            return this;
        }

        /** Sets {@code outputs}.  */
        public Builder outputs(OutputItemCodeInterpreterCallOutputsItem... values) {
            Json.put(json, "outputs", java.util.Arrays.asList(values));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code outputs}. */
        public Builder outputsNull() {
            json.put("outputs", JSONObject.NULL);
            return this;
        }

        /** Sets {@code status}.  */
        public Builder status(String value) {
            Json.put(json, "status", value);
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

        public OutputCodeInterpreterCallItem build() {

            Json.require(json, "id");

            Json.require(json, "status");

            Json.require(json, "type");

            return of(json);
        }
    }
}
