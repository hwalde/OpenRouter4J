package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Rerank request input
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateRerankBody extends JsonValue {

    private CreateRerankBody(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateRerankBody of(Object raw) {
        return raw == null ? null : new CreateRerankBody(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "documents") && Json.has(raw, "model") && Json.has(raw, "query") && raw != null;
    }

    /**
     * The list of documents to rerank. Documents may be plain strings, or structured objects with `text` and/or `image` for multimodal models.
     *
     * @return JSON field {@code documents}, {@code null} (a list or map: empty) when absent
     */
    public List<CreateRerankBodyDocumentsItem> documents() {
        return getList("documents", Json.list(CreateRerankBodyDocumentsItem::of));
    }

    /**
     * The rerank model to use
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return get("model", Json::string);
    }

    /**
     * Provider routing preferences for the request.
     *
     * @return JSON field {@code provider}, {@code null} (a list or map: empty) when absent
     */
    public ProviderPreferences provider() {
        return get("provider", ProviderPreferences::of);
    }

    /**
     * The search query to rerank documents against
     *
     * @return JSON field {@code query}, {@code null} (a list or map: empty) when absent
     */
    public String query() {
        return get("query", Json::string);
    }

    /**
     * A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters.
     *
     * @return JSON field {@code session_id}, {@code null} (a list or map: empty) when absent
     */
    public String sessionId() {
        return get("session_id", Json::string);
    }

    /**
     * Number of most relevant documents to return
     *
     * @return JSON field {@code top_n}, {@code null} (a list or map: empty) when absent
     */
    public Long topN() {
        return get("top_n", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code trace}, {@code null} (a list or map: empty) when absent
     */
    public TraceConfig trace() {
        return get("trace", TraceConfig::of);
    }

    /**
     * A unique identifier representing your end-user. Forwarded to Broadcast and private logging as the end-user id; never sent to the provider.
     *
     * @return JSON field {@code user}, {@code null} (a list or map: empty) when absent
     */
    public String user() {
        return get("user", Json::string);
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Fluent builder. Fields that are not set are not sent. */
    public static final class Builder {

        private final JSONObject json = new JSONObject();

        private Builder() {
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateRerankBody build() {

            Json.require(json, "documents");

            Json.require(json, "model");

            Json.require(json, "query");

            return of(Json.copy(json));
        }
    }
}
