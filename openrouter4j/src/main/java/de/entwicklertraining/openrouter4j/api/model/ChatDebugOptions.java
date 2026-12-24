package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Debug options for inspecting request transformations (streaming only)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ChatDebugOptions extends JsonValue {

    private ChatDebugOptions(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ChatDebugOptions of(Object raw) {
        return raw == null ? null : new ChatDebugOptions(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * If true, includes the transformed upstream request body in a debug chunk at the start of the stream. Only works with streaming mode.
     *
     * @return JSON field {@code echo_upstream_body}, {@code null} (a list or map: empty) when absent
     */
    public Boolean echoUpstreamBody() {
        return get("echo_upstream_body", Json::bool);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code echo_upstream_body}. If true, includes the transformed upstream request body in a debug chunk at the start of the stream. Only works with streaming mode. */
        public Builder echoUpstreamBody(Boolean value) {
            Json.put(json, "echo_upstream_body", value);
            return this;
        }

        /** Sets {@code echo_upstream_body}. If true, includes the transformed upstream request body in a debug chunk at the start of the stream. Only works with streaming mode. */
        public Builder echoUpstreamBody(boolean value) {
            Json.put(json, "echo_upstream_body", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ChatDebugOptions build() {

            return of(Json.copy(json));
        }
    }
}
