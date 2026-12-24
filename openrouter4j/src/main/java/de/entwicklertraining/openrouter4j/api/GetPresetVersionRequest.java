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
 * Get a specific version of a preset: {@code GET /presets/{slug}/versions/{version}}
 *
 * <p>Retrieves a specific version of a preset by its slug and version number.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetPresetVersionRequest extends OpenRouterRequest<GetPresetVersionResponse> {

    private final String url;

    private GetPresetVersionRequest(Builder b) {
        super(b);
        this.url = "/presets/" + Json.segment(b.slug) + "/versions/" + Json.segment(b.version) + b.query;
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
    public GetPresetVersionResponse createResponse(String responseBody) {
        return new GetPresetVersionResponse(Json.object(responseBody), this);
    }

    static Builder builder(OpenRouterClient client, String slug, String version) {
        return new Builder(client, slug, version);
    }

    /** Fluent builder. Options that are not set are not sent. */
    public static final class Builder extends ApiRequestBuilderBase<Builder, GetPresetVersionRequest> {

        private final OpenRouterClient client;
        private final String slug;
        private final String version;
        private final Json.Query query = new Json.Query();
        private final Map<String, String> headers = new java.util.LinkedHashMap<>();

        private Builder(OpenRouterClient client, String slug, String version) {
            super(client);
            this.client = client;
            this.slug = slug;
            this.version = version;

        }

        /** Query parameter {@code workspace_id}. Workspace to act in. Also accepted as a `workspace_id` field in a JSON request body. Defaults to the key's workspace for a key limited to one workspace, otherwise to the account's default workspace. */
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
        public GetPresetVersionRequest build() {

            return new GetPresetVersionRequest(this);
        }

        @Override
        public GetPresetVersionResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public GetPresetVersionResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public GetPresetVersionResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
