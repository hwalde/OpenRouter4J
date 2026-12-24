package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /presets/{slug}/versions/{version}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetPresetVersionResponse extends OpenRouterResponse<GetPresetVersionRequest> {

    GetPresetVersionResponse(JSONObject json, GetPresetVersionRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.GetPresetVersionResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.GetPresetVersionResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public PresetDesignatedVersion data() {
        return Json.get(json, "data", PresetDesignatedVersion::of);
    }
}
