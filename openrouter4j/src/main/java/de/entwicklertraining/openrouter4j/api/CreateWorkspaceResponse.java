package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /workspaces}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class CreateWorkspaceResponse extends OpenRouterResponse<CreateWorkspaceRequest> {

    CreateWorkspaceResponse(JSONObject json, CreateWorkspaceRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public de.entwicklertraining.openrouter4j.api.model.CreateWorkspaceResponse body() {
        return de.entwicklertraining.openrouter4j.api.model.CreateWorkspaceResponse.of(json);
    }

    /**
     * The created workspace
     *
     * @return JSON field {@code data}, {@code null} (a list or map: empty) when absent
     */
    public Workspace data() {
        return Json.get(json, "data", Workspace::of);
    }
}
