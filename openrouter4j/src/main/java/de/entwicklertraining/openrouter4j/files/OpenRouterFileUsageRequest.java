package de.entwicklertraining.openrouter4j.files;

import de.entwicklertraining.api.base.ApiRequestBuilderBase;
import de.entwicklertraining.openrouter4j.OpenRouterClient;
import de.entwicklertraining.openrouter4j.OpenRouterRequest;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Reports how many bytes the authenticating entity stores in OpenRouter storage
 * against its entity-wide cap:
 * {@code GET https://openrouter.ai/api/v1/files/usage}.
 *
 * <p>The cap ({@code limit_bytes}) and total ({@code used_bytes}) are shared
 * across every workspace of the entity ({@code limit_bytes} is {@code null}
 * when uncapped). The {@code workspace} breakdown discloses usage of the
 * authorized workspace only; uploads still in flight are not counted.
 */
public final class OpenRouterFileUsageRequest
        extends OpenRouterRequest<OpenRouterFileUsageResponse> {

    private final String workspaceId;

    private OpenRouterFileUsageRequest(Builder builder) {
        super(builder);
        this.workspaceId = builder.workspaceId;
    }

    /**
     * Query key: {@code workspace_id} ({@code GET /files/usage}).
     *
     * @return the workspace scope, or {@code null} when unset (caller's default workspace)
     */
    public String workspaceId() {
        return workspaceId;
    }

    @Override
    public String getRelativeUrl() {
        if (workspaceId == null) {
            return "/files/usage";
        }
        return "/files/usage?workspace_id=" + URLEncoder.encode(workspaceId, StandardCharsets.UTF_8);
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
    public OpenRouterFileUsageResponse createResponse(String responseBody) {
        JSONObject json = (responseBody == null || responseBody.trim().isEmpty())
                ? new JSONObject()
                : new JSONObject(responseBody);
        return new OpenRouterFileUsageResponse(json, this);
    }

    /**
     * Builder for {@link OpenRouterFileUsageRequest}.
     */
    public static final class Builder
            extends ApiRequestBuilderBase<Builder, OpenRouterFileUsageRequest> {

        private final OpenRouterClient client;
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
         * Sets the optional {@code workspace_id} query parameter to scope the
         * request to a specific workspace instead of the caller's default
         * workspace. Passing {@code null} unsets the parameter and omits it
         * from the URL; blank values are rejected loudly.
         *
         * <p>This only selects which workspace the {@code workspace} breakdown
         * reports; {@code used_bytes} and {@code limit_bytes} stay entity-wide
         * regardless.
         *
         * @param workspaceId the workspace UUID, or {@code null} to unset
         * @return this builder
         * @throws IllegalArgumentException if {@code workspaceId} is non-null and blank
         */
        public Builder workspaceId(String workspaceId) {
            if (workspaceId != null && workspaceId.trim().isEmpty()) {
                throw new IllegalArgumentException("workspaceId must not be blank");
            }
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public OpenRouterFileUsageRequest build() {
            return new OpenRouterFileUsageRequest(this);
        }

        @Override
        public OpenRouterFileUsageResponse execute() {
            return client.sendRequest(build());
        }

        @Override
        public OpenRouterFileUsageResponse executeWithRetry() {
            return client.sendRequestWithRetry(build());
        }

        @Override
        public OpenRouterFileUsageResponse executeWithExponentialBackoff() {
            return client.sendRequestWithExponentialBackoff(build());
        }
    }
}
