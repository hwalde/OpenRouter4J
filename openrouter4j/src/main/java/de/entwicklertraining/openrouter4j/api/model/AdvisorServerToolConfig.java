package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Configuration for one openrouter:advisor server tool entry.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class AdvisorServerToolConfig extends JsonValue {

    private AdvisorServerToolConfig(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static AdvisorServerToolConfig of(Object raw) {
        return raw == null ? null : new AdvisorServerToolConfig(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return raw != null;
    }

    /**
     * When true, the full parent conversation is forwarded to the advisor so it sees the same context the executor does (and the tool-call `prompt`, if given, is appended as a final user turn). When false or omitted, the advisor receives only the `prompt` the executor passes in the tool call.
     *
     * @return JSON field {@code forward_transcript}, {@code null} (a list or map: empty) when absent
     */
    public Boolean forwardTranscript() {
        return get("forward_transcript", Json::bool);
    }

    /**
     * System instructions for the advisor sub-agent. When omitted, the advisor responds with no system prompt of its own.
     *
     * @return JSON field {@code instructions}, {@code null} (a list or map: empty) when absent
     */
    public String instructions() {
        return get("instructions", Json::string);
    }

    /**
     * Maximum number of output tokens (including reasoning) the advisor may produce. When omitted, the provider's default applies.
     *
     * @return JSON field {@code max_completion_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxCompletionTokens() {
        return get("max_completion_tokens", Json::integer);
    }

    /**
     * Slug of the advisor model to consult (any OpenRouter model). When omitted, the executor can choose it via the tool call's `model` argument; if neither is set, the model from the outer API request is used.
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * Optional name for this advisor. The model sees one tool per named advisor (and one default for an unnamed entry). Names must be unique across advisor entries. Letters, digits, spaces, underscores, and dashes; trimmed; 1–64 chars.
     *
     * @return JSON field {@code name}, {@code null} (a list or map: empty) when absent
     */
    public String name() {
        return get("name", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code reasoning}, {@code null} (a list or map: empty) when absent
     */
    public AdvisorReasoning reasoning() {
        return get("reasoning", AdvisorReasoning::of);
    }

    /**
     * When true, the advisor's advice streams incrementally as it is produced. In the Responses API this emits `response.output_text.delta` events targeting the advisor output item; the final `advice` field is still set on the completed item. Has no effect on the Chat Completions API (where the advice arrives only as the final tool result). When false or omitted, the advice arrives only as the final result.
     *
     * @return JSON field {@code stream}, {@code null} (a list or map: empty) when absent
     */
    public Boolean stream() {
        return get("stream", Json::bool);
    }

    /**
     * Sampling temperature forwarded to the advisor call. When omitted, the provider's default applies.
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

        /** Sets {@code forward_transcript}. When true, the full parent conversation is forwarded to the advisor so it sees the same context the executor does (and the tool-call `prompt`, if given, is appended as a final user turn). When false or omitted, the advisor receives only the `prompt` the executor passes in the tool call. */
        public Builder forwardTranscript(Boolean value) {
            Json.put(json, "forward_transcript", value);
            return this;
        }

        /** Sets {@code forward_transcript}. When true, the full parent conversation is forwarded to the advisor so it sees the same context the executor does (and the tool-call `prompt`, if given, is appended as a final user turn). When false or omitted, the advisor receives only the `prompt` the executor passes in the tool call. */
        public Builder forwardTranscript(boolean value) {
            Json.put(json, "forward_transcript", value);
            return this;
        }

        /** Sets {@code instructions}. System instructions for the advisor sub-agent. When omitted, the advisor responds with no system prompt of its own. */
        public Builder instructions(String value) {
            Json.put(json, "instructions", value);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Maximum number of output tokens (including reasoning) the advisor may produce. When omitted, the provider's default applies. */
        public Builder maxCompletionTokens(Long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sets {@code max_completion_tokens}. Maximum number of output tokens (including reasoning) the advisor may produce. When omitted, the provider's default applies. */
        public Builder maxCompletionTokens(long value) {
            Json.put(json, "max_completion_tokens", value);
            return this;
        }

        /** Sets {@code model}. Slug of the advisor model to consult (any OpenRouter model). When omitted, the executor can choose it via the tool call's `model` argument; if neither is set, the model from the outer API request is used. */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code name}. Optional name for this advisor. The model sees one tool per named advisor (and one default for an unnamed entry). Names must be unique across advisor entries. Letters, digits, spaces, underscores, and dashes; trimmed; 1–64 chars. */
        public Builder name(String value) {
            Json.put(json, "name", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(AdvisorReasoning value) {
            Json.put(json, "reasoning", value);
            return this;
        }

        /** Sets {@code reasoning}.  */
        public Builder reasoning(UnaryOperator<AdvisorReasoning.Builder> spec) {
            Json.put(json, "reasoning", spec.apply(AdvisorReasoning.builder()).build());
            return this;
        }

        /** Sets {@code stream}. When true, the advisor's advice streams incrementally as it is produced. In the Responses API this emits `response.output_text.delta` events targeting the advisor output item; the final `advice` field is still set on the completed item. Has no effect on the Chat Completions API (where the advice arrives only as the final tool result). When false or omitted, the advice arrives only as the final result. */
        public Builder stream(Boolean value) {
            Json.put(json, "stream", value);
            return this;
        }

        /** Sets {@code stream}. When true, the advisor's advice streams incrementally as it is produced. In the Responses API this emits `response.output_text.delta` events targeting the advisor output item; the final `advice` field is still set on the completed item. Has no effect on the Chat Completions API (where the advice arrives only as the final tool result). When false or omitted, the advice arrives only as the final result. */
        public Builder stream(boolean value) {
            Json.put(json, "stream", value);
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature forwarded to the advisor call. When omitted, the provider's default applies. */
        public Builder temperature(Double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature forwarded to the advisor call. When omitted, the provider's default applies. */
        public Builder temperature(double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public AdvisorServerToolConfig build() {

            return of(Json.copy(json));
        }
    }
}
