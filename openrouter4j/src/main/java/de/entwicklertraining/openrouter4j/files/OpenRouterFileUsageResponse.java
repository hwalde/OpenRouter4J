package de.entwicklertraining.openrouter4j.files;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import org.json.JSONObject;

/**
 * Response of {@code GET /files/usage}: entity-wide storage usage against its
 * cap plus the breakdown for the authorized workspace.
 *
 * <p>{@link #usedBytes()} and {@link #limitBytes()} are entity-wide across
 * every workspace of the authenticating entity; {@link #limitBytes()} is
 * {@code null} when the entity has no cap. {@link #workspace()} discloses only
 * the authorized workspace (other workspaces are not disclosed), and uploads
 * still in flight are not counted.
 *
 * <p>All accessors follow the library's swallow-and-return-{@code null}
 * convention without coercing wrong-typed scalars. Use {@link #getJson()} to
 * inspect the raw response.
 */
public final class OpenRouterFileUsageResponse
        extends OpenRouterResponse<OpenRouterFileUsageRequest> {

    OpenRouterFileUsageResponse(JSONObject json, OpenRouterFileUsageRequest request) {
        super(json, request);
    }

    /**
     * JSON path: {@code used_bytes} - total bytes stored across every workspace
     * of the authenticating entity.
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Long usedBytes() {
        return optLong("used_bytes");
    }

    /**
     * JSON path: {@code limit_bytes} - entity-wide storage cap in bytes shared
     * by every workspace of the entity, or {@code null} when the entity has no
     * cap (or when absent / not a number).
     *
     * @return the cap in bytes, or {@code null} when uncapped, absent, or not a number
     */
    public Long limitBytes() {
        return optLong("limit_bytes");
    }

    /**
     * JSON path: {@code workspace} - storage breakdown for the authorized
     * workspace only (other workspaces are not disclosed; uploads still in
     * flight are not counted).
     *
     * @return the workspace usage view, or {@code null} when absent or not an object
     */
    public OpenRouterWorkspaceStorageUsage workspace() {
        try {
            Object value = json.opt("workspace");
            return value instanceof JSONObject obj ? new OpenRouterWorkspaceStorageUsage(obj) : null;
        } catch (Exception e) {
            return null;
        }
    }

    private Long optLong(String key) {
        try {
            Object value = json.opt(key);
            return value instanceof Number n ? n.longValue() : null;
        } catch (Exception e) {
            return null;
        }
    }
}
