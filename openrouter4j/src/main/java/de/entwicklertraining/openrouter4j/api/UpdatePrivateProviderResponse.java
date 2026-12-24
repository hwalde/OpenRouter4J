package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PATCH /private-providers/{slug}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdatePrivateProviderResponse extends OpenRouterResponse<UpdatePrivateProviderRequest> {

    UpdatePrivateProviderResponse(JSONObject json, UpdatePrivateProviderRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public UpdatePrivateProviderResult body() {
        return UpdatePrivateProviderResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public PrivateProvider data() {
        return Json.get(json, "data", PrivateProvider::of);
    }
}
