package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /routing/shadow-rules/targets}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListShadowRuleTargetsResponse extends OpenRouterResponse<ListShadowRuleTargetsRequest> {

    ListShadowRuleTargetsResponse(JSONObject json, ListShadowRuleTargetsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListShadowRuleTargetsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListShadowRuleTargetsResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ListShadowRuleTargetsResponseData data() {
        return Json.get(json, "data", ListShadowRuleTargetsResponseData::of);
    }
}
