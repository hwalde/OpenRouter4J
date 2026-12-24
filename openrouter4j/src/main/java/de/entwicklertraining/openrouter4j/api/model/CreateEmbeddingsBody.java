package de.entwicklertraining.openrouter4j.api.model;

import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.json.JSONObject;

/**
 * Embeddings request input
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateEmbeddingsBody extends JsonValue {

    private CreateEmbeddingsBody(Object raw) {
        super(raw);
    }

    /** Wraps any JSON value, including shapes the specification does not know yet. */
    public static CreateEmbeddingsBody of(Object raw) {
        return raw == null ? null : new CreateEmbeddingsBody(Json.wire(raw));
    }

    static boolean matches(Object raw) {
        return Json.has(raw, "input") && Json.has(raw, "model") && raw != null;
    }

    /**
     * The number of dimensions for the output embeddings
     *
     * @return JSON field {@code dimensions}, {@code null} (a list or map: empty) when absent
     */
    public Long dimensions() {
        return get("dimensions", Json::integer);
    }

    /**
     * The format of the output embeddings
     *
     * @return JSON field {@code encoding_format}, {@code null} (a list or map: empty) when absent
     */
    public String encodingFormat() {
        return get("encoding_format", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code input}, {@code null} (a list or map: empty) when absent
     */
    public EmbeddingsInput input() {
        return get("input", EmbeddingsInput::of);
    }

    /**
     * The type of input (e.g. search_query, search_document). Document-chunk input (`string[][]`) is only valid with a document input type.
     *
     * @return JSON field {@code input_type}, {@code null} (a list or map: empty) when absent
     */
    public String inputType() {
        return get("input_type", Json::string);
    }

    /**
     * The model to use for embeddings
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
     * A unique identifier for grouping related requests (e.g., a conversation or agent workflow). Used for observability grouping in Broadcast and private logging; never sent to the provider. If provided in both the request body and the x-session-id header, the body value takes precedence. Maximum of 256 characters.
     *
     * @return JSON field {@code session_id}, {@code null} (a list or map: empty) when absent
     */
    public String sessionId() {
        return get("session_id", Json::string);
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
     * A unique identifier for the end-user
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

        /** Sets any field, for options newer than this library. */
        public Builder set(String field, Object value) {
            Json.put(json, field, value);
            return this;
        }

        public CreateEmbeddingsBody build() {

            Json.require(json, "input");

            Json.require(json, "model");

            return of(Json.copy(json));
        }
    }
}
