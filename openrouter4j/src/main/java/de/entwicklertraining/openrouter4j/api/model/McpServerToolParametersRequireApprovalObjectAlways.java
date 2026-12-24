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
public final class McpServerToolParametersRequireApprovalObjectAlways extends JsonValue {

    private McpServerToolParametersRequireApprovalObjectAlways(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static McpServerToolParametersRequireApprovalObjectAlways of(Object raw) {
        return raw == null ? null : new McpServerToolParametersRequireApprovalObjectAlways(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code read_only}, {@code null} (a list or map: empty) when absent
     */
    public Boolean readOnly() {
        return get("read_only", Json::bool);
    }

    /**
     *
     *
     * @return JSON field {@code tool_names}, {@code null} (a list or map: empty) when absent
     */
    public List<String> toolNames() {
        return getList("tool_names", Json.list(Json::string));
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code read_only}.  */
        public Builder readOnly(Boolean value) {
            Json.put(json, "read_only", value);
            return this;
        }

        /** Sets {@code read_only}.  */
        public Builder readOnly(boolean value) {
            Json.put(json, "read_only", value);
            return this;
        }

        /** Sets {@code tool_names}.  */
        public Builder toolNames(List<String> value) {
            Json.put(json, "tool_names", value);
            return this;
        }

        /** Sets {@code tool_names}.  */
        public Builder toolNames(String... values) {
            Json.put(json, "tool_names", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code tool_names}.  */
        public Builder addToolName(String value) {
            Json.add(json, "tool_names", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public McpServerToolParametersRequireApprovalObjectAlways build() {

            return of(Json.copy(json));
        }
    }
}
