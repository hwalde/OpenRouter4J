package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /presets/{slug}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeletePresetResponse extends OpenRouterResponse<DeletePresetRequest> {

    DeletePresetResponse(JSONObject json, DeletePresetRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.GetPresetResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.GetPresetResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public PresetWithDesignatedVersion data() {
        return Json.get(json, "data", PresetWithDesignatedVersion::of);
    }
}
