package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * User response to an MCP tool approval request
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class McpApprovalResponseItem extends JsonValue {

    private McpApprovalResponseItem(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static McpApprovalResponseItem of(Object raw) {
        return raw == null ? null : new McpApprovalResponseItem(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "mcp_approval_response") && raw != null;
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
     * @return JSON field {@code approve}, {@code null} (a list or map: empty) when absent
     */
    public Boolean approve() {
        return get("approve", Json::bool);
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
     * @return JSON field {@code reason}, {@code null} (a list or map: empty) when absent
     */
    public String reason() {
        return get("reason", Json::string);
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
            json.put("type", "mcp_approval_response");
        }

        /** Sets {@code approval_request_id}.  */
        public Builder approvalRequestId(String value) {
            Json.put(json, "approval_request_id", value);
            return this;
        }

        /** Sets {@code approve}.  */
        public Builder approve(Boolean value) {
            Json.put(json, "approve", value);
            return this;
        }

        /** Sets {@code approve}.  */
        public Builder approve(boolean value) {
            Json.put(json, "approve", value);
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

        /** Sets {@code reason}.  */
        public Builder reason(String value) {
            Json.put(json, "reason", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reason}. */
        public Builder reasonNull() {
            json.put("reason", JSONObject.NULL);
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

        public McpApprovalResponseItem build() {

            Json.require(json, "approval_request_id");

            Json.require(json, "approve");

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
