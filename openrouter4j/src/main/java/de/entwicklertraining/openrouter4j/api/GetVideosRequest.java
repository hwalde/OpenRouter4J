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
 * Poll video generation status: {@code GET /videos/{jobId}}
 *
 * <p>Returns job status and content URLs when completed
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetVideosRequest extends OpenRouterRequest<GetVideosResponse> {

    private final String url;

    private GetVideosRequest(Builder b) {
        super(b);
        this.url = "/videos/" + Json.segment(b.jobId) + b.query;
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
    public GetVideosResponse createResponse(String responseBody) {
        return new GetVideosResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String jobId) {
        return new Builder(client, jobId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetVideosRequest> {

        private final OpenRouterClient client;
        private final String jobId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String jobId) {
            super(client);
            this.client = client;
            this.jobId = jobId;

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
        public GetVideosRequest build() {

            return new GetVideosRequest(this);
        }

        @Override
        public GetVideosResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetVideosResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetVideosResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
