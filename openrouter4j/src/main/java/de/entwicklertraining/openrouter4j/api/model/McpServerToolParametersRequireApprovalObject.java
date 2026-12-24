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
public final class McpServerToolParametersRequireApprovalObject extends JsonValue {

    private McpServerToolParametersRequireApprovalObject(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static McpServerToolParametersRequireApprovalObject of(Object raw) {
        return raw == null ? null : new McpServerToolParametersRequireApprovalObject(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code always}, {@code null} (a list or map: empty) when absent
     */
    public McpServerToolParametersRequireApprovalObjectAlways always() {
        return get("always", McpServerToolParametersRequireApprovalObjectAlways::of);
    }

    /**
     *
     *
     * @return JSON field {@code never}, {@code null} (a list or map: empty) when absent
     */
    public McpServerToolParametersRequireApprovalObjectNever never() {
        return get("never", McpServerToolParametersRequireApprovalObjectNever::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code always}.  */
        public Builder always(McpServerToolParametersRequireApprovalObjectAlways value) {
            Json.put(json, "always", value);
            return this;
        }

        /** Sets {@code always}.  */
        public Builder always(UnaryOperator<McpServerToolParametersRequireApprovalObjectAlways.Builder> spec) {
            Json.put(json, "always", spec.apply(McpServerToolParametersRequireApprovalObjectAlways.builder()).build());
            return this;
        }

        /** Sets {@code never}.  */
        public Builder never(McpServerToolParametersRequireApprovalObjectNever value) {
            Json.put(json, "never", value);
            return this;
        }

        /** Sets {@code never}.  */
        public Builder never(UnaryOperator<McpServerToolParametersRequireApprovalObjectNever.Builder> spec) {
            Json.put(json, "never", spec.apply(McpServerToolParametersRequireApprovalObjectNever.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public McpServerToolParametersRequireApprovalObject build() {

            return of(Json.copy(json));
        }
    }
}
