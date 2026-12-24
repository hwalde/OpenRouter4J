package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /guardrails/policies/assignments/scim-groups/{mapping_id}/opt-outs}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteScimGroupPolicyOptOutResponse extends OpenRouterResponse<DeleteScimGroupPolicyOptOutRequest> {

    DeleteScimGroupPolicyOptOutResponse(JSONObject json, DeleteScimGroupPolicyOptOutRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public DeleteScimGroupOptOutResponse body() {
        return DeleteScimGroupOptOutResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code deleted}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deleted() {
        return Json.get(json, "deleted", Json::bool);
    }
}
