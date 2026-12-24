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
 * Promote a container file into workspace documents: {@code POST /containers/{container_id}/files/{file_id}/promote}
 *
 * <p>Copies a file from the container's sandbox prefix into the workspace's durable document storage, so it outlives the container. Returns the new document in the Files API shape, with a durable file id in the documents namespace. The copy counts against the workspace's storage quota. Unlike a direct upload, promoted files are downloadable.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class PromoteContainerFileRequest extends OpenRouterRequest<PromoteContainerFileResponse> {

    private final String url;

    private PromoteContainerFileRequest(Builder b) {
        super(b);
        this.url = "/containers/" + Json.segment(b.containerId) + "/files/" + Json.segment(b.fileId) + "/promote" + b.query;
        b.headers.forEach(this::setHeader);
        applyAppAttribution(b.client);
    }

    @Override
    public String getRelativeUrl() {
        return url;
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    @Override
    public String getBody() {
        return null;
    }

    @Override
    public PromoteContainerFileResponse createResponse(String responseBody) {
        return new PromoteContainerFileResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String containerId, String fileId) {
        return new Builder(client, containerId, fileId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, PromoteContainerFileRequest> {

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
        public PromoteContainerFileRequest build() {

            return new PromoteContainerFileRequest(this);
        }

        @Override
        public PromoteContainerFileResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public PromoteContainerFileResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public PromoteContainerFileResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
