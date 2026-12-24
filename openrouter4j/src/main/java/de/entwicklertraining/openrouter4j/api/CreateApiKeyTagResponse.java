package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /api-key-tags}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateApiKeyTagResponse extends OpenRouterResponse<CreateApiKeyTagRequest> {

    CreateApiKeyTagResponse(JSONObject json, CreateApiKeyTagRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ApiKeyTagResponse body() {
        return ApiKeyTagResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ApiKeyTag data() {
        return Json.get(json, "data", ApiKeyTag::of);
    }
}
