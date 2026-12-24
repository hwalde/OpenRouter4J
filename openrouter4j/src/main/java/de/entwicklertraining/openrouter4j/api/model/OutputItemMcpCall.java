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
public final class OutputItemMcpCall extends JsonValue {

    private OutputItemMcpCall(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static OutputItemMcpCall of(Object raw) {
        return raw == null ? null : new OutputItemMcpCall(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "mcp_call") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code approval_request_id}, {@code null} (a list or map: empty) when absent
     */
    public String approvalRequestId() {
        return get("approval_request_id", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code arguments}, {@code null} (a list or map: empty) when absent
     */
    public String arguments() {
        return get("arguments", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public OutputItemMcpCallError error() {
        return get("error", OutputItemMcpCallError::of);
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
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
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
     * @return JSON field {@code server_label}, {@code null} (a list or map: empty) when absent
     */
    public String serverLabel() {
        return get("server_label", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return get("status", Json::string);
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
            json.put("type", "mcp_call");
        }

        /** Sets {@code approval_request_id}.  */
        public Builder approvalRequestId(String value) {
            Json.put(json, "approval_request_id", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code approval_request_id}. */
        public Builder approvalRequestIdNull() {
            json.put("approval_request_id", JSONObject.NULL);
            return this;
        }

        /** Sets {@code arguments}.  */
        public Builder arguments(String value) {
            Json.put(json, "arguments", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(OutputItemMcpCallError value) {
            Json.put(json, "error", value);
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(String value) {
            Json.put(json, "error", OutputItemMcpCallError.of(value));
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(OutputItemMcpCallErrorMcpProtocolError value) {
            Json.put(json, "error", OutputItemMcpCallError.of(value));
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(OutputItemMcpCallErrorMcpToolExecutionError value) {
            Json.put(json, "error", OutputItemMcpCallError.of(value));
            return this;
        }

        /** Sets {@code error}.  */
        public Builder error(OutputItemMcpCallErrorHttpError value) {
            Json.put(json, "error", OutputItemMcpCallError.of(value));
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code error}. */
        public Builder errorNull() {
            json.put("error", JSONObject.NULL);
            return this;
        }

        /** Sets {@code id}.  */
        public Builder id(String value) {
            Json.put(json, "id", value);
            return this;
        }

        /** Sets {@code name}.  */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code output}.  */
        public Builder output(String value) {
            Json.put(json, "output", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code output}. */
        public Builder outputNull() {
            json.put("output", JSONObject.NULL);
            return this;
        }

        /** Sets {@code server_label}.  */
        public Builder serverLabel(String value) {
            Json.put(json, "server_label", value);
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

        public OutputItemMcpCall build() {

            Json.require(json, "arguments");

            Json.require(json, "id");

            Json.require(json, "name");

            Json.require(json, "server_label");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
