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
 * Upload a file: {@code POST /files}
 *
 * <p>Uploads a file to be referenced in future API calls. The file is stored under the workspace of the authenticating API key. Maximum file size: 100 MB; empty files are rejected. The file type is determined from the file contents — not the filename or the declared content type — and must be a PDF, a PNG/JPEG/GIF/WebP image, a DOCX/XLSX/PPTX document, an MP3/WAV/FLAC/OGG audio file, an MP4 video, or UTF-8 text. Text is reported by its structure as `application/json`, `application/x-ndjson`, `text/csv`, `text/markdown`, or `text/plain`.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UploadFileRequest extends OpenRouterRequest<UploadFileResponse> {

    private final String url;
    private final Json.Form form;

    private UploadFileRequest(Builder b) {
        super(b);
        this.url = "/files" + b.query;
        this.form = b.form;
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
        return form.text(true);
    }

    @Override
    public String getContentType() {
        return form.multipartType();
    }

    @Override
    public byte[] getBodyBytes() {
        return form.multipart();
    }

    @Override
    public UploadFileResponse createResponse(String responseBody) {
        return new UploadFileResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, UploadFileRequest> {

        private final OpenRouterClient client;
        private final Json.Form form = new Json.Form();
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Form field {@code file}.  */
        public Builder file(Upload value) {
            form.put("file", value);
            return this;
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
        public UploadFileRequest build() {

            form.require("file");

            return new UploadFileRequest(this);
        }

        @Override
        public UploadFileResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public UploadFileResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public UploadFileResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
