package de.entwicklertraining.openrouter4j.presets;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * A request to list the presets of the account:
 * GET https://openrouter.ai/api/v1/presets
 *
 * <p>This is the read surface for presets - distinct from the
 * {@code preset} body field on inference requests (shipped 1.15.0). The
 * documented way to check a slug's existence before sending: an unknown
 * preset slug on inference is silently ignored, so the request is served
 * without the preset.
 *
 * <p>Workspace scope: the optional {@code workspace_id} query parameter lists
 * the presets of a specific workspace. When omitted, the API defaults to the
 * key's workspace (for a single-workspace key) or to the account's default
 * workspace; presets in other workspaces are not returned unless
 * {@link Builder#workspaceId(String)} is set. Archived presets (deleted via
 * {@link OpenRouterPresetDeleteRequest}) are hidden from this list.
 */
public final class OpenRouterPresetsListRequest extends OpenRouterRequest<OpenRouterPresetsListResponse> {

    private final OpenRouterClient client;
    private final Integer offset;
    private final Integer limit;
    private final String workspaceId;

    private OpenRouterPresetsListRequest(Builder builder) {
        super(builder);
        this.client = builder.client;
        this.offset = builder.offset;
        this.limit = builder.limit;
        this.workspaceId = builder.workspaceId;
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
        StringBuilder url = new StringBuilder("/presets");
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
    public OpenRouterPresetsListResponse createResponse(String responseBody) {
        return new OpenRouterPresetsListResponse(new JSONObject(responseBody), this);
    }

    /**
     * Starting point for building a {@link OpenRouterPresetsListRequest}.
     */
    public static final class Builder extends ApiRequestBuilderBase<Builder, OpenRouterPresetsListRequest> {

        private final OpenRouterClient client;
        private Integer offset;
        private Integer limit;
        private String workspaceId;

        /**
         * Creates a builder bound to the given client.
         *
         * @param client the client used to send the request
         */
        public Builder(OpenRouterClient client) {
            super(client);
            this.client = client;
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
         * Sets the {@code workspace_id} query parameter - the workspace whose
         * presets to list. Appended and URL-encoded only when set; passing
         * {@code null} unsets the parameter so the default URL shape
         * ({@code /presets}) is preserved.
         * <p>
         * Default when omitted: the key's workspace for a key limited to one
         * workspace, otherwise the account's default workspace. Trap: a
         * management key spanning multiple workspaces only lists the default
         * workspace unless {@code workspace_id} is set.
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
        public OpenRouterPresetsListRequest build() {
            return new OpenRouterPresetsListRequest(this);
        }

        @Override
        public OpenRouterPresetsListResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterPresetsListResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterPresetsListResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
