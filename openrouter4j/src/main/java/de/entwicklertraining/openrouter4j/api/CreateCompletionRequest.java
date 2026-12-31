package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Create a text completion (legacy Completions API): {@code POST /completions}
 *
 * <p>Continues a plain text prompt; for conversations use chat().completion(). This builder does not support streaming, do not set stream. Only models whose catalog entry lists /api/v1/completions offer it.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateCompletionRequest extends OpenRouterRequest<CreateCompletionResponse> {

    private final String url;
    private final String body;

    private CreateCompletionRequest(Builder b) {
        super(b);
        this.url = "/completions" + b.query;
        this.body = Json.text(b.whole != null ? b.whole : b.json);
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        return body;
    }

    @Override
    public CreateCompletionResponse createResponse(String responseBody) {
        return new CreateCompletionResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateCompletionRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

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

        /** Sets any request header; {@code null} removes it. */
        public Builder header(String name, String value) {
            if (value == null) {
                headers.remove(name);
            } else {
                headers.put(name, value);
            }
            return this;
        }

        /** Sets any query parameter, for options newer than this library. */
        public Builder queryParam(String name, Object value) {
            query.put(name, value);
            return this;
        }

        /** Sets any body field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        @Override
        public CreateCompletionRequest build() {
            if (whole == null) {

                Json.require(json, "prompt");

            }

            return new CreateCompletionRequest(this);
        }

        @Override
        public CreateCompletionResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateCompletionResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateCompletionResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
