package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /routing/shadow-rules}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListShadowRulesResponse extends OpenRouterResponse<ListShadowRulesRequest> {

    ListShadowRulesResponse(JSONObject json, ListShadowRulesRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListShadowRulesResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListShadowRulesResponse.of(json);
    }

    /**
     * The workspace shadow rules, oldest first.
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ShadowRule> data() {
        return Json.getList(json, "data", Json.list(ShadowRule::of));
    }
}
