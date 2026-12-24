package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /presets/{slug}/chat/completions}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreatePresetsChatCompletionsResponse extends OpenRouterResponse<CreatePresetsChatCompletionsRequest> {

    CreatePresetsChatCompletionsResponse(JSONObject json, CreatePresetsChatCompletionsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public CreatePresetFromInferenceResponse body() {
        return CreatePresetFromInferenceResponse.of(json);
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
