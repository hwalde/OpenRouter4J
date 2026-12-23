package de.entwicklertraining.openrouter4j.presets;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Restores (re-activates) an archived OpenRouter preset by slug:
 * {@code POST https://openrouter.ai/api/v1/presets/{slug}/restore} (operationId
 * {@code restorePreset}).
 *
 * <p><strong>Restore semantics (traps):</strong>
 * <ul>
 *   <li><b>Re-activates without creating a version:</b> restoring an archived
 *       preset sets its status back to {@code "active"} so it resolves for
 *       inference and appears in {@code get} / {@code list} again. No new
 *       version is created and {@code designated_version_id} is unchanged.</li>
 *   <li><b>Idempotent on active, HTTP 409 on disabled:</b> restoring an already
 *       {@code active} preset returns it unchanged; attempting to restore a
 *       {@code disabled} preset is rejected with HTTP 409 Conflict.</li>
 *   <li><b>Management key required:</b> requires a read-write
 *       <a href="https://openrouter.ai/docs/guides/overview/auth/management-api-keys">management key</a>;
 *       inference API keys are rejected with HTTP 403.</li>
 *   <li><b>Workspace scoping ({@code workspace_id}):</b> defaults to the key's
 *       workspace for a key limited to one workspace, otherwise to the
 *       account's default workspace. An unscoped restore against a
 *       multi-workspace management key targets the default workspace and
 *       answers HTTP 404 when the archived preset lives in another workspace.
 *       Although the operation description mentions that {@code workspace_id}
 *       may be sent as a query parameter or a JSON body field, the OpenAPI
 *       parameter schema declares {@code workspace_id} as {@code in: query}
 *       with no {@code requestBody} schema; this request sends
 *       {@code workspace_id} as a URL-encoded query parameter uniformly across
 *       all nine preset requests and sends {@code "{}"} as the POST body.</li>
 * </ul>
 */
public final class OpenRouterPresetRestoreRequest
        extends OpenRouterRequest<OpenRouterPresetRestoreResponse> {

    private final OpenRouterClient client;
    private final String slug;
    private final String workspaceId;

    private OpenRouterPresetRestoreRequest(Builder builder) {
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
        String path = "/presets/" + URLEncoder.encode(slug, StandardCharsets.UTF_8) + "/restore";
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
     * Returns an empty JSON object {@code "{}"} ({@code workspace_id} travels
     * in the query string, matching all other preset operations).
     *
     * @return {@code "{}"}
     */
    @Override
    public String getBody() {
        return "{}";
    }

    @Override
    public OpenRouterPresetRestoreResponse createResponse(String responseBody) {
        JSONObject parsed = (responseBody == null || responseBody.isBlank())
                ? new JSONObject()
                : new JSONObject(responseBody);
        return new OpenRouterPresetRestoreResponse(parsed, this);
    }

    /**
     * Starting point for building an {@link OpenRouterPresetRestoreRequest}.
     */
    public static final class Builder
            extends ApiRequestBuilderBase<Builder, OpenRouterPresetRestoreRequest> {

        private final OpenRouterClient client;
        private final String slug;
        private String workspaceId;

        /**
         * Creates a builder bound to the given client and preset slug.
         *
         * @param client the client used to send the request
         * @param slug   the archived preset slug to restore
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
        public OpenRouterPresetRestoreRequest build() {
            if (slug == null || slug.isBlank()) {
                throw new IllegalStateException("slug is required to restore a preset");
            }
            if (".".equals(slug) || "..".equals(slug)) {
                throw new IllegalStateException(
                        "slug of \".\" or \"..\" cannot be addressed by path");
            }
            return new OpenRouterPresetRestoreRequest(this);
        }

        @Override
        public OpenRouterPresetRestoreResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterPresetRestoreResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterPresetRestoreResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
