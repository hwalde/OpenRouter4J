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
 * Get a speech-to-text model: {@code GET /audio/transcriptions/models/{author}/{slug}}
 *
 * <p>Returns a speech-to-text model with each endpoint's own typed members.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetTranscriptionModelRequest extends OpenRouterRequest<GetTranscriptionModelResponse> {

    private final String url;

    private GetTranscriptionModelRequest(Builder b) {
        super(b);
        this.url = "/audio/transcriptions/models/" + Json.segment(b.author) + "/" + Json.segment(b.slug) + b.query;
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
    public GetTranscriptionModelResponse createResponse(String responseBody) {
        return new GetTranscriptionModelResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String author, String slug) {
        return new Builder(client, author, slug);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetTranscriptionModelRequest> {

        private final OpenRouterClient client;
        private final String author;
        private final String slug;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String author, String slug) {
            super(client);
            this.client = client;
            this.author = author;
            this.slug = slug;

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
        public GetTranscriptionModelRequest build() {

            return new GetTranscriptionModelRequest(this);
        }

        @Override
        public GetTranscriptionModelResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetTranscriptionModelResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetTranscriptionModelResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
