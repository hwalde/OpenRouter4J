package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /private-providers/{slug}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeletePrivateProviderResponse extends OpenRouterResponse<DeletePrivateProviderRequest> {

    DeletePrivateProviderResponse(JSONObject json, DeletePrivateProviderRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public DeletePrivateProviderResult body() {
        return DeletePrivateProviderResult.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public DeletePrivateProviderResultData data() {
        return Json.get(json, "data", DeletePrivateProviderResultData::of);
    }
}
