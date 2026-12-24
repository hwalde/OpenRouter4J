package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /guardrails/{id}/assignments/keys/remove}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BulkUnassignKeysFromGuardrailResponse extends OpenRouterResponse<BulkUnassignKeysFromGuardrailRequest> {

    BulkUnassignKeysFromGuardrailResponse(JSONObject json, BulkUnassignKeysFromGuardrailRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public BulkUnassignKeysResponse body() {
        return BulkUnassignKeysResponse.of(json);
    }

    /**
     * Number of keys successfully unassigned
     *
     * @return JSON field {@code unassigned_count}, {@code null} (a list or map: empty) when absent
     */
    public Long unassignedCount() {
        return Json.get(json, "unassigned_count", Json::integer);
    }
}
