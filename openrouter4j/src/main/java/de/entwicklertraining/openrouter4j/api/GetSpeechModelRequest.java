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
 * Get a text-to-speech model: {@code GET /audio/speech/models/{author}/{slug}}
 *
 * <p>Returns a text-to-speech model with each endpoint's own inputs and speech output parameters.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetSpeechModelRequest extends OpenRouterRequest<GetSpeechModelResponse> {

    private final String url;

    private GetSpeechModelRequest(Builder b) {
        super(b);
        this.url = "/audio/speech/models/" + Json.segment(b.author) + "/" + Json.segment(b.slug) + b.query;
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
    public GetSpeechModelResponse createResponse(String responseBody) {
        return new GetSpeechModelResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String author, String slug) {
        return new Builder(client, author, slug);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetSpeechModelRequest> {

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
        public GetSpeechModelRequest build() {

            return new GetSpeechModelRequest(this);
        }

        @Override
        public GetSpeechModelResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetSpeechModelResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetSpeechModelResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
