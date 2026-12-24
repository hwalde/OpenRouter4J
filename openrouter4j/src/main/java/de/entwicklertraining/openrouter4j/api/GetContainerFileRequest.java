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
 * Retrieve a container file: {@code GET /containers/{container_id}/files/{file_id}}
 *
 * <p>Returns the metadata of a single file in a container.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetContainerFileRequest extends OpenRouterRequest<GetContainerFileResponse> {

    private final String url;

    private GetContainerFileRequest(Builder b) {
        super(b);
        this.url = "/containers/" + Json.segment(b.containerId) + "/files/" + Json.segment(b.fileId) + b.query;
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
    public GetContainerFileResponse createResponse(String responseBody) {
        return new GetContainerFileResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String containerId, String fileId) {
        return new Builder(client, containerId, fileId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetContainerFileRequest> {

        private final OpenRouterClient client;
        private final String containerId;
        private final String fileId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String containerId, String fileId) {
            super(client);
            this.client = client;
            this.containerId = containerId;
            this.fileId = fileId;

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
        public GetContainerFileRequest build() {

            return new GetContainerFileRequest(this);
        }

        @Override
        public GetContainerFileResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetContainerFileResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetContainerFileResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
