package de.entwicklertraining.openrouter4j.presets;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * A request to list the versions of one preset:
 * GET https://openrouter.ai/api/v1/presets/{slug}/versions
 *
 * <p>Workspace scope: the optional {@code workspace_id} query parameter
 * addresses a preset in a specific workspace. Without
 * {@link Builder#workspaceId(String)}, an unscoped request hits the key's or
 * account's default workspace and returns HTTP 404 when the preset lives in
 * another workspace.
 */
public final class OpenRouterPresetVersionsListRequest extends OpenRouterRequest<OpenRouterPresetVersionsListResponse> {

    private final OpenRouterClient client;
    private final String slug;
    private final Integer offset;
    private final Integer limit;
    private final String workspaceId;

    private OpenRouterPresetVersionsListRequest(Builder builder) {
        super(builder);
        this.client = builder.client;
        this.slug = builder.slug;
        this.offset = builder.offset;
        this.limit = builder.limit;
        this.workspaceId = builder.workspaceId;
    }

    /** @return the URL-encoded slug path segment */
    public String slug() {
        return URLEncoder.encode(slug, StandardCharsets.UTF_8);
    }

    /**
     * Returns the configured {@code offset} query parameter, or {@code null}
     * when unset.
     *
     * @return the pagination offset, or {@code null} when unset
     */
    public Integer offset() {
        return offset;
    }

    /**
     * Returns the configured {@code limit} query parameter, or {@code null}
     * when unset.
     *
     * @return the page size, or {@code null} when unset
     */
    public Integer limit() {
        return limit;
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
        StringBuilder url = new StringBuilder("/presets/")
                .append(URLEncoder.encode(slug, StandardCharsets.UTF_8))
                .append("/versions");
        String separator = "?";
        if (offset != null) {
            url.append(separator).append("offset=").append(offset);
            separator = "&";
        }
        if (limit != null) {
            url.append(separator).append("limit=").append(limit);
            separator = "&";
        }
        if (workspaceId != null) {
            url.append(separator).append("workspace_id=")
                    .append(URLEncoder.encode(workspaceId, StandardCharsets.UTF_8));
        }
        return url.toString();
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
    public OpenRouterPresetVersionsListResponse createResponse(String responseBody) {
        return new OpenRouterPresetVersionsListResponse(new JSONObject(responseBody), this);
    }

    /**
     * Starting point for building a {@link OpenRouterPresetVersionsListRequest}.
     */
    public static final class Builder extends ApiRequestBuilderBase<Builder, OpenRouterPresetVersionsListRequest> {

        private final OpenRouterClient client;
        private final String slug;
        private Integer offset;
        private Integer limit;
        private String workspaceId;

        /**
         * Creates a builder bound to the given client.
         *
         * @param client the client used to send the request
         * @param slug the preset slug
         */
        public Builder(OpenRouterClient client, String slug) {
            super(client);
            this.client = client;
            this.slug = slug;
        }

        /**
         * Sets the {@code offset} query parameter - the number of entries to
         * skip (pagination).
         *
         * @param offset the pagination offset, or {@code null} to unset
         * @return this builder
         */
        public Builder offset(Integer offset) {
            this.offset = offset;
            return this;
        }

        /**
         * Sets the {@code limit} query parameter - the maximum number of
         * entries to return (pagination, API default 50, max 100).
         *
         * @param limit the page size, or {@code null} to unset
         * @return this builder
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Sets the {@code workspace_id} query parameter - the workspace to
         * list preset versions from. Appended and URL-encoded only when set;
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
        public OpenRouterPresetVersionsListRequest build() {
            if (slug == null || slug.isBlank()) {
                throw new IllegalStateException("slug is required to list preset versions");
            }
            if (".".equals(slug) || "..".equals(slug)) {
                throw new IllegalStateException(
                        "slug of \".\" or \"..\" cannot be addressed by path");
            }
            return new OpenRouterPresetVersionsListRequest(this);
        }

        @Override
        public OpenRouterPresetVersionsListResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterPresetVersionsListResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterPresetVersionsListResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
