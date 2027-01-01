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
 * Submit a rerank request: {@code POST /rerank}
 *
 * <p>Submits a rerank request to the rerank router
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateRerankRequest extends OpenRouterRequest<CreateRerankResponse> {

    private final String url;
    private final String body;

    private CreateRerankRequest(Builder b) {
        super(b);
        this.url = "/rerank" + b.query;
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
    public CreateRerankResponse createResponse(String responseBody) {
        return new CreateRerankResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, CreateRerankRequest> {

        private final OpenRouterClient client;
        private final JSONObject json = new JSONObject();
        private Object whole;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Sets {@code documents}. The list of documents to rerank. Documents may be plain strings, or structured objects with `text` and/or `image` for multimodal models. */
        public Builder documents(List<CreateRerankBodyDocumentsItem> value) {
            Json.put(json, "documents", value);
            return this;
        }

        /** Sets {@code documents}. The list of documents to rerank. Documents may be plain strings, or structured objects with `text` and/or `image` for multimodal models. */
        public Builder documents(CreateRerankBodyDocumentsItem... values) {
            Json.put(json, "documents", java.util.Arrays.asList(values));
            return this;
        }

        /** Sets {@code documents}. The list of documents to rerank. Documents may be plain strings, or structured objects with `text` and/or `image` for multimodal models. */
        public Builder documents(String... values) {
            Json.put(json, "documents", java.util.Arrays.stream(values).map(CreateRerankBodyDocumentsItem::of).toList());
            return this;
        }

        /** Adds one entry to {@code documents}. The list of documents to rerank. Documents may be plain strings, or structured objects with `text` and/or `image` for multimodal models. */
        public Builder addDocument(CreateRerankBodyDocumentsItem value) {
            Json.add(json, "documents", value);
            return this;
        }

        /** Adds one entry to {@code documents}. The list of documents to rerank. Documents may be plain strings, or structured objects with `text` and/or `image` for multimodal models. */
        public Builder addDocument(String value) {
            Json.add(json, "documents", CreateRerankBodyDocumentsItem.of(value));
            return this;
        }

        /** Adds one entry to {@code documents}. The list of documents to rerank. Documents may be plain strings, or structured objects with `text` and/or `image` for multimodal models. */
        public Builder addDocument(CreateRerankBodyDocumentsItemObject value) {
            Json.add(json, "documents", CreateRerankBodyDocumentsItem.of(value));
            return this;
        }

        /** Sets {@code model}. The rerank model to use */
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

        /** Sets {@code query}. The search query to rerank documents against */
        public Builder query(String value) {
            Json.put(json, "query", value);
            return this;
        }

        /** Sets {@code session_id}. A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters. */
        public Builder sessionId(String value) {
            Json.put(json, "session_id", value);
            return this;
        }

        /** Sets {@code top_n}. Number of most relevant documents to return */
        public Builder topN(Long value) {
            Json.put(json, "top_n", value);
            return this;
        }

        /** Sets {@code top_n}. Number of most relevant documents to return */
        public Builder topN(long value) {
            Json.put(json, "top_n", value);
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

        /** Sets {@code user}. A unique identifier representing your end-user. Forwarded to Broadcast and private logging as the end-user id; never sent to the provider. */
        public Builder user(String value) {
            Json.put(json, "user", value);
            return this;
        }

        /** Header {@code Idempotency-Key}. Optional key that stops a retry from being billed twice. For 24 hours, repeating it without a cache hit returns a 409 if the first request is still running, was billed, or may have been billed, and a 422 if the request body is different (a 409 with zero data retention). If the first request clearly failed without being billed, the repeat runs. The key is scoped to the organization, workspace, data region, API key and creator. It has no effect in HIPAA workspaces. */
        public Builder idempotencyKey(String value) {
            return header("Idempotency-Key", value == null ? null : String.valueOf(value));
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
        public CreateRerankRequest build() {
            if (whole == null) {

                Json.require(json, "documents");

                Json.require(json, "model");

                Json.require(json, "query");

            }

            return new CreateRerankRequest(this);
        }

        @Override
        public CreateRerankResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public CreateRerankResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public CreateRerankResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
