package de.entwicklertraining.openrouter4j.presets;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * A request to get one preset by slug, including its currently designated
 * version:
 * GET https://openrouter.ai/api/v1/presets/{slug}
 *
 * <p>Useful to check a slug's existence before sending an inference request:
 * an unknown preset slug in the {@code preset} body field is silently ignored
 * on inference, while this read returns 404.
 *
 * <p>Traps:
 * <ul>
 *   <li><b>Workspace scoping ({@code workspace_id}):</b> defaults to the key's
 *       workspace for a key limited to one workspace, otherwise to the
 *       account's default workspace. Without {@link Builder#workspaceId(String)},
 *       a preset living in another workspace answers HTTP 404 even when the
 *       management key has access to that workspace.</li>
 *   <li><b>Archived presets are hidden:</b> a preset archived with
 *       {@link OpenRouterPresetDeleteRequest} is hidden from {@code get} and
 *       {@code list} until restored via {@link OpenRouterPresetRestoreRequest}.</li>
 * </ul>
 */
public final class OpenRouterPresetGetRequest extends OpenRouterRequest<OpenRouterPresetGetResponse> {

    private final OpenRouterClient client;
    private final String slug;
    private final String workspaceId;

    private OpenRouterPresetGetRequest(Builder builder) {
        super(builder);
        this.client = builder.client;
        this.slug = builder.slug;
        this.workspaceId = builder.workspaceId;
    }

    /** @return the URL-encoded slug path segment */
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
    public OpenRouterPresetGetResponse createResponse(String responseBody) {
        return new OpenRouterPresetGetResponse(new JSONObject(responseBody), this);
    }

    /**
     * Starting point for building a {@link OpenRouterPresetGetRequest}.
     */
    public static final class Builder extends ApiRequestBuilderBase<Builder, OpenRouterPresetGetRequest> {

        private final OpenRouterClient client;
        private final String slug;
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
         * Sets the {@code workspace_id} query parameter - the workspace to read
         * the preset from. Appended and URL-encoded only when set; passing
         * {@code null} unsets the parameter so the default URL shape is
         * preserved.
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
        public OpenRouterPresetGetRequest build() {
            if (slug == null || slug.isBlank()) {
                throw new IllegalStateException("slug is required to get a preset");
            }
            if (".".equals(slug) || "..".equals(slug)) {
                throw new IllegalStateException(
                        "slug of \".\" or \"..\" cannot be addressed by path");
            }
            return new OpenRouterPresetGetRequest(this);
        }

        @Override
        public OpenRouterPresetGetResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterPresetGetResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterPresetGetResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
