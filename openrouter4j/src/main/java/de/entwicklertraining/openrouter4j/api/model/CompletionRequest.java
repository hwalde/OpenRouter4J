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
public final class CompletionRequest extends JsonValue {

    private CompletionRequest(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CompletionRequest of(Object raw) {
        return raw == null ? null : new CompletionRequest(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "prompt") && raw != null;
    }

    /**
     * Model slug. Its endpoints list in the model catalog shows whether it offers /api/v1/completions.
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * The text to continue.
     *
     * @return JSON field {@code prompt}, {@code null} (a list or map: empty) when absent
     */
    public String prompt() {
        return get("prompt", Json::string);
    }

    /**
     * Fallback models, tried in order.
     *
     * @return JSON field {@code models}, {@code null} (a list or map: empty) when absent
     */
    public List<String> models() {
        return getList("models", Json.list(Json::string));
    }

    /**
     * Upper limit of generated tokens.
     *
     * @return JSON field {@code max_tokens}, {@code null} (a list or map: empty) when absent
     */
    public Long maxTokens() {
        return get("max_tokens", Json::integer);
    }

    /**
     * Sampling temperature (0-2)
     *
     * @return JSON field {@code temperature}, {@code null} (a list or map: empty) when absent
     */
    public Double temperature() {
        return get("temperature", Json::number);
    }

    /**
     * Nucleus sampling parameter (0-1)
     *
     * @return JSON field {@code top_p}, {@code null} (a list or map: empty) when absent
     */
    public Double topP() {
        return get("top_p", Json::number);
    }

    /**
     * Limits the model to choose from the top K most likely tokens at each step. A value of 1 means the model will always pick the most likely next token. Not all providers support this parameter.
     *
     * @return JSON field {@code top_k}, {@code null} (a list or map: empty) when absent
     */
    public Long topK() {
        return get("top_k", Json::integer);
    }

    /**
     * Minimum probability threshold relative to the most likely token. Tokens with probability below min_p * (probability of top token) are filtered out. Not all providers support this parameter.
     *
     * @return JSON field {@code min_p}, {@code null} (a list or map: empty) when absent
     */
    public Double minP() {
        return get("min_p", Json::number);
    }

    /**
     * Consider only tokens with "sufficiently high" probabilities based on the probability of the most likely token. Not all providers support this parameter.
     *
     * @return JSON field {@code top_a}, {@code null} (a list or map: empty) when absent
     */
    public Double topA() {
        return get("top_a", Json::number);
    }

    /**
     * Frequency penalty (-2.0 to 2.0)
     *
     * @return JSON field {@code frequency_penalty}, {@code null} (a list or map: empty) when absent
     */
    public Double frequencyPenalty() {
        return get("frequency_penalty", Json::number);
    }

    /**
     * Presence penalty (-2.0 to 2.0)
     *
     * @return JSON field {@code presence_penalty}, {@code null} (a list or map: empty) when absent
     */
    public Double presencePenalty() {
        return get("presence_penalty", Json::number);
    }

    /**
     * Penalizes tokens based on how much they have already appeared in the text. A value of 1.0 means no penalty. Values above 1.0 penalize repeated tokens more strongly. Not all providers support this parameter.
     *
     * @return JSON field {@code repetition_penalty}, {@code null} (a list or map: empty) when absent
     */
    public Double repetitionPenalty() {
        return get("repetition_penalty", Json::number);
    }

    /**
     * Random seed for deterministic outputs
     *
     * @return JSON field {@code seed}, {@code null} (a list or map: empty) when absent
     */
    public Long seed() {
        return get("seed", Json::integer);
    }

    /**
     * Stop sequences.
     *
     * @return JSON field {@code stop}, {@code null} (a list or map: empty) when absent
     */
    public List<String> stop() {
        return getList("stop", Json.list(Json::string));
    }

    /**
     * Token logit bias adjustments.
     *
     * @return JSON field {@code logit_bias}, {@code null} (a list or map: empty) when absent
     */
    public Map<String, Double> logitBias() {
        return getMap("logit_bias", Json.map(Json::number));
    }

    /**
     * Identifier of your end user.
     *
     * @return JSON field {@code user}, {@code null} (a list or map: empty) when absent
     */
    public String user() {
        return get("user", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public ProviderPreferences provider() {
        return get("provider", ProviderPreferences::of);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
        }

        /** Sets {@code model}. Model slug. Its endpoints list in the model catalog shows whether it offers /api/v1/completions. */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code prompt}. The text to continue. */
        public Builder prompt(String value) {
            Json.put(json, "prompt", value);
            return this;
        }

        /** Sets {@code models}. Fallback models, tried in order. */
        public Builder models(List<String> value) {
            Json.put(json, "models", value);
            return this;
        }

        /** Sets {@code models}. Fallback models, tried in order. */
        public Builder models(String... values) {
            Json.put(json, "models", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code models}. Fallback models, tried in order. */
        public Builder addModel(String value) {
            Json.add(json, "models", value);
            return this;
        }

        /** Sets {@code max_tokens}. Upper limit of generated tokens. */
        public Builder maxTokens(Long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sets {@code max_tokens}. Upper limit of generated tokens. */
        public Builder maxTokens(long value) {
            Json.put(json, "max_tokens", value);
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature (0-2) */
        public Builder temperature(Double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code temperature}. Sampling temperature (0-2) */
        public Builder temperature(double value) {
            Json.put(json, "temperature", value);
            return this;
        }

        /** Sets {@code top_p}. Nucleus sampling parameter (0-1) */
        public Builder topP(Double value) {
            Json.put(json, "top_p", value);
            return this;
        }

        /** Sets {@code top_p}. Nucleus sampling parameter (0-1) */
        public Builder topP(double value) {
            Json.put(json, "top_p", value);
            return this;
        }

        /** Sets {@code top_k}. Limits the model to choose from the top K most likely tokens at each step. A value of 1 means the model will always pick the most likely next token. Not all providers support this parameter. */
        public Builder topK(Long value) {
            Json.put(json, "top_k", value);
            return this;
        }

        /** Sets {@code top_k}. Limits the model to choose from the top K most likely tokens at each step. A value of 1 means the model will always pick the most likely next token. Not all providers support this parameter. */
        public Builder topK(long value) {
            Json.put(json, "top_k", value);
            return this;
        }

        /** Sets {@code min_p}. Minimum probability threshold relative to the most likely token. Tokens with probability below min_p * (probability of top token) are filtered out. Not all providers support this parameter. */
        public Builder minP(Double value) {
            Json.put(json, "min_p", value);
            return this;
        }

        /** Sets {@code min_p}. Minimum probability threshold relative to the most likely token. Tokens with probability below min_p * (probability of top token) are filtered out. Not all providers support this parameter. */
        public Builder minP(double value) {
            Json.put(json, "min_p", value);
            return this;
        }

        /** Sets {@code top_a}. Consider only tokens with "sufficiently high" probabilities based on the probability of the most likely token. Not all providers support this parameter. */
        public Builder topA(Double value) {
            Json.put(json, "top_a", value);
            return this;
        }

        /** Sets {@code top_a}. Consider only tokens with "sufficiently high" probabilities based on the probability of the most likely token. Not all providers support this parameter. */
        public Builder topA(double value) {
            Json.put(json, "top_a", value);
            return this;
        }

        /** Sets {@code frequency_penalty}. Frequency penalty (-2.0 to 2.0) */
        public Builder frequencyPenalty(Double value) {
            Json.put(json, "frequency_penalty", value);
            return this;
        }

        /** Sets {@code frequency_penalty}. Frequency penalty (-2.0 to 2.0) */
        public Builder frequencyPenalty(double value) {
            Json.put(json, "frequency_penalty", value);
            return this;
        }

        /** Sets {@code presence_penalty}. Presence penalty (-2.0 to 2.0) */
        public Builder presencePenalty(Double value) {
            Json.put(json, "presence_penalty", value);
            return this;
        }

        /** Sets {@code presence_penalty}. Presence penalty (-2.0 to 2.0) */
        public Builder presencePenalty(double value) {
            Json.put(json, "presence_penalty", value);
            return this;
        }

        /** Sets {@code repetition_penalty}. Penalizes tokens based on how much they have already appeared in the text. A value of 1.0 means no penalty. Values above 1.0 penalize repeated tokens more strongly. Not all providers support this parameter. */
        public Builder repetitionPenalty(Double value) {
            Json.put(json, "repetition_penalty", value);
            return this;
        }

        /** Sets {@code repetition_penalty}. Penalizes tokens based on how much they have already appeared in the text. A value of 1.0 means no penalty. Values above 1.0 penalize repeated tokens more strongly. Not all providers support this parameter. */
        public Builder repetitionPenalty(double value) {
            Json.put(json, "repetition_penalty", value);
            return this;
        }

        /** Sets {@code seed}. Random seed for deterministic outputs */
        public Builder seed(Long value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code seed}. Random seed for deterministic outputs */
        public Builder seed(long value) {
            Json.put(json, "seed", value);
            return this;
        }

        /** Sets {@code stop}. Stop sequences. */
        public Builder stop(List<String> value) {
            Json.put(json, "stop", value);
            return this;
        }

        /** Sets {@code stop}. Stop sequences. */
        public Builder stop(String... values) {
            Json.put(json, "stop", java.util.Arrays.asList(values));
            return this;
        }

        /** Adds one entry to {@code stop}. Stop sequences. */
        public Builder addStop(String value) {
            Json.add(json, "stop", value);
            return this;
        }

        /** Sets {@code logit_bias}. Token logit bias adjustments. */
        public Builder logitBias(Map<String, Double> value) {
            Json.put(json, "logit_bias", value);
            return this;
        }

        /** Adds one entry to {@code logit_bias}. Token logit bias adjustments. */
        public Builder addLogitBia(String key, Double value) {
            Json.entry(json, "logit_bias", key, value);
            return this;
        }

        /** Sets {@code user}. Identifier of your end user. */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(ProviderPreferences value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}.  */
        public Builder provider(UnaryOperator<ProviderPreferences.Builder> spec) {
            Json.put(json, "provider", spec.apply(ProviderPreferences.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider}. */
        public Builder providerNull() {
            json.put("provider", JSONObject.NULL);
            return this;
        }

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CompletionRequest build() {

            Json.require(json, "prompt");

            return of(Json.copy(json));
        }
    }
}
