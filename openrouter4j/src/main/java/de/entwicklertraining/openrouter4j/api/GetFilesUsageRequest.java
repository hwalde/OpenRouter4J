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
 * Get storage usage: {@code GET /files/usage}
 *
 * <p>Reports how many bytes the authenticating entity stores in OpenRouter storage, against its cap. The cap is shared by every workspace of the entity.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetFilesUsageRequest extends OpenRouterRequest<GetFilesUsageResponse> {

    private final String url;

    private GetFilesUsageRequest(Builder b) {
        super(b);
        this.url = "/files/usage" + b.query;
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
    public GetFilesUsageResponse createResponse(String responseBody) {
        return new GetFilesUsageResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client) {
        return new Builder(client);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetFilesUsageRequest> {

        private final OpenRouterClient client;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client) {
            super(client);
            this.client = client;

        }

        /** Query parameter {@code workspace_id}. Workspace to scope the request to. Defaults to the caller’s default workspace. */
        public Builder workspaceId(String value) {
            query.put("workspace_id", value);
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
        public GetFilesUsageRequest build() {

            return new GetFilesUsageRequest(this);
        }

        @Override
        public GetFilesUsageResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetFilesUsageResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetFilesUsageResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
