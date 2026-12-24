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
public final class DebugEventDebug extends JsonValue {

    private DebugEventDebug(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static DebugEventDebug of(Object raw) {
        return raw == null ? null : new DebugEventDebug(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code echo_upstream_body}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Object> echoUpstreamBody() {
        return getMap("echo_upstream_body", Json.map(Json::any));
    }

    /**
     *
     *
     * @return JSON field {@code timings}, {@code null} (a list or map: empty) when absent
     */
    public DebugEventDebugTimings timings() {
        return get("timings", DebugEventDebugTimings::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code echo_upstream_body}.  */
        public Builder echoUpstreamBody(Map<String, Object> value) {
            Json.put(json, "echo_upstream_body", value);
            return this;
        }

        /** Sets {@code echo_upstream_body}.  */
        public Builder echoUpstreamBody(org.json.JSONObject value) {
            Json.put(json, "echo_upstream_body", value);
            return this;
        }

        /** Adds one entry to {@code echo_upstream_body}.  */
        public Builder addEchoUpstreamBody(String key, Object value) {
            Json.entry(json, "echo_upstream_body", key, value);
            return this;
        }

        /** Sets {@code timings}.  */
        public Builder timings(DebugEventDebugTimings value) {
            Json.put(json, "timings", value);
            return this;
        }

        /** Sets {@code timings}.  */
        public Builder timings(UnaryOperator<DebugEventDebugTimings.Builder> spec) {
            Json.put(json, "timings", spec.apply(DebugEventDebugTimings.builder()).build());
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public DebugEventDebug build() {

            return of(Json.copy(json));
        }
    }
}
