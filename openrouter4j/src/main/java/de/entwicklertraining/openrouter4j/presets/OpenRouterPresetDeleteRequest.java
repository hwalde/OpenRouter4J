package de.entwicklertraining.openrouter4j.presets;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Archives an OpenRouter preset by slug:
 * {@code DELETE https://openrouter.ai/api/v1/presets/{slug}} (operationId
 * {@code deletePreset}).
 *
 * <p><strong>Soft-archive semantics (traps):</strong>
 * <ul>
 *   <li><b>Soft archive, slug stays taken:</b> deleting a preset archives it
 *       ({@code status: "archived"}) rather than permanently erasing it. The
 *       preset and all of its versions are kept, and the slug remains taken.
 *       The archived preset no longer resolves for inference (inference
 *       requests referencing it fail until it is restored) and is hidden from
 *       {@link OpenRouterPresetsListRequest} ({@code GET /presets}) and
 *       {@link OpenRouterPresetGetRequest} ({@code GET /presets/{slug}}).
 *       Re-activate it with {@link OpenRouterPresetRestoreRequest}
 *       ({@code POST /presets/{slug}/restore}).</li>
 *   <li><b>Idempotent on archived, HTTP 409 on disabled:</b> deleting an
 *       already-archived preset succeeds again and returns the archived preset
 *       with its designated version; attempting to delete a {@code disabled}
 *       preset is rejected with HTTP 409 Conflict.</li>
 *   <li><b>Management key required:</b> requires a read-write
 *       <a href="https://openrouter.ai/docs/guides/overview/auth/management-api-keys">management key</a>;
 *       inference API keys are rejected with HTTP 403.</li>
 *   <li><b>Workspace scoping ({@code workspace_id}):</b> defaults to the key's
 *       workspace for a key limited to one workspace, otherwise to the
 *       account's default workspace. An unscoped delete against a multi-workspace
 *       management key targets the default workspace and answers HTTP 404 when
 *       the preset lives in another workspace. Although the operation
 *       description mentions that {@code workspace_id} is also accepted as a
 *       JSON body field, the OpenAPI parameter schema declares it {@code in: query}
 *       with no {@code requestBody}; this builder sends {@code workspace_id} as
 *       a URL-encoded query parameter uniformly across all preset operations
 *       and leaves the {@code DELETE} body {@code null}.</li>
 * </ul>
 */
public final class OpenRouterPresetDeleteRequest
        extends OpenRouterRequest<OpenRouterPresetDeleteResponse> {

    private final OpenRouterClient client;
    private final String slug;
    private final String workspaceId;

    private OpenRouterPresetDeleteRequest(Builder builder) {
        super(builder);
        this.client = builder.client;
        this.slug = builder.slug;
        this.workspaceId = builder.workspaceId;
    }

    /**
     * Returns the URL-encoded {@code slug} path segment.
     *
     * @return the URL-encoded preset slug
     */
    public String slug() {
        return URLEncoder.encode(slug, StandardCharsets.UTF_8);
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
        String path = "/presets/" + URLEncoder.encode(slug, StandardCharsets.UTF_8);
        if (workspaceId == null) {
            return path;
        }
        return path + "?workspace_id=" + URLEncoder.encode(workspaceId, StandardCharsets.UTF_8);
    }

    @Override
    public String getHttpMethod() {
        return "DELETE";
    }

    /**
     * DELETE requests carry no body ({@code workspace_id} travels in the query
     * string).
     *
     * @return always {@code null}
     */
    @Override
    public String getBody() {
        return null;
    }

    @Override
    public OpenRouterPresetDeleteResponse createResponse(String responseBody) {
        JSONObject parsed = (responseBody == null || responseBody.isBlank())
                ? new JSONObject()
                : new JSONObject(responseBody);
        return new OpenRouterPresetDeleteResponse(parsed, this);
    }

    /**
     * Starting point for building an {@link OpenRouterPresetDeleteRequest}.
     */
    public static final class Builder
            extends ApiRequestBuilderBase<Builder, OpenRouterPresetDeleteRequest> {

        private final OpenRouterClient client;
        private final String slug;
        private String workspaceId;

        /**
         * Creates a builder bound to the given client and preset slug.
         *
         * @param client the client used to send the request
         * @param slug   the preset slug to archive
         */
        public Builder(OpenRouterClient client, String slug) {
            super(client);
            this.client = client;
            this.slug = slug;
        }

        /**
         * Sets the {@code workspace_id} query parameter - the workspace to act
         * in. Appended and URL-encoded only when set; passing {@code null}
         * unsets the parameter so the default URL shape is preserved.
         * <p>
         * Default when omitted: the key's workspace for a key limited to one
         * workspace, otherwise the account's default workspace. Trap: an
         * unscoped request with a multi-workspace management key only checks
         * the default workspace and returns HTTP 404 for a preset in another
         * workspace.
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
        public OpenRouterPresetDeleteRequest build() {
            if (slug == null || slug.isBlank()) {
                throw new IllegalStateException("slug is required to delete a preset");
            }
            if (".".equals(slug) || "..".equals(slug)) {
                throw new IllegalStateException(
                        "slug of \".\" or \"..\" cannot be addressed by path");
            }
            return new OpenRouterPresetDeleteRequest(this);
        }

        @Override
        public OpenRouterPresetDeleteResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterPresetDeleteResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterPresetDeleteResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
