package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * OpenRouter built-in server tool: delegates self-contained tasks to a smaller, cheaper, faster worker model (any OpenRouter model) mid-generation and returns its outcome. The worker may run as a sub-agent with its own tools.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class SubagentServerToolOpenRouter extends JsonValue {

    private SubagentServerToolOpenRouter(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static SubagentServerToolOpenRouter of(Object raw) {
        return raw == null ? null : new SubagentServerToolOpenRouter(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.is(raw, "type", "openrouter:subagent") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code parameters}, {@code null} (a list or map: empty) when absent
     */
    public SubagentServerToolConfig parameters() {
        return get("parameters", SubagentServerToolConfig::of);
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
            json.put("type", "openrouter:subagent");
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(SubagentServerToolConfig value) {
            Json.put(json, "parameters", value);
            return this;
        }

        /** Sets {@code parameters}.  */
        public Builder parameters(UnaryOperator<SubagentServerToolConfig.Builder> spec) {
            Json.put(json, "parameters", spec.apply(SubagentServerToolConfig.builder()).build());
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

        public SubagentServerToolOpenRouter build() {

            Json.require(json, "type");

            return of(Json.copy(json));
        }
    }
}
