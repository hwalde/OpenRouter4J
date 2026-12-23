package de.entwicklertraining.openrouter4j.presets;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import org.json.JSONObject;

/**
 * The response of an {@link OpenRouterPresetRestoreRequest}
 * ({@code POST /presets/{slug}/restore}): the restored preset with its
 * currently designated version (schema {@code GetPresetResponse} /
 * {@code PresetWithDesignatedVersion}).
 *
 * <p>All accessors follow the swallow-and-return-{@code null} convention.
 */
public final class OpenRouterPresetRestoreResponse
        extends OpenRouterResponse<OpenRouterPresetRestoreRequest> {

    /**
     * Creates the response view.
     *
     * @param json    the parsed response body (may be {@code null})
     * @param request the request that produced this response
     */
    public OpenRouterPresetRestoreResponse(
            JSONObject json, OpenRouterPresetRestoreRequest request) {
        super(json == null ? new JSONObject() : json, request);
    }

    /**
     * Returns the restored preset with its designated version, or {@code null}
     * when the {@code data} object is absent or not a JSON object.
     *
     * @return the restored preset, or {@code null}
     */
    public OpenRouterPreset preset() {
        if (json == null) {
            return null;
        }
        JSONObject data = json.optJSONObject("data");
        return data == null ? null : new OpenRouterPreset(data);
    }
}
