package de.entwicklertraining.openrouter4j.files;

import org.json.JSONObject;

/**
 * View of the {@code workspace} storage breakdown inside
 * {@link OpenRouterFileUsageResponse} ({@code GET /files/usage}).
 *
 * <p>Reports usage for the authorized workspace only; other workspaces of the
 * entity are not disclosed, and uploads still in flight are not counted.
 *
 * <p>All accessors follow the library's swallow-and-return-{@code null}
 * convention without coercing wrong-typed scalars. Use {@link #json()} for raw
 * access.
 */
public final class OpenRouterWorkspaceStorageUsage {

    private final JSONObject json;

    OpenRouterWorkspaceStorageUsage(JSONObject json) {
        this.json = json == null ? new JSONObject() : json;
    }

    /**
     * JSON path: {@code workspace_id} - identifier of the workspace these byte
     * counts belong to.
     *
     * @return the workspace id, or {@code null} when absent or not a string
     */
    public String workspaceId() {
        try {
            Object value = json.opt("workspace_id");
            return value instanceof String s ? s : null;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * JSON path: {@code file_bytes} - bytes held by uploaded and generated
     * files in this workspace.
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Long fileBytes() {
        return optLong("file_bytes");
    }

    /**
     * JSON path: {@code session_bytes} - bytes held by sandbox session storage
     * in this workspace.
     *
     * @return the value, or {@code null} when absent or not a number
     */
    public Long sessionBytes() {
        return optLong("session_bytes");
    }

    /**
     * @return the raw JSON object backing this view
     */
    public JSONObject json() {
        return json;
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
