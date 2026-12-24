package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /routing/provider-configs}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class ListProviderRoutingConfigsResponse extends OpenRouterResponse<ListProviderRoutingConfigsRequest> {

    ListProviderRoutingConfigsResponse(JSONObject json, ListProviderRoutingConfigsRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.ListProviderRoutingConfigsResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.ListProviderRoutingConfigsResponse.of(json);
    }

    /**
     * Routing configurations that the management key can access
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public List<ProviderRoutingConfigSummary> data() {
        return Json.getList(json, "data", Json.list(ProviderRoutingConfigSummary::of));
    }
}
