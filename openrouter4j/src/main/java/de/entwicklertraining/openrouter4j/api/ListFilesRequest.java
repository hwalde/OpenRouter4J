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
 * List files: {@code GET /files}
 *
 * <p>Lists files belonging to the workspace of the authenticating API key.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListFilesRequest extends OpenRouterRequest<ListFilesResponse> {

    private final String url;

    private ListFilesRequest(Builder b) {
        super(b);
        this.url = "/files" + b.query;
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
    public ListFilesResponse createResponse(String responseBody) {
        return new ListFilesResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListFilesRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code limit}. Maximum number of files to return (1–1000). */
        public Builder limit(Long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of files to return (1–1000). */
        public Builder limit(long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code cursor}. Opaque pagination cursor from a previous response. */
        public Builder cursor(String value) {
            query.put("cursor", value);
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

        /** Query parameter {@code after}. OpenAI-style forward cursor: the id to list after. */
        public Builder after(String value) {
            query.put("after", value);
            return this;
        }

        /** Query parameter {@code after_id}. Anthropic-style forward cursor: the id to list after. */
        public Builder afterId(String value) {
            query.put("after_id", value);
            return this;
        }

        /** Query parameter {@code before_id}. Anthropic-style reverse cursor. Not supported by OpenRouter storage. */
        public Builder beforeId(String value) {
            query.put("before_id", value);
            return this;
        }

        /** Query parameter {@code order}. Sort direction. Only `asc` is supported by OpenRouter storage. */
        public Builder order(String value) {
            query.put("order", value);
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
        public ListFilesRequest build() {

            return new ListFilesRequest(this);
        }

        @Override
        public ListFilesResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListFilesResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListFilesResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
