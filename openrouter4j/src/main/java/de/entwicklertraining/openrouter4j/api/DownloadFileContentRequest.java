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
 * Download file content: {@code GET /files/{file_id}/content}
 *
 * <p>Downloads the raw bytes of a file. Only files created server-side are downloadable; uploaded files return 400.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DownloadFileContentRequest extends OpenRouterRequest<DownloadFileContentResponse> {

    private final String url;

    private DownloadFileContentRequest(Builder b) {
        super(b);
        this.url = "/files/" + Json.segment(b.fileId) + "/content" + b.query;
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
    public DownloadFileContentResponse createResponse(byte[] content) {
        return new DownloadFileContentResponse(content, this);
    }

    @Override
    public DownloadFileContentResponse createResponse(String content) {
        return createResponse(content == null ? null : content.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    static Builder builder(OpenRouterClient client, String fileId) {
        return new Builder(client, fileId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, DownloadFileContentRequest> {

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
        public DownloadFileContentRequest build() {

            return new DownloadFileContentRequest(this);
        }

        @Override
        public DownloadFileContentResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public DownloadFileContentResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public DownloadFileContentResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
