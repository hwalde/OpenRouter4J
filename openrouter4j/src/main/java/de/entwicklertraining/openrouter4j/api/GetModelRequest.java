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
 * Get a model by its slug: {@code GET /model/{author}/{slug}}
 *
 * <p>Returns full details for a single model identified by its author and slug (e.g. openai/gpt-4). Supports variant suffixes (e.g. openai/gpt-4:free) and resolves known slug aliases.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetModelRequest extends OpenRouterRequest<GetModelResponse> {

    private final String url;

    private GetModelRequest(Builder b) {
        super(b);
        this.url = "/model/" + Json.segment(b.author) + "/" + Json.segment(b.slug) + b.query;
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
    public GetModelResponse createResponse(String responseBody) {
        return new GetModelResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String author, String slug) {
        return new Builder(client, author, slug);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetModelRequest> {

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
        public GetModelRequest build() {

            return new GetModelRequest(this);
        }

        @Override
        public GetModelResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetModelResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetModelResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
