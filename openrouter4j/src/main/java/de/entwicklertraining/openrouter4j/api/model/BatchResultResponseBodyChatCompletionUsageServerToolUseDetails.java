package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Usage for server-side tool execution (e.g., web search)
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BatchResultResponseBodyChatCompletionUsageServerToolUseDetails extends JsonValue {

    private BatchResultResponseBodyChatCompletionUsageServerToolUseDetails(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static BatchResultResponseBodyChatCompletionUsageServerToolUseDetails of(Object raw) {
        return raw == null ? null : new BatchResultResponseBodyChatCompletionUsageServerToolUseDetails(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * Number of OpenRouter server tool calls that executed and produced a result.
     *
     * @return JSON field {@code tool_calls_executed}, {@code null} (a list or map: empty) when absent
     */
    public Long toolCallsExecuted() {
        return get("tool_calls_executed", Json::integer);
    }

    /**
     * Total number of OpenRouter server-orchestrated tool calls the model requested, across all tool types. Provider-native tools (e.g. native web search) are not counted here.
     *
     * @return JSON field {@code tool_calls_requested}, {@code null} (a list or map: empty) when absent
     */
    public Long toolCallsRequested() {
        return get("tool_calls_requested", Json::integer);
    }

    /**
     * Number of web fetches the provider ran with its native web fetch tool. Absent when no provider-native fetch count was reported; a fetch OpenRouter ran is counted in tool_calls_executed.
     *
     * @return JSON field {@code web_fetch_requests}, {@code null} (a list or map: empty) when absent
     */
    public Long webFetchRequests() {
        return get("web_fetch_requests", Json::integer);
    }

    /**
     * Number of billed web searches run by server-side tools. A server-orchestrated search call that did not run (for example, refused by max_uses or the key spend limit) or that failed is not counted, so this can be lower than tool_calls_requested. For server-orchestrated tool calls a web search is also counted in tool_calls_requested; provider-native web search may report web_search_requests only. Do not sum the two.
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

        /** Sets {@code tool_calls_executed}. Number of OpenRouter server tool calls that executed and produced a result. */
        public Builder toolCallsExecuted(Long value) {
            Json.put(json, "tool_calls_executed", value);
            return this;
        }

        /** Sets {@code tool_calls_executed}. Number of OpenRouter server tool calls that executed and produced a result. */
        public Builder toolCallsExecuted(long value) {
            Json.put(json, "tool_calls_executed", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code tool_calls_executed}. */
        public Builder toolCallsExecutedNull() {
            json.put("tool_calls_executed", JSONObject.NULL);
            return this;
        }

        /** Sets {@code tool_calls_requested}. Total number of OpenRouter server-orchestrated tool calls the model requested, across all tool types. Provider-native tools (e.g. native web search) are not counted here. */
        public Builder toolCallsRequested(Long value) {
            Json.put(json, "tool_calls_requested", value);
            return this;
        }

        /** Sets {@code tool_calls_requested}. Total number of OpenRouter server-orchestrated tool calls the model requested, across all tool types. Provider-native tools (e.g. native web search) are not counted here. */
        public Builder toolCallsRequested(long value) {
            Json.put(json, "tool_calls_requested", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code tool_calls_requested}. */
        public Builder toolCallsRequestedNull() {
            json.put("tool_calls_requested", JSONObject.NULL);
            return this;
        }

        /** Sets {@code web_fetch_requests}. Number of web fetches the provider ran with its native web fetch tool. Absent when no provider-native fetch count was reported; a fetch OpenRouter ran is counted in tool_calls_executed. */
        public Builder webFetchRequests(Long value) {
            Json.put(json, "web_fetch_requests", value);
            return this;
        }

        /** Sets {@code web_fetch_requests}. Number of web fetches the provider ran with its native web fetch tool. Absent when no provider-native fetch count was reported; a fetch OpenRouter ran is counted in tool_calls_executed. */
        public Builder webFetchRequests(long value) {
            Json.put(json, "web_fetch_requests", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code web_fetch_requests}. */
        public Builder webFetchRequestsNull() {
            json.put("web_fetch_requests", JSONObject.NULL);
            return this;
        }

        /** Sets {@code web_search_requests}. Number of billed web searches run by server-side tools. A server-orchestrated search call that did not run (for example, refused by max_uses or the key spend limit) or that failed is not counted, so this can be lower than tool_calls_requested. For server-orchestrated tool calls a web search is also counted in tool_calls_requested; provider-native web search may report web_search_requests only. Do not sum the two. */
        public Builder webSearchRequests(Long value) {
            Json.put(json, "web_search_requests", value);
            return this;
        }

        /** Sets {@code web_search_requests}. Number of billed web searches run by server-side tools. A server-orchestrated search call that did not run (for example, refused by max_uses or the key spend limit) or that failed is not counted, so this can be lower than tool_calls_requested. For server-orchestrated tool calls a web search is also counted in tool_calls_requested; provider-native web search may report web_search_requests only. Do not sum the two. */
        public Builder webSearchRequests(long value) {
            Json.put(json, "web_search_requests", value);
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code web_search_requests}. */
        public Builder webSearchRequestsNull() {
            json.put("web_search_requests", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public BatchResultResponseBodyChatCompletionUsageServerToolUseDetails build() {

            return of(Json.copy(json));
        }
    }
}
