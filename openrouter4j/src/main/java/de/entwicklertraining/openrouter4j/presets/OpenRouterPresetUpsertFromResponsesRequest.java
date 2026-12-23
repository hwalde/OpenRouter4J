package de.entwicklertraining.openrouter4j.presets;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import de.entwicklertraining.openrouter4j.responses.OpenRouterResponsesRequest;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Creates or updates an OpenRouter preset from a Responses-API request body:
 * POST https://openrouter.ai/api/v1/presets/{slug}/responses
 *
 * <p><b>Create-not-infer semantics.</b> This is NOT an inference route: the
 * body (the full {@code ResponsesRequest} schema) is stored as a new version
 * of the preset and the designated version moves to it; nothing is
 * generated. A management key is required - a normal inference key is
 * rejected with an authorization error (the schema documents HTTP 403;
 * observed rejection codes vary). The {@code input} and {@code stream}
 * fields are silently ignored when storing.
 *
 * <p>The body is reused verbatim from an {@link OpenRouterResponsesRequest}
 * built with the ordinary responses builder - no duplicated typing.
 *
 * <p><b>Workspace scoping ({@code workspace_id}).</b> Sent as a URL-encoded
 * query parameter when set via {@link Builder#workspaceId(String)}, never
 * injected into the JSON body: although the shared parameter description says
 * "also accepted as a {@code workspace_id} field in a JSON request body", the
 * operation's {@code ResponsesRequest} schema declares no {@code workspace_id}
 * property, so the query parameter is the only spec-safe way to scope the
 * upsert. Without {@code workspace_id}, the preset is created or updated in
 * the key's workspace (for a single-workspace key) or the account's default
 * workspace.
 */
public final class OpenRouterPresetUpsertFromResponsesRequest extends OpenRouterRequest<OpenRouterPresetUpsertResponse<OpenRouterPresetUpsertFromResponsesRequest>> {

    private final OpenRouterClient client;
    private final String slug;
    private final OpenRouterResponsesRequest bodyRequest;
    private final String workspaceId;

    private OpenRouterPresetUpsertFromResponsesRequest(Builder builder) {
        super(builder);
        this.client = builder.client;
        this.slug = builder.slug;
        this.bodyRequest = builder.bodyRequest;
        this.workspaceId = builder.workspaceId;
    }

    /** @return the URL-encoded slug path segment */
    public String slug() {
        return URLEncoder.encode(slug, StandardCharsets.UTF_8);
    }

    /**
     * Returns the wrapped {@link OpenRouterResponsesRequest} whose JSON body
     * is sent verbatim.
     *
     * @return the wrapped responses request
     */
    public OpenRouterResponsesRequest bodyRequest() {
        return bodyRequest;
    }

    /**
     * Returns the configured {@code workspace_id} query parameter, or
     * {@code null} when unset (the key's or account's default workspace
     * applies).
     *
     * @return the workspace id, or {@code null} when unset
     */
    public String workspaceId() {
        return workspaceId;
    }

    @Override
    public String getRelativeUrl() {
        String path = "/presets/" + URLEncoder.encode(slug, StandardCharsets.UTF_8) + "/responses";
        if (workspaceId == null) {
            return path;
        }
        return path + "?workspace_id=" + URLEncoder.encode(workspaceId, StandardCharsets.UTF_8);
    }

    @Override
    public String getHttpMethod() {
        return "POST";
    }

    /**
     * @return the verbatim body of the wrapped responses request
     */
    @Override
    public String getBody() {
        return bodyRequest == null ? null : bodyRequest.getBody();
    }

    @Override
    public OpenRouterPresetUpsertResponse<OpenRouterPresetUpsertFromResponsesRequest> createResponse(String responseBody) {
        return new OpenRouterPresetUpsertResponse<>(new JSONObject(responseBody), this);
    }

    /**
     * Starting point for building a {@link OpenRouterPresetUpsertFromResponsesRequest}.
     */
    public static final class Builder extends ApiRequestBuilderBase<Builder, OpenRouterPresetUpsertFromResponsesRequest> {

        private final OpenRouterClient client;
        private final String slug;
        private OpenRouterResponsesRequest bodyRequest;
        private String workspaceId;

        /**
         * Creates a builder bound to the given client.
         *
         * @param client the client used to send the request
         * @param slug the preset slug to create or update
         */
        public Builder(OpenRouterClient client, String slug) {
            super(client);
            this.client = client;
            this.slug = slug;
        }

        /**
         * Sets the request body - a Responses-API request built with the
         * ordinary responses builder, whose body is sent verbatim.
         *
         * @param request the responses request supplying the body
         * @return this builder
         */
        public Builder body(OpenRouterResponsesRequest request) {
            this.bodyRequest = request;
            return this;
        }

        /**
         * Sets the {@code workspace_id} query parameter - the workspace in
         * which to create or update the preset. Appended and URL-encoded on
         * the request URL only when set (never added to the
         * {@code ResponsesRequest} JSON body, whose schema declares no
         * {@code workspace_id} property despite the shared parameter
         * description); passing {@code null} unsets the parameter so the
         * default URL shape is preserved.
         * <p>
         * Default when omitted: the key's workspace for a key limited to one
         * workspace, otherwise the account's default workspace. Trap: an
         * unscoped upsert with a multi-workspace management key targets the
         * default workspace rather than a non-default workspace.
         *
         * @param workspaceId the workspace id (UUID), or {@code null} to unset
         * @return this builder
         */
        public Builder workspaceId(String workspaceId) {
            if (workspaceId != null && workspaceId.isBlank()) {
                throw new IllegalArgumentException("workspace_id must not be blank");
            }
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public OpenRouterPresetUpsertFromResponsesRequest build() {
            if (slug == null || slug.isBlank()) {
                throw new IllegalStateException("slug is required to upsert a preset");
            }
            if (".".equals(slug) || "..".equals(slug)) {
                throw new IllegalStateException(
                        "slug of \".\" or \"..\" cannot be addressed by path");
            }
            if (bodyRequest == null) {
                throw new IllegalStateException(
                        "body is required: supply an OpenRouterResponsesRequest via body(...)");
            }
            return new OpenRouterPresetUpsertFromResponsesRequest(this);
        }

        @Override
        public OpenRouterPresetUpsertResponse<OpenRouterPresetUpsertFromResponsesRequest> execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterPresetUpsertResponse<OpenRouterPresetUpsertFromResponsesRequest> executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterPresetUpsertResponse<OpenRouterPresetUpsertFromResponsesRequest> executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
