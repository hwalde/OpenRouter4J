package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code DELETE /routing/provider-configs/{workspace_id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class DeleteProviderRoutingConfigResponse extends OpenRouterResponse<DeleteProviderRoutingConfigRequest> {

    DeleteProviderRoutingConfigResponse(JSONObject json, DeleteProviderRoutingConfigRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.DeleteProviderRoutingConfigResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.DeleteProviderRoutingConfigResponse.of(json);
    }

    /**
     * True when the request deleted the routing configuration
     *
     * @return JSON field {@code deleted}, {@code null} (a list or map: empty) when absent
     */
    public Boolean deleted() {
        return Json.get(json, "deleted", Json::bool);
    }

    /**
     * Unique identifier of the deleted routing configuration
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }
}
