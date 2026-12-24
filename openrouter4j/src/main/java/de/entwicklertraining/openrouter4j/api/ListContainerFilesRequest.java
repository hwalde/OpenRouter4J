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
 * List container files: {@code GET /containers/{container_id}/files}
 *
 * <p>Lists the files in a container, in lexicographic path order. The container id is the canonical id returned in bash/shell tool results; a restarted session is a separate container with its own id. Paginate with `limit` and `after` (pass the previous page’s `last_id`); `has_more: true` always means the next page is fetchable that way. `last_id` is the resume cursor: it is the last listed file’s id, except when a page ends at the per-request scan bound on hidden bookkeeping objects, where it names the scan position instead and may not appear in `data` (which can then be empty).
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListContainerFilesRequest extends OpenRouterRequest<ListContainerFilesResponse> {

    private final String url;

    private ListContainerFilesRequest(Builder b) {
        super(b);
        this.url = "/containers/" + Json.segment(b.containerId) + "/files" + b.query;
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
    public ListContainerFilesResponse createResponse(String responseBody) {
        return new ListContainerFilesResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String containerId) {
        return new Builder(client, containerId);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, ListContainerFilesRequest> {

        private final OpenRouterClient client;
        private final String containerId;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String containerId) {
            super(client);
            this.client = client;
            this.containerId = containerId;

        }

        /** Query parameter {@code limit}. Maximum number of files to return (1-1000). Defaults to 100 when absent. */
        public Builder limit(Long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code limit}. Maximum number of files to return (1-1000). Defaults to 100 when absent. */
        public Builder limit(long value) {
            query.put("limit", value);
            return this;
        }

        /** Query parameter {@code after}. Forward cursor: the previous page’s `last_id` (or any container file id); listing resumes strictly after that path. A `last_id` from a page that stopped at the scan bound may name a directory-marker path (trailing `/`) that was never listed as a file; such cursors are accepted. */
        public Builder after(String value) {
            query.put("after", value);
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
        public ListContainerFilesRequest build() {

            return new ListContainerFilesRequest(this);
        }

        @Override
        public ListContainerFilesResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public ListContainerFilesResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public ListContainerFilesResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
