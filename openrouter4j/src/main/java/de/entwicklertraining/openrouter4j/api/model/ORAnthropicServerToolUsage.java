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
public final class ORAnthropicServerToolUsage extends JsonValue {

    private ORAnthropicServerToolUsage(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static ORAnthropicServerToolUsage of(Object raw) {
        return raw == null ? null : new ORAnthropicServerToolUsage(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "web_fetch_requests") && Json.has(raw, "web_search_requests") && raw != null;
    }

    /**
     *
     *
     * @return JSON field {@code tool_calls_executed}, {@code null} (a list or map: empty) when absent
     */
    public Long toolCallsExecuted() {
        return get("tool_calls_executed", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code tool_calls_requested}, {@code null} (a list or map: empty) when absent
     */
    public Long toolCallsRequested() {
        return get("tool_calls_requested", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code web_fetch_requests}, {@code null} (a list or map: empty) when absent
     */
    public Long webFetchRequests() {
        return get("web_fetch_requests", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code web_search_requests}, {@code null} (a list or map: empty) when absent
     */
    public Long webSearchRequests() {
        return get("web_search_requests", Json::integer);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code tool_calls_executed}.  */
        public Builder toolCallsExecuted(Long value) {
            Json.put(json, "tool_calls_executed", value);
            return this;
        }

        /** Sets {@code tool_calls_executed}.  */
        public Builder toolCallsExecuted(long value) {
            Json.put(json, "tool_calls_executed", value);
            return this;
        }

        /** Sets {@code tool_calls_requested}.  */
        public Builder toolCallsRequested(Long value) {
            Json.put(json, "tool_calls_requested", value);
            return this;
        }

        /** Sets {@code tool_calls_requested}.  */
        public Builder toolCallsRequested(long value) {
            Json.put(json, "tool_calls_requested", value);
            return this;
        }

        /** Sets {@code web_fetch_requests}.  */
        public Builder webFetchRequests(Long value) {
            Json.put(json, "web_fetch_requests", value);
            return this;
        }

        /** Sets {@code web_fetch_requests}.  */
        public Builder webFetchRequests(long value) {
            Json.put(json, "web_fetch_requests", value);
            return this;
        }

        /** Sets {@code web_search_requests}.  */
        public Builder webSearchRequests(Long value) {
            Json.put(json, "web_search_requests", value);
            return this;
        }

        /** Sets {@code web_search_requests}.  */
        public Builder webSearchRequests(long value) {
            Json.put(json, "web_search_requests", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public ORAnthropicServerToolUsage build() {

            Json.require(json, "web_fetch_requests");

            Json.require(json, "web_search_requests");

            return of(Json.copy(json));
        }
    }
}
