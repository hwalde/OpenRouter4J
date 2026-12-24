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
 * Get file metadata: {@code GET /files/{file_id}}
 *
 * <p>Retrieves metadata for a single file owned by the requesting workspace.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetFileMetadataRequest extends OpenRouterRequest<GetFileMetadataResponse> {

    private final String url;

    private GetFileMetadataRequest(Builder b) {
        super(b);
        this.url = "/files/" + Json.segment(b.fileId) + b.query;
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
    public GetFileMetadataResponse createResponse(String responseBody) {
        return new GetFileMetadataResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String fileId) {
        return new Builder(client, fileId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetFileMetadataRequest> {

        private final OpenRouterClient client;
        private final String fileId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String fileId) {
            super(client);
            this.client = client;
            this.fileId = fileId;

        }

        /** Query parameter {@code workspace_id}. Workspace to scope the request to. Defaults to the caller’s default workspace. */
        public Builder workspaceId(String value) {
            query.put("workspace_id", value);
            return this;
        }

        /** Query parameter {@code provider}. Store or read this file on the named provider using your own API key for it. Omit to use OpenRouter storage. */
        public Builder provider(String value) {
            query.put("provider", value);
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
        public GetFileMetadataRequest build() {

            return new GetFileMetadataRequest(this);
        }

        @Override
        public GetFileMetadataResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetFileMetadataResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetFileMetadataResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
