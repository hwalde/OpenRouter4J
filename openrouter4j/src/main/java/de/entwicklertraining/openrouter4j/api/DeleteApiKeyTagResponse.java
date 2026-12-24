package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /api-key-tags/{key}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteApiKeyTagResponse extends OpenRouterResponse<DeleteApiKeyTagRequest> {

    DeleteApiKeyTagResponse(JSONObject json, DeleteApiKeyTagRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.DeleteApiKeyTagResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.DeleteApiKeyTagResponse.of(json);
    }

    /**
     * Confirmation that the tag key was deleted
     *
     * @return JSON field {@code deleted}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deleted() {
        return Json.get(json, "deleted", Json::bool);
    }

    /**
     * How many API keys carried the tag key and had it removed
     *
     * @return JSON field {@code removed_from_key_count}, {@code null} (a list or map: empty) when absent
     */
    public Long removedFromKeyCount() {
        return Json.get(json, "removed_from_key_count", Json::integer);
    }
}
