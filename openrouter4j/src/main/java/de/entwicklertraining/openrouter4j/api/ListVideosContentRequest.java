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
 * Download generated video content: {@code GET /videos/{jobId}/content}
 *
 * <p>Streams the generated video content from the upstream provider
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListVideosContentRequest extends OpenRouterRequest<ListVideosContentResponse> {

    private final String url;

    private ListVideosContentRequest(Builder b) {
        super(b);
        this.url = "/videos/" + Json.segment(b.jobId) + "/content" + b.query;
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
    public boolean isBinaryResponse() {
        return true;
    }

    @Override
    public ListVideosContentResponse createResponse(byte[] content) {
        return new ListVideosContentResponse(content, this);
    }

    @Override
    public ListVideosContentResponse createResponse(String content) {
        return createResponse(content == null ? null : content.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    static Builder builder(OpenRouterClient client, String jobId) {
        return new Builder(client, jobId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListVideosContentRequest> {

        private final OpenRouterClient client;
        private final String jobId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String jobId) {
            super(client);
            this.client = client;
            this.jobId = jobId;

        }

        /** Query parameter {@code index}.  */
        public Builder index(Long value) {
            query.put("index", value);
            return this;
        }

        /** Query parameter {@code index}.  */
        public Builder index(long value) {
            query.put("index", value);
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
        public ListVideosContentRequest build() {

            return new ListVideosContentRequest(this);
        }

        @Override
        public ListVideosContentResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListVideosContentResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListVideosContentResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
