package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.api.base.ApiClient;
import de.entwicklertraining.api.base.ApiRequest;
import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.api.base.streaming.SSEStreamProcessor;
import de.entwicklertraining.api.base.streaming.StreamingFormat;
import de.entwicklertraining.api.base.streaming.StreamingInfo;
import de.entwicklertraining.api.base.streaming.StreamingResponseHandler;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Submit an embedding request: {@code POST /embeddings}
 *
 * <p>Submits an embedding request to the embeddings router
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateEmbeddingsRequest extends OpenRouterRequest<CreateEmbeddingsResponse> {

    private final String url;
    private final String body;

    private CreateEmbeddingsRequest(Builder b) {
        super(b);
        this.url = "/embeddings" + b.query;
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
    public CreateEmbeddingsResponse createResponse(String responseBody) {
        return new CreateEmbeddingsResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateEmbeddingsRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code dimensions}. The number of dimensions for the output embeddings */
        public Builder dimensions(Long value) {
            Json.put(json, "dimensions", value);
            return this;
        }

        /** Sets {@code dimensions}. The number of dimensions for the output embeddings */
        public Builder dimensions(long value) {
            Json.put(json, "dimensions", value);
            return this;
        }

        /** Sets {@code encoding_format}. The format of the output embeddings */
        public Builder encodingFormat(String value) {
            Json.put(json, "encoding_format", value);
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(EmbeddingsInput value) {
            Json.put(json, "input", value);
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(String value) {
            Json.put(json, "input", EmbeddingsInput.of(value));
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(List<String> value) {
            Json.put(json, "input", EmbeddingsInput.ofListString(value));
            return this;
        }

        /** Sets {@code input}.  */
        public Builder input(String... values) {
            Json.put(json, "input", EmbeddingsInput.ofListString(java.util.Arrays.asList(values)));
            return this;
        }

        /** Sets {@code input_type}. The type of input (e.g. search_query, search_document). Document-chunk input (`string[][]`) is only valid with a document input type. */
        public Builder inputType(String value) {
            Json.put(json, "input_type", value);
            return this;
        }

        /** Sets {@code model}. The model to use for embeddings */
        public Builder model(String value) {
            Json.put(json, "model", value);
            return this;
        }

        /** Sets {@code provider}. Provider routing preferences for the request. */
        public Builder provider(ProviderPreferences value) {
            Json.put(json, "provider", value);
            return this;
        }

        /** Sets {@code provider}. Provider routing preferences for the request. */
        public Builder provider(UnaryOperator<ProviderPreferences.Builder> spec) {
            Json.put(json, "provider", spec.apply(ProviderPreferences.builder()).build());
            return this;
        }

        /** Sends an explicit JSON {@code null} for {@code provider}. */
        public Builder providerNull() {
            json.put("provider", JSONObject.NULL);
            return this;
        }

        /** Sets {@code session_id}. A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters. */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(TraceConfig value) {
            Json.put(json, "trace", value);
            return this;
        }

        /** Sets {@code trace}.  */
        public Builder trace(UnaryOperator<TraceConfig.Builder> spec) {
            Json.put(json, "trace", spec.apply(TraceConfig.builder()).build());
            return this;
        }

        /** Sets {@code user}. A unique identifier for the end-user */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Header {@code Idempotency-Key}. Optional key that stops a retry from being billed twice. For 24 hours, repeating it without a cache hit returns a 409 if the first request is still running, was billed, or may have been billed, and a 422 if the request body is different (a 409 with zero data retention). If the first request clearly failed without being billed, the repeat runs. The key is scoped to the organization, workspace, data region, API key and creator. It has no effect in HIPAA workspaces. */
        public Builder idempotencyKey(String value) {
            return header("Idempotency-Key", value == null ? null : String.valueOf(value));
        }

        /** Header {@code X-OpenRouter-Cache}. true enables response caching for this request; false disables it even when a preset enables caching. A preset with cache_enabled false wins over this header. Not sent unless set. */
        public Builder xOpenRouterCache(String value) {
            return header("X-OpenRouter-Cache", value == null ? null : String.valueOf(value));
        }

        /** Header {@code X-OpenRouter-Cache-TTL}. Cache lifetime in seconds, 1-86400, default 300. */
        public Builder xOpenRouterCacheTTL(Long value) {
            return header("X-OpenRouter-Cache-TTL", value == null ? null : String.valueOf(value));
        }

        /** Header {@code X-OpenRouter-Cache-Clear}. true forces a fresh response and replaces the cache entry. No effect unless caching is enabled. */
        public Builder xOpenRouterCacheClear(String value) {
            return header("X-OpenRouter-Cache-Clear", value == null ? null : String.valueOf(value));
        }

        /** Header {@code x-session-id}. Groups related requests into one session, at most 256 characters. Use this header here rather than sessionId(...): OpenRouter's prompt-caching guide says this endpoint does not accept session_id in the body. Grouping only, no sticky routing. */
        public Builder xSessionId(String value) {
            return header("x-session-id", value == null ? null : String.valueOf(value));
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

        /** Streams the response: the handler receives the JSON text of every server-sent event. */
        @Override
        public Builder stream(StreamingResponseHandler<?> handler) {
            json.put("stream", true);
            this.streamingInfo = StreamingInfo.builder()
                    .format(StreamingFormat.SERVER_SENT_EVENTS)
                    .handler(OnceCompleteHandler.of(handler))
                    .customProcessor(new SSEStreamProcessor<>(String.class, SSEStreamProcessor.CommonExtractors.RAW_JSON))
                    .build();
            return this;
        }

        @Override
        public CreateEmbeddingsRequest build() {
            if (whole == null) {

                Json.require(json, "input");

                Json.require(json, "model");

            }

            return new CreateEmbeddingsRequest(this);
        }

        @Override
        public CreateEmbeddingsResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateEmbeddingsResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateEmbeddingsResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
