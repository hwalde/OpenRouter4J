package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /guardrails/{id}/assignments/keys}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class BulkAssignKeysToGuardrailResponse extends OpenRouterResponse<BulkAssignKeysToGuardrailRequest> {

    BulkAssignKeysToGuardrailResponse(JSONObject json, BulkAssignKeysToGuardrailRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public BulkAssignKeysResponse body() {
        return BulkAssignKeysResponse.of(json);
    }

    /**
     * Number of keys successfully assigned
     *
     * @return JSON field {@code assigned_count}, {@code null} (a list or map: empty) when absent
     */
    public Long assignedCount() {
        return Json.get(json, "assigned_count", Json::integer);
    }
}
