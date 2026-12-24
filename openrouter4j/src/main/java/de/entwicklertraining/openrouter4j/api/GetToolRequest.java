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
 * Get a server tool: {@code GET /tools/{name}}
 *
 * <p>One server tool by canonical name or any accepted alias, with the models that run it natively.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetToolRequest extends OpenRouterRequest<GetToolResponse> {

    private final String url;

    private GetToolRequest(Builder b) {
        super(b);
        this.url = "/tools/" + Json.segment(b.name) + b.query;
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
    public GetToolResponse createResponse(String responseBody) {
        return new GetToolResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String name) {
        return new Builder(client, name);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetToolRequest> {

        private final OpenRouterClient client;
        private final String name;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String name) {
            super(client);
            this.client = client;
            this.name = name;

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
        public GetToolRequest build() {

            return new GetToolRequest(this);
        }

        @Override
        public GetToolResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetToolResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetToolResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
