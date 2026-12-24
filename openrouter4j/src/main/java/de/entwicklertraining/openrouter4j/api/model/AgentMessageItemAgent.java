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
public final class AgentMessageItemAgent extends JsonValue {

    private AgentMessageItemAgent(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AgentMessageItemAgent of(Object raw) {
        return raw == null ? null : new AgentMessageItemAgent(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "agent_name") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code agent_name}, {@code null} (a list or map: empty) when absent
     */
    public String agentName() {
        return get("agent_name", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code agent_name}.  */
        public Builder agentName(String value) {
            Json.put(json, "agent_name", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AgentMessageItemAgent build() {

            Json.require(json, "agent_name");

            return of(Json.copy(json));
        }
    }
}
