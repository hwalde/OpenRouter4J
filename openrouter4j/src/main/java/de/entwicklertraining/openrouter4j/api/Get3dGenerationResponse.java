package de.entwicklertraining.openrouter4j.api;

import de.entwicklertraining.openrouter4j.OpenRouterResponse;
import de.entwicklertraining.openrouter4j.api.model.*;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/**
 * Response of {@code GET /api/alpha/3d/{id}}.
 *
 * <p>Generated from the OpenRouter specification, do not edit.
 */
public final class Get3dGenerationResponse extends OpenRouterResponse<Get3dGenerationRequest> {

    Get3dGenerationResponse(JSONObject json, Get3dGenerationRequest request) {
        super(json, request);
    }

    /** @return the whole body as a typed value */
    public ThreeDGenerationJob body() {
        return ThreeDGenerationJob.of(json);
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
     *
     *
     * @return JSON field {@code polling_url}, {@code null} (a list or map: empty) when absent
     */
    public String pollingUrl() {
        return Json.get(json, "polling_url", Json::string);
    }

    /**
     *
     *
     * @return JSON field {@code model}, {@code null} (a list or map: empty) when absent
     */
    public String model() {
        return Json.get(json, "model", Json::string);
    }

    /**
     * queued, in_progress, completed, failed or expired. Poll while queued or in_progress. A failed or expired job does not throw; check this value and error().
     *
     * @return JSON field {@code status}, {@code null} (a list or map: empty) when absent
     */
    public String status() {
        return Json.get(json, "status", Json::string);
    }

    /**
     * Current stage of a queued or running job.
     *
     * @return JSON field {@code status_detail}, {@code null} (a list or map: empty) when absent
     */
    public String statusDetail() {
        return Json.get(json, "status_detail", Json::string);
    }

    /**
     * Failure message of a failed job.
     *
     * @return JSON field {@code error}, {@code null} (a list or map: empty) when absent
     */
    public String error() {
        return Json.get(json, "error", Json::string);
    }

    /**
     * Download URLs of a completed job. They need the API key and answer 302 to a short-lived signed URL. The library does not follow that redirect, see OpenRouter3dGenerationExample.
     *
     * @return JSON field {@code unsigned_urls}, {@code null} (a list or map: empty) when absent
     */
    public List<String> unsignedUrls() {
        return Json.getList(json, "unsigned_urls", Json.list(Json::string));
    }

    /**
     * Artifact expiry, ISO 8601.
     *
     * @return JSON field {@code expires_at}, {@code null} (a list or map: empty) when absent
     */
    public String expiresAt() {
        return Json.get(json, "expires_at", Json::string);
    }

    /**
     * Artifact expiry, Unix seconds.
     *
     * @return JSON field {@code expires_at_unix}, {@code null} (a list or map: empty) when absent
     */
    public Long expiresAtUnix() {
        return Json.get(json, "expires_at_unix", Json::integer);
    }

    /**
     *
     *
     * @return JSON field {@code usage}, {@code null} (a list or map: empty) when absent
     */
    public ThreeDGenerationJobUsage usage() {
        return Json.get(json, "usage", ThreeDGenerationJobUsage::of);
    }

    /**
     *
     *
     * @return JSON field {@code metadata}, {@code null} (a list or map: empty) when absent
     */
    public ThreeDGenerationJobMetadata metadata() {
        return Json.get(json, "metadata", ThreeDGenerationJobMetadata::of);
    }
}
