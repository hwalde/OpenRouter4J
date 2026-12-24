package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /workspaces/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class GetWorkspaceResponse extends OpenRouterResponse<GetWorkspaceRequest> {

    GetWorkspaceResponse(JSONObject json, GetWorkspaceRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.GetWorkspaceResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.GetWorkspaceResponse.of(json);
    }

    /**
     * The workspace
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public Workspace data() {
        return Json.get(json, "data", Workspace::of);
    }
}
