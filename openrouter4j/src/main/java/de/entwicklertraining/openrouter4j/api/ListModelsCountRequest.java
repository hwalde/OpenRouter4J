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
 * Get total count of available models: {@code GET /models/count}
 *
 * <p>
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListModelsCountRequest extends OpenRouterRequest<ListModelsCountResponse> {

    private final String url;

    private ListModelsCountRequest(Builder b) {
        super(b);
        this.url = "/models/count" + b.query;
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "GET";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public ListModelsCountResponse createResponse(String responseBody) {
        return new ListModelsCountResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListModelsCountRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code output_modalities}. Filter models by output modality. Accepts a comma-separated list of modalities (text, image, embeddings, audio, video, rerank, decisions, speech, transcription) or "all" to include all models. Defaults to "text". */
        public Builder outputModalities(String value) {
            query.put("output_modalities", value);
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

        @Override
        public ListModelsCountRequest build() {

            return new ListModelsCountRequest(this);
        }

        @Override
        public ListModelsCountResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListModelsCountResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListModelsCountResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
