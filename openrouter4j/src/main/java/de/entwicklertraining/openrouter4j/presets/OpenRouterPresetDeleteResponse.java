package de.entwicklertraining.openrouter4j.presets;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import org.json.JSONObject;

/**
 * The response of an {@link OpenRouterPresetDeleteRequest}
 * ({@code DELETE /presets/{slug}}): the archived preset with its currently
 * designated version (schema {@code GetPresetResponse} /
 * {@code PresetWithDesignatedVersion}).
 *
 * <p>All accessors follow the swallow-and-return-{@code null} convention.
 */
public final class OpenRouterPresetDeleteResponse
        extends OpenRouterResponse<OpenRouterPresetDeleteRequest> {

    /**
     * Creates the response view.
     *
     * @param json    the parsed response body (may be {@code null})
     * @param request the request that produced this response
     */
    public OpenRouterPresetDeleteResponse(
            JSONObject json, OpenRouterPresetDeleteRequest request) {
        super(json == null ? new JSONObject() : json, request);
    }

    /**
     * Returns the archived preset with its designated version, or {@code null}
     * when the {@code data} object is absent or not a JSON object.
     *
     * @return the archived preset, or {@code null}
     */
    public OpenRouterPreset preset() {
        if (json == null) {
            return null;
        }
        JSONObject data = json.optJSONObject("data");
        return data == null ? null : new OpenRouterPreset(data);
    }
}
