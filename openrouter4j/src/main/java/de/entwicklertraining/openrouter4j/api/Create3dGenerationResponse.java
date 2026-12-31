package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code POST /api/alpha/3d}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class Create3dGenerationResponse extends OpenRouterResponse<Create3dGenerationRequest> {

    Create3dGenerationResponse(JSONObject json, Create3dGenerationRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ThreeDGenerationSubmission body() {
        return ThreeDGenerationSubmission.of(json);
    }

    /**
     *
     *
     * @return JSON field {@code id}, {@code null} (a list or map: empty) when absent
     */
    public String id() {
        return Json.get(json, "id", Json::string);
    }

    /**
     * Generation ID for billing and analytics.
     *
     * @return JSON field {@code generation_id}, {@code null} (a list or map: empty) when absent
     */
    public String generationId() {
        return Json.get(json, "generation_id", Json::string);
    }

    /**
     * Absolute URL to poll the job.
     *
     * @return JSON field {@code polling_url}, {@code null} (a list or map: empty) when absent
     */
    public String pollingUrl() {
        return Json.get(json, "polling_url", Json::string);
    }
}
