package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Published lane configuration, included only when include_run_config=true. Only the agent turn count, reasoning effort, and temperature are exposed; other harness settings are intentionally not part of the public contract.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UnifiedBenchmarksSearchRunConfig extends JsonValue {

    private UnifiedBenchmarksSearchRunConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static UnifiedBenchmarksSearchRunConfig of(Object raw) {
        return raw == null ? null : new UnifiedBenchmarksSearchRunConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "max_agent_turns") && Json.has(raw, "reasoning_effort") && Json.has(raw, "temperature") && raw != null;
    }

    /**
     * Agent-turn count for the published lane, or null for plugin lanes.
     *
     * @return JSON field {@code max_agent_turns}, {@code null} (a list or map: empty) when absent
     */
    public Long maxAgentTurns() {
        return get("max_agent_turns", Json::integer);
    }

    /**
     * Reasoning effort configured for the published lane, or null when omitted.
     *
     * @return JSON field {@code reasoning_effort}, {@code null} (a list or map: empty) when absent
     */
    public String reasoningEffort() {
        return get("reasoning_effort", Json::string);
    }

    /**
     * Sampling temperature configured for the published lane, or null when omitted.
     *
     * @return JSON field {@code temperature}, {@code null} (a list or map: empty) when absent
     */
    public Double temperature() {
        return get("temperature", Json::number);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code max_agent_turns}. Agent-turn count for the published lane, or null for plugin lanes. */
        public Builder maxAgentTurns(Long value) {
            Json.put(json, "max_agent_turns", value);
            return this;
        }

        /** Sets {@code max_agent_turns}. Agent-turn count for the published lane, or null for plugin lanes. */
        public Builder maxAgentTurns(long value) {
            Json.put(json, "max_agent_turns", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code max_agent_turns}. */
        public Builder maxAgentTurnsNull() {
            json.put("max_agent_turns", JSONObject.NULL);
            return this;
        }

        /** Sets {@code reasoning_effort}. Reasoning effort configured for the published lane, or null when omitted. */
        public Builder reasoningEffort(String value) {
            Json.put(json, "reasoning_effort", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code reasoning_effort}. */
        public Builder reasoningEffortNull() {
            json.put("reasoning_effort", JSONObject.NULL);
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature configured for the published lane, or null when omitted. */
        public Builder temperature(Double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature configured for the published lane, or null when omitted. */
        public Builder temperature(double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code temperature}. */
        public Builder temperatureNull() {
            json.put("temperature", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public UnifiedBenchmarksSearchRunConfig build() {

            Json.require(json, "max_agent_turns");

            Json.require(json, "reasoning_effort");

            Json.require(json, "temperature");

            return of(Json.copy(json));
        }
    }
}
