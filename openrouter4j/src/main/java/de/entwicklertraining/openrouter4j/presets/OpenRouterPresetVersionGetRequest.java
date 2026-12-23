package de.entwicklertraining.openrouter4j.presets;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * A request to get one specific version of a preset:
 * GET https://openrouter.ai/api/v1/presets/{slug}/versions/{version}
 *
 * <p>Workspace scope: the optional {@code workspace_id} query parameter
 * addresses a preset in a specific workspace. Without
 * {@link Builder#workspaceId(String)}, an unscoped request hits the key's or
 * account's default workspace and returns HTTP 404 when the preset lives in
 * another workspace.
 */
public final class OpenRouterPresetVersionGetRequest extends OpenRouterRequest<OpenRouterPresetVersionGetResponse> {

    private final OpenRouterClient client;
    private final String slug;
    private final String version;
    private final String workspaceId;

    private OpenRouterPresetVersionGetRequest(Builder builder) {
        super(builder);
        this.client = builder.client;
        this.slug = builder.slug;
        this.version = builder.version;
        this.workspaceId = builder.workspaceId;
    }

    /** @return the URL-encoded slug path segment */
    public String slug() {
        return URLEncoder.encode(slug, StandardCharsets.UTF_8);
    }

    /** @return the URL-encoded version path segment */
    public String version() {
        return URLEncoder.encode(version, StandardCharsets.UTF_8);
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
        String path = "/presets/" + URLEncoder.encode(slug, StandardCharsets.UTF_8)
                + "/versions/" + URLEncoder.encode(version, StandardCharsets.UTF_8);
        if (workspaceId == null) {
            return path;
        }
        return path + "?workspace_id=" + URLEncoder.encode(workspaceId, StandardCharsets.UTF_8);
    }

    @Override
    public String getHttpMethod() {
        return "GET";
    }

    /**
     * GET requests carry no body.
     *
     * @return always {@code null}
     */
    @Override
    public String getBody() {
        return null;
    }

    @Override
    public OpenRouterPresetVersionGetResponse createResponse(String responseBody) {
        return new OpenRouterPresetVersionGetResponse(new JSONObject(responseBody), this);
    }

    /**
     * Starting point for building a {@link OpenRouterPresetVersionGetRequest}.
     */
    public static final class Builder extends ApiRequestBuilderBase<Builder, OpenRouterPresetVersionGetRequest> {

        private final OpenRouterClient client;
        private final String slug;
        private final String version;
        private String workspaceId;

        /**
         * Creates a builder bound to the given client.
         *
         * @param client the client used to send the request
         * @param slug the preset slug
         * @param version the version number (or {@code latest})
         */
        public Builder(OpenRouterClient client, String slug, String version) {
            super(client);
            this.client = client;
            this.slug = slug;
            this.version = version;
        }

        /**
         * Sets the {@code workspace_id} query parameter - the workspace to read
         * the preset version from. Appended and URL-encoded only when set;
         * passing {@code null} unsets the parameter so the default URL shape
         * is preserved.
         * <p>
         * Default when omitted: the key's workspace for a key limited to one
         * workspace, otherwise the account's default workspace. Trap: an
         * unscoped read with a multi-workspace management key only checks the
         * default workspace and returns HTTP 404 for a preset in another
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
        public OpenRouterPresetVersionGetRequest build() {
            if (slug == null || slug.isBlank()) {
                throw new IllegalStateException("slug is required to get a preset version");
            }
            if (".".equals(slug) || "..".equals(slug)) {
                throw new IllegalStateException(
                        "slug of \".\" or \"..\" cannot be addressed by path");
            }
            if (version == null || version.isBlank()) {
                throw new IllegalStateException("version is required to get a preset version");
            }
            if (".".equals(version) || "..".equals(version)) {
                throw new IllegalStateException(
                        "version of \".\" or \"..\" cannot be addressed by path");
            }
            return new OpenRouterPresetVersionGetRequest(this);
        }

        @Override
        public OpenRouterPresetVersionGetResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterPresetVersionGetResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterPresetVersionGetResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
