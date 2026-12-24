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
 * Get request &amp; usage metadata for a generation: {@code GET /generation}
 *
 * <p>
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetGenerationRequest extends OpenRouterRequest<GetGenerationResponse> {

    private final String url;

    private GetGenerationRequest(Builder b) {
        super(b);
        this.url = "/generation" + b.query;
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
    public GetGenerationResponse createResponse(String responseBody) {
        return new GetGenerationResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetGenerationRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code id}. The generation ID, including a 3D generation job ID */
        public Builder id(String value) {
            query.put("id", value);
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
        public GetGenerationRequest build() {

            query.require("id");

            return new GetGenerationRequest(this);
        }

        @Override
        public GetGenerationResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetGenerationResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetGenerationResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
