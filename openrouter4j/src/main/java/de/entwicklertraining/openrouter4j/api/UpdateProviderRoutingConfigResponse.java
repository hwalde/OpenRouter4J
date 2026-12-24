package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code PATCH /routing/provider-configs/{workspace_id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class UpdateProviderRoutingConfigResponse extends OpenRouterResponse<UpdateProviderRoutingConfigRequest> {

    UpdateProviderRoutingConfigResponse(JSONObject json, UpdateProviderRoutingConfigRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ProviderRoutingConfigResponse body() {
        return ProviderRoutingConfigResponse.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public ProviderRoutingConfig data() {
        return Json.get(json, "data", ProviderRoutingConfig::of);
    }
}
